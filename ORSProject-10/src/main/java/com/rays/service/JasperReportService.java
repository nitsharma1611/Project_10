package com.rays.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;

@Service
@Transactional(readOnly = true)
public class JasperReportService {

    @PersistenceContext
    private EntityManager entityManager;

    // Compiled Report Cache
    private final Map<String, JasperReport> reportCache =
            new ConcurrentHashMap<>();

    // Dynamic DTO Detection
    private String getDtoName(String moduleName) {

        String entityName = "MeritList".equals(moduleName)
                ? "MarksheetDTO"
                : moduleName + "DTO";

        return entityManager.getMetamodel()
                .getEntities()
                .stream()
                .filter(entity -> entity.getJavaType()
                        .getSimpleName()
                        .equals(entityName))
                .map(entity -> entity.getName())
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Invalid report name"));
    }

    // Generate Report
    public byte[] generateReport(String moduleName,
            String createdBy, String format) throws JRException {

        // Validate Module Name
        if (moduleName == null ||
                !moduleName.matches("[A-Za-z][A-Za-z0-9]*")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid report name");
        }

        // Dynamically Get DTO Name
        String dtoName = getDtoName(moduleName);

        // Load and Compile JRXML
        JasperReport jasperReport = getCompiledReport(moduleName);

        // Fetch Data from Database
        String hql = "FROM " + dtoName + " ORDER BY id";

        // Special Query for Merit List
        if ("MeritList".equals(moduleName)) {

            hql = "FROM " + dtoName
                    + " ORDER BY (physics + chemistry + maths) DESC";
        }

        List<?> list = entityManager.createQuery(hql)
                .getResultList();

        // Convert List into Jasper DataSource
        JRBeanCollectionDataSource dataSource =
                new JRBeanCollectionDataSource(list);

        // Report Parameters
        Map<String, Object> parameters = new HashMap<>();

        parameters.put("createdBy", createdBy);

        // Fill Report
        JasperPrint jasperPrint = JasperFillManager.fillReport(
                jasperReport, parameters, dataSource);

        // Export Report
        return exportReport(jasperPrint, format);
    }

    // Compile JRXML File
    private JasperReport getCompiledReport(String moduleName)
            throws JRException {

        JasperReport report = reportCache.get(moduleName);

        if (report != null) {
            return report;
        }

        String path = "/Report/" + moduleName + ".jrxml";

        try (InputStream input =
                     getClass().getResourceAsStream(path)) {

            if (input == null) {

                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Report template not found: " + moduleName);
            }

            report = JasperCompileManager.compileReport(input);

            reportCache.put(moduleName, report);

            return report;

        } catch (IOException e) {

            throw new JRException(e);
        }
    }

    // Export PDF or Word
    private byte[] exportReport(JasperPrint jasperPrint,
            String format) throws JRException {

        if (format == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid report format");
        }

        switch (format.toLowerCase(Locale.ROOT)) {

        case "pdf":

            return JasperExportManager.exportReportToPdf(
                    jasperPrint);

        case "docx":

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            JRDocxExporter exporter = new JRDocxExporter();

            exporter.setExporterInput(
                    new SimpleExporterInput(jasperPrint));

            exporter.setExporterOutput(
                    new SimpleOutputStreamExporterOutput(
                            outputStream));

            exporter.exportReport();

            return outputStream.toByteArray();

        default:

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid report format");
        }
    }
}
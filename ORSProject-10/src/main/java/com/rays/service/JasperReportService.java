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

	// Allowed Modules
	private static final Map<String, String> REPORTS = Map.ofEntries(

			Map.entry("User", "UserDTO"), Map.entry("Role", "RoleDTO"), Map.entry("College", "CollegeDTO"),
			Map.entry("Student", "StudentDTO"), Map.entry("Course", "CourseDTO"), Map.entry("Faculty", "FacultyDTO"),
			Map.entry("Subject", "SubjectDTO"), Map.entry("TimeTable", "TimeTableDTO"),
			Map.entry("Marksheet", "MarksheetDTO"), Map.entry("Employee", "EmployeeDTO"),
			Map.entry("Library", "LibraryDTO"), Map.entry("Banking", "BankingDTO"), Map.entry("Product", "ProductDTO"),
			Map.entry("Hospital", "HospitalDTO"), Map.entry("Vehicle", "VehicleDTO"),
			Map.entry("MeritList", "MarksheetDTO"));

	// Compiled Report Cache
	private final Map<String, JasperReport> reportCache = new ConcurrentHashMap<>();

	// Generate Report
	public byte[] generateReport(String moduleName, String createdBy, String format) throws JRException {

		String dtoName = REPORTS.get(moduleName);

		if (dtoName == null) {

			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Invalid report name");
		}

		// Load and Compile JRXML
		JasperReport jasperReport = getCompiledReport(moduleName);

		// Fetch Data from Database
		String hql = "FROM " + dtoName + " ORDER BY id";

		// Special Query for Merit List
		if ("MeritList".equals(moduleName)) {

			hql = "FROM MarksheetDTO " + "ORDER BY (physics + chemistry + maths) DESC";
		}

		List<?> list = entityManager.createQuery(hql).getResultList();

		// Convert List into Jasper DataSource
		JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(list);

		// Report Parameters
		Map<String, Object> parameters = new HashMap<>();

		parameters.put("createdBy", createdBy);

		// Fill Report
		JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);

		// Export Report
		return exportReport(jasperPrint, format);
	}

	// Compile JRXML File
	private JasperReport getCompiledReport(String moduleName) throws JRException {

		JasperReport report = reportCache.get(moduleName);

		if (report != null) {
			return report;
		}

		String path = "/Jasper/" + moduleName + ".jrxml";

		try (InputStream input = getClass().getResourceAsStream(path)) {

			if (input == null) {

				throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Report template not found: " + moduleName);
			}

			report = JasperCompileManager.compileReport(input);

			reportCache.put(moduleName, report);

			return report;

		} catch (IOException e) {

			throw new JRException(e);
		}
	}

	// Export PDF or Word
	private byte[] exportReport(JasperPrint jasperPrint, String format) throws JRException {

		switch (format.toLowerCase(Locale.ROOT)) {

		case "pdf":

			return JasperExportManager.exportReportToPdf(jasperPrint);

		case "docx":

			ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

			JRDocxExporter exporter = new JRDocxExporter();

			exporter.setExporterInput(new SimpleExporterInput(jasperPrint));

			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));

			exporter.exportReport();

			return outputStream.toByteArray();

		default:

			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid report format");
		}
	}
}
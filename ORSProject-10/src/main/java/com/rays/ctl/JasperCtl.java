package com.rays.ctl;

import java.security.Principal;
import java.util.Locale;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.rays.dto.UserDTO;
import com.rays.dto.RoleDTO;
import com.rays.service.UserServiceInt;
import com.rays.service.JasperReportService;

import net.sf.jasperreports.engine.JRException;

@RestController
@RequestMapping("/jasper")
public class JasperCtl {

	@Autowired
	private JasperReportService jasperReportService;

	@Autowired
	private UserServiceInt userService;

	@PersistenceContext
	private EntityManager entityManager;

	@GetMapping("/report/{moduleName}/{format}")
	public ResponseEntity<byte[]> generateReport(

			@PathVariable String moduleName, @PathVariable String format, Principal principal) throws JRException {

		// Check Logged-in User
		if (principal == null) {

			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Please login first");
		}

		UserDTO user = userService.findByLoginId(principal.getName(), null);

		RoleDTO role = null;

		if (user != null && user.getRoleId() != null) {

			role = entityManager.find(RoleDTO.class, user.getRoleId());
		}

		// Only Admin Can Download Reports
		if (role == null || !"Admin".equalsIgnoreCase(role.getName())) {

			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not authorized to download reports");
		}

		format = format.toLowerCase(Locale.ROOT);

		String contentType;

		switch (format) {

		case "pdf":

			contentType = "application/pdf";
			break;

		case "docx":

			contentType = "application/vnd.openxmlformats-officedocument" + ".wordprocessingml.document";
			break;

		default:

			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid report format");
		}

		// Generate Report
		byte[] report = jasperReportService.generateReport(moduleName, principal.getName(), format);

		// Download File
		return ResponseEntity.ok()

				.contentType(MediaType.parseMediaType(contentType))

				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + moduleName + "." + format)

				.header(HttpHeaders.CACHE_CONTROL, "no-store")

				.body(report);
	}
}
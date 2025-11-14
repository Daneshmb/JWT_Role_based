package com.dextris.userReport;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/v1/admin/")
public class ReportController {

    @Autowired
    ReportService reportService;

    @GetMapping("/download")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void generateUserReport(HttpServletResponse response) throws IOException {

        response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-Disposition", "attachment; filename=UserDetails.xls");

        reportService.generateReport(response);
    }


}

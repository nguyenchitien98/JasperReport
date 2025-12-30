package com.example.jasperdemo.service;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;

import com.example.jasperdemo.dto.UserDto;

import java.io.InputStream;
import java.util.*;

@Service
public class ReportService {

    public byte[] exportPdf() throws JRException {

        // 1. Load jasper
        InputStream reportStream =
                getClass().getResourceAsStream(
                        "/reports/user_report.jasper");

        // 2. Data
        List<UserDto> users = List.of(
                new UserDto("Tiến", 25),
                new UserDto("An", 30)
        );

        JRBeanCollectionDataSource dataSource =
                new JRBeanCollectionDataSource(users);

        // 3. Params
        Map<String, Object> params = new HashMap<>();
        params.put("title", "Danh sách user");

        // 4. Fill report
        JasperPrint print =
                JasperFillManager.fillReport(
                        reportStream,
                        params,
                        dataSource
                );

        // 5. Export PDF
        return JasperExportManager
                .exportReportToPdf(print);
    }
}

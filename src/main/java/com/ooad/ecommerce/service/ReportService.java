package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReportService {

    private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    public Report createSellerReport(Seller seller, String reportType, String content) {
        Report report = new Report();
        report.setSeller(seller);
        report.setReportType(reportType);
        report.setContent(content);
        return reportRepository.save(report);
    }

    public List<Report> getReportsBySeller(Seller seller) {
        return reportRepository.findBySeller(seller);
    }

    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }
}

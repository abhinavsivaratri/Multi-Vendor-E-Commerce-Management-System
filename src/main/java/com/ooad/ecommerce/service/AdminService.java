package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final SellerRepository sellerRepository;
    private final OrderRepository orderRepository;
    private final ReportRepository reportRepository;

    public AdminService(UserRepository userRepository, SellerRepository sellerRepository,
                        OrderRepository orderRepository, ReportRepository reportRepository) {
        this.userRepository = userRepository;
        this.sellerRepository = sellerRepository;
        this.orderRepository = orderRepository;
        this.reportRepository = reportRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<Seller> getAllSellers() {
        return sellerRepository.findAll();
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    public Report generateSystemReport(String reportType, String content) {
        Report report = new Report();
        report.setReportType(reportType);
        report.setContent(content);
        return reportRepository.save(report);
    }
}

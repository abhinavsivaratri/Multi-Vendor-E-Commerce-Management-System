package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.Seller;
import com.ooad.ecommerce.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;
    private final SellerService sellerService;

    public AdminController(AdminService adminService, SellerService sellerService) {
        this.adminService = adminService;
        this.sellerService = sellerService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("userCount", adminService.getAllUsers().size());
        model.addAttribute("sellerCount", adminService.getAllSellers().size());
        model.addAttribute("orderCount", adminService.getAllOrders().size());
        return "admin/dashboard";
    }

    @GetMapping("/users")
    public String manageUsers(Model model) {
        model.addAttribute("users", adminService.getAllUsers());
        return "admin/users";
    }

    @GetMapping("/sellers")
    public String manageSellers(Model model) {
        model.addAttribute("sellers", adminService.getAllSellers());
        return "admin/sellers";
    }

    @PostMapping("/sellers/{id}/approve")
    public String approveSeller(@PathVariable Long id) {
        sellerService.approveSeller(id);
        return "redirect:/admin/sellers";
    }

    @PostMapping("/sellers/{id}/reject")
    public String rejectSeller(@PathVariable Long id) {
        sellerService.rejectSeller(id);
        return "redirect:/admin/sellers";
    }

    @GetMapping("/orders")
    public String monitorOrders(Model model) {
        model.addAttribute("orders", adminService.getAllOrders());
        return "admin/orders";
    }

    @GetMapping("/reports")
    public String viewReports(Model model) {
        model.addAttribute("reports", adminService.getAllReports());
        return "admin/reports";
    }

    @PostMapping("/reports/generate")
    public String generateReport(@RequestParam String reportType) {
        adminService.generateSystemReport(reportType, "System report: " + reportType);
        return "redirect:/admin/reports";
    }
}

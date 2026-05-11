package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/seller")
public class SellerController {

    private final SellerService sellerService;
    private final UserService userService;
    private final ProductService productService;
    private final OrderService orderService;
    private final ReportService reportService;
    private final ImageStorageService imageStorageService;

    public SellerController(SellerService sellerService, UserService userService,
                           ProductService productService, OrderService orderService, ReportService reportService,
                           ImageStorageService imageStorageService) {
        this.sellerService = sellerService;
        this.userService = userService;
        this.productService = productService;
        this.orderService = orderService;
        this.reportService = reportService;
        this.imageStorageService = imageStorageService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Seller) {
                Seller seller = (Seller) user;
                model.addAttribute("seller", seller);
                model.addAttribute("products", productService.findBySeller(seller));
                model.addAttribute("orders", orderService.findBySeller(seller));
            }
        });
        return "seller/dashboard";
    }

    @GetMapping("/products")
    public String manageProducts(Authentication authentication, Model model) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Seller) {
                model.addAttribute("products", productService.findBySeller((Seller) user));
            }
        });
        return "seller/products";
    }

    @GetMapping("/products/add")
    public String addProductPage() {
        return "seller/add-product";
    }

    @PostMapping("/products/add")
    public String addProduct(Authentication authentication, @RequestParam String name,
                            @RequestParam String description, @RequestParam double price,
                            @RequestParam int stock, @RequestParam String category,
                            @RequestParam(required = false) String imageUrl,
                            @RequestParam(required = false) MultipartFile imageFile,
                            RedirectAttributes redirectAttributes) {
        try {
            return userService.findByEmail(authentication.getName())
                    .filter(Seller.class::isInstance)
                    .map(Seller.class::cast)
                    .map(seller -> {
                        Product product = new Product();
                        product.setName(name);
                        product.setDescription(description);
                        product.setPrice(price);
                        product.setStock(stock);
                        product.setCategory(category);
                        product.setImageUrl(resolveImageUrl(imageUrl, imageFile, null));
                        product.setSeller(seller);
                        product.setActive(true);
                        productService.addProduct(product);
                        redirectAttributes.addFlashAttribute("success", "Product added successfully");
                        return "redirect:/seller/products";
                    })
                    .orElseGet(() -> {
                        redirectAttributes.addFlashAttribute("error", "Seller account not found.");
                        return "redirect:/seller/products/add";
                    });
        } catch (Exception exception) {
            redirectAttributes.addFlashAttribute("error", "Failed to add product: " + exception.getMessage());
            return "redirect:/seller/products/add";
        }
    }

    @GetMapping("/products/{id}/edit")
    public String editProductPage(@PathVariable Long id, Model model) {
        productService.findById(id).ifPresent(product -> model.addAttribute("product", product));
        return "seller/edit-product";
    }

    @PostMapping("/products/{id}/edit")
    public String editProduct(@PathVariable Long id, @RequestParam String name,
                             @RequestParam String description, @RequestParam double price,
                             @RequestParam int stock, @RequestParam String category,
                             @RequestParam(required = false) String imageUrl,
                             @RequestParam(required = false) MultipartFile imageFile,
                             RedirectAttributes redirectAttributes) {
        try {
            productService.findById(id).ifPresent(product -> {
                product.setName(name);
                product.setDescription(description);
                product.setPrice(price);
                product.setStock(stock);
                product.setCategory(category);
                product.setImageUrl(resolveImageUrl(imageUrl, imageFile, product.getImageUrl()));
                productService.updateProduct(product);
            });
            redirectAttributes.addFlashAttribute("success", "Product updated successfully");
            return "redirect:/seller/products";
        } catch (Exception exception) {
            redirectAttributes.addFlashAttribute("error", "Failed to update product: " + exception.getMessage());
            return "redirect:/seller/products/" + id + "/edit";
        }
    }

    private String resolveImageUrl(String imageUrl, MultipartFile imageFile, String existingImageUrl) {
        if (imageFile != null && !imageFile.isEmpty()) {
            return imageStorageService.storeProductImage(imageFile);
        }
        if (imageUrl != null && !imageUrl.isBlank()) {
            return imageUrl.trim();
        }
        if (existingImageUrl != null && !existingImageUrl.isBlank()) {
            return existingImageUrl;
        }
        return "https://via.placeholder.com/600x400?text=No+Image";
    }

    @PostMapping("/products/{id}/delete")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/seller/products";
    }

    @GetMapping("/orders")
    public String viewOrders(Authentication authentication, Model model) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Seller) {
                model.addAttribute("orders", orderService.findBySeller((Seller) user));
            }
        });
        return "seller/orders";
    }

    @PostMapping("/orders/{id}/confirm")
    public String confirmOrder(@PathVariable Long id) {
        orderService.updateOrderStatus(id, com.ooad.ecommerce.enums.OrderStatus.PROCESSING);
        return "redirect:/seller/orders";
    }

    @PostMapping("/orders/{id}/ship")
    public String shipOrder(@PathVariable Long id) {
        orderService.updateOrderStatus(id, com.ooad.ecommerce.enums.OrderStatus.SHIPPED);
        return "redirect:/seller/orders";
    }

    @GetMapping("/reports")
    public String viewReports(Authentication authentication, Model model) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Seller) {
                model.addAttribute("reports", reportService.getReportsBySeller((Seller) user));
            }
        });
        return "seller/reports";
    }

    @PostMapping("/reports/generate")
    public String generateReport(Authentication authentication, @RequestParam String reportType) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Seller) {
                reportService.createSellerReport((Seller) user, reportType, "Report generated on " + System.currentTimeMillis());
            }
        });
        return "redirect:/seller/reports";
    }
}

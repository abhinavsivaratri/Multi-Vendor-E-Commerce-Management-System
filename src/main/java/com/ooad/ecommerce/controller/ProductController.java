package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.service.ProductService;
import com.ooad.ecommerce.service.ReviewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final ReviewService reviewService;

    public ProductController(ProductService productService, ReviewService reviewService) {
        this.productService = productService;
        this.reviewService = reviewService;
    }

    @GetMapping
    public String browseProducts(Model model) {
        model.addAttribute("products", productService.findAllActive());
        return "customer/browse";
    }

    @GetMapping("/{id}")
    public String productDetail(@PathVariable Long id, Model model) {
        productService.findById(id).ifPresent(product -> {
            model.addAttribute("product", product);
            model.addAttribute("reviews", reviewService.findByProduct(product));
        });
        return "product/detail";
    }
}

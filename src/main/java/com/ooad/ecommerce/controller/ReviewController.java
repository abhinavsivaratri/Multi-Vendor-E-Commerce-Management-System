package com.ooad.ecommerce.controller;

import com.ooad.ecommerce.model.Customer;
import com.ooad.ecommerce.model.Product;
import com.ooad.ecommerce.model.Review;
import com.ooad.ecommerce.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/reviews")
public class ReviewController {

    private final ReviewService reviewService;
    private final ProductService productService;
    private final UserService userService;

    public ReviewController(ReviewService reviewService, ProductService productService, UserService userService) {
        this.reviewService = reviewService;
        this.productService = productService;
        this.userService = userService;
    }

    @PostMapping("/add")
    public String addReview(Authentication authentication, @RequestParam Long productId,
                            @RequestParam int rating, @RequestParam String comment) {
        userService.findByEmail(authentication.getName()).ifPresent(user -> {
            if (user instanceof Customer) {
                productService.findById(productId).ifPresent(product -> {
                    Review review = new Review();
                    review.setProduct(product);
                    review.setCustomer((Customer) user);
                    review.setRating(rating);
                    review.setComment(comment);
                    review.setReviewDate(LocalDateTime.now());
                    reviewService.addReview(review);
                });
            }
        });
        return "redirect:/products/" + productId;
    }
}

package com.ooad.ecommerce.model;

import com.ooad.ecommerce.enums.SellerStatus;
import jakarta.persistence.*;
import java.util.List;

@Entity
@DiscriminatorValue("Seller")
public class Seller extends User {

    @Enumerated(EnumType.STRING)
    private SellerStatus sellerStatus = SellerStatus.PENDING;

    private String storeName;
    private String phone;

    @OneToMany(mappedBy = "seller", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Product> products;

    @OneToMany(mappedBy = "seller", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Report> reports;

    public Seller() {
        setRole("SELLER");
    }

    public SellerStatus getSellerStatus() {
        return sellerStatus;
    }

    public void setSellerStatus(SellerStatus sellerStatus) {
        this.sellerStatus = sellerStatus;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public List<Report> getReports() {
        return reports;
    }

    public void setReports(List<Report> reports) {
        this.reports = reports;
    }

    public void addProduct() {
        System.out.println("Adding product...");
    }

    public void updateProduct() {
        System.out.println("Updating product...");
    }

    public void processOrder() {
        System.out.println("Processing order...");
    }
}

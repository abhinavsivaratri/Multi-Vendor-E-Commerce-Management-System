package com.ooad.ecommerce.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("Admin")
public class Admin extends User {

    public Admin() {
        setRole("ADMIN");
    }

    public void approveSeller() {
        System.out.println("Seller approved.");
    }

    public void manageUsers() {
        System.out.println("Managing users...");
    }

    public void generateReports() {
        System.out.println("Generating reports...");
    }
}

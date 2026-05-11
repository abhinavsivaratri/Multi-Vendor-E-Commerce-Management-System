package com.ooad.ecommerce.repository;

import com.ooad.ecommerce.model.Report;
import com.ooad.ecommerce.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findBySeller(Seller seller);
}

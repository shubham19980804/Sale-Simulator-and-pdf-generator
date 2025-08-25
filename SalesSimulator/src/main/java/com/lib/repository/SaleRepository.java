package com.lib.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lib.model.Sale;

public interface SaleRepository extends JpaRepository<Sale , Long> {

}

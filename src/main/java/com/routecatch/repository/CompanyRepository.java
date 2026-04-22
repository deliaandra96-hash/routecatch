package com.routecatch.repository;

import com.routecatch.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long > {
}

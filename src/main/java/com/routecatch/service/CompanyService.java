package com.routecatch.service;

import com.routecatch.dto.CompanyRequestDTO;
import com.routecatch.dto.CompanyResponseDTO;
import com.routecatch.entity.Company;

import java.util.List;

public interface CompanyService {

    CompanyResponseDTO  createCompany(CompanyRequestDTO dto);
    List<CompanyResponseDTO> getAllCompanies();
    CompanyResponseDTO getCompanyById(Long id ) ;
    CompanyResponseDTO updateCompany(Long id , CompanyRequestDTO dto);
    void deleteCompany(Long id) ;

    default CompanyResponseDTO toDTO(Company company) {
        return new CompanyResponseDTO(
                company.getId(),
                company.getName(),
                company.getEmail()
        );
    }
}

package com.routecatch.service.impl;

import com.routecatch.dto.CompanyRequestDTO;
import com.routecatch.dto.CompanyResponseDTO;
import com.routecatch.entity.Company;
import com.routecatch.repository.CompanyRepository;
import com.routecatch.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor

public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;


    @Override
    public CompanyResponseDTO createCompany(CompanyRequestDTO dto) {

        //Validate email before creating company
        if(dto.email() == null || dto.email().isEmpty()){
            throw new RuntimeException("Email is required");
        }

        Company company = new Company();
        company.setName(dto.name());
        company.setEmail(dto.email());

       Company saved = companyRepository.save(company);

       return toDTO(saved);

    }

    @Override
    public List<CompanyResponseDTO> getAllCompanies() {
        return companyRepository.findAll()
                .stream()
                .map(this :: toDTO)
                .toList();
    }

    //Fetch company by ID or throw exception if not found
    @Override
    public CompanyResponseDTO getCompanyById(Long id) {
        return companyRepository.findById(id)

                .map(this :: toDTO)
                .orElseThrow(() -> new RuntimeException("Company  not found"));
    }

    @Override
    public CompanyResponseDTO updateCompany(Long id, CompanyRequestDTO dto) {
        //Get existing company or throw error if not found
           Company company = companyRepository.findById(id)
                   .orElseThrow(() -> new RuntimeException(("Company not found" )));

           //Update company fields
        company.setEmail(dto.email());
        company.setName(dto.name());

        //Save update company
        Company update = companyRepository.save(company);

        return toDTO(update);
    }

    @Override
    public void deleteCompany(Long id) {
        companyRepository.deleteById(id);

    }
}

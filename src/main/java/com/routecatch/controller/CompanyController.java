package com.routecatch.controller;


import com.routecatch.dto.CompanyRequestDTO;
import com.routecatch.dto.CompanyResponseDTO;
import com.routecatch.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor

public class CompanyController {

    // Rest controller for managing companies
    // Companies can create routes in the application, which will notify drivers about new routes

    private final CompanyService companyService;

    @PostMapping
    public CompanyResponseDTO createCompany(@RequestBody CompanyRequestDTO dto){
        return companyService.createCompany(dto);
    }

    @GetMapping
    public List<CompanyResponseDTO> getAllCompanies() {
        return companyService.getAllCompanies();
    }

    @GetMapping("/{id}")
    public CompanyResponseDTO getCompanyById(@PathVariable Long id ){
        return companyService.getCompanyById(id);
    }

    @PutMapping("/{id}")
    public CompanyResponseDTO updateCompany(@PathVariable Long id ,@RequestBody CompanyRequestDTO dto){
        return companyService.updateCompany(id, dto) ;
    }


    @DeleteMapping("/{id}")
    public void deleteCompany(@PathVariable Long id ){
        companyService.deleteCompany(id);
    }
}

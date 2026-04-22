package com.routecatch;


import static org.junit.jupiter.api.Assertions.assertEquals;
import com.routecatch.dto.CompanyRequestDTO;
import com.routecatch.dto.CompanyResponseDTO;
import com.routecatch.entity.Company;
import com.routecatch.repository.CompanyRepository;
import com.routecatch.service.impl.CompanyServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;



import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CompanyServiceTest {

    @Mock
    private  CompanyRepository companyRepository;

    @InjectMocks
    CompanyServiceImpl companyService;

    @Test
    void createCompany_success(){
        CompanyRequestDTO requestDTO = new CompanyRequestDTO("DHL" , "dhl@email.com");

        Company company = new Company() ;

        company.setId(1L);
        company.setName("DHL");
        company.setEmail("dhl@email.com");

        when(companyRepository.save(any(Company.class)))
                .thenReturn(company);

        CompanyResponseDTO response =companyService.createCompany(requestDTO);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("DHL" ,response.name());
        assertEquals("dhl@email.com" ,response.email());


       verify(companyRepository).save(any(Company.class));
    }
}

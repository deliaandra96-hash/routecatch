package com.routecatch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import com.routecatch.dto.RouteRequestDTO;
import com.routecatch.dto.RouteResponseDTO;
import com.routecatch.entity.Company;
import com.routecatch.entity.Route;
import com.routecatch.entity.User;
import com.routecatch.repository.CompanyRepository;
import com.routecatch.repository.RouteRepository;
import com.routecatch.repository.UserRepository;
import com.routecatch.service.impl.EmailService;
import com.routecatch.service.impl.RouteServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RouteServiceTest {

       @Mock
    private EmailService emailService;

       @Mock
    private RouteRepository routeRepository;

       @Mock
    private UserRepository userRepository;

       @Mock
    private CompanyRepository companyRepository;

    @InjectMocks
    RouteServiceImpl routeService;

    @Test
    void createRoute_success(){

        RouteRequestDTO requestDTO = new RouteRequestDTO("London", 110, 90, 1L);

        Route route = new Route();
        route.setId(1L);
        route.setLocation("London");
        route.setDuration(110);
        route.setPrice(90);

        Company company = new Company();
        company.setId(1L);
        company.setName("DHL");
        company.setEmail("dhl@email.com");

        User user = new User();
        user.setId(1L);
        user.setName("Delia");
        user.setEmail("delia@email.com");


        when(companyRepository.findById(1L)).thenReturn(Optional.of(company));
        when(routeRepository.save(any(Route.class))).thenReturn(route);
        when(userRepository.findAll()).thenReturn(List.of(user));

        RouteResponseDTO response = routeService.createRoute(requestDTO) ;

        assertEquals("London",response.location());
        assertEquals(110, response.duration());
        assertEquals(90, response.price());
        assertEquals(1L , response.id());

        verify(companyRepository).findById(1L);
        verify(routeRepository).save(any(Route.class));
        verify(userRepository).findAll();
        verify(emailService).sendEmail(anyString(),anyString(), anyString());
    }

}

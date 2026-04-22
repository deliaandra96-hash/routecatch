package com.routecatch.service.impl;

import com.routecatch.dto.RouteRequestDTO;
import com.routecatch.dto.RouteResponseDTO;
import com.routecatch.entity.Company;
import com.routecatch.entity.Route;
import com.routecatch.entity.User;
import com.routecatch.repository.CompanyRepository;
import com.routecatch.repository.RouteRepository;
import com.routecatch.repository.UserRepository;
import com.routecatch.service.RouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor

public class RouteServiceImpl implements RouteService {

    private final EmailService emailService;
    private final RouteRepository routeRepository ;
    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;


    @Override
    public RouteResponseDTO createRoute(RouteRequestDTO dto) {

        //Create route and set basic fields
        Route route = new Route();
        route.setDuration(dto.duration());
        route.setLocation(dto.location());
        route.setPrice(dto.price());

        //Fetch company and assign to route
        Company company = companyRepository.findById(dto.companyId())
                .orElseThrow(() -> new RuntimeException("Company not found ")) ;
        route.setCompany(company);

        //Save route
        Route savedRoute =routeRepository.save(route);

        //Notify all users about new route
        List<User> users = userRepository.findAll();

        for(User user : users) {

            if(user.getEmail() !=null && ! user.getEmail().isEmpty()){

                emailService.sendEmail(user.getEmail(), "New Route Available",
                        "New route" + savedRoute.getLocation());
            }
        }
       return toDTO(savedRoute);
    }

    @Override
    public List<RouteResponseDTO> getAllRoutes() {
        return routeRepository.findAll()
                .stream()
                .map(this ::toDTO)
                .toList();
    }

    @Override
    public RouteResponseDTO getRouteById(Long id) {
        return routeRepository.findById(id)
                .map(this ::toDTO)
                .orElseThrow(() -> new RuntimeException("Route not found ")) ;
    }

    @Override
    public List<RouteResponseDTO> getRoutesByLocaton(String location) {
        return routeRepository.findByLocation(location)
                .stream()
                .map(this :: toDTO)
                .toList();
    }

    @Override
    public List<RouteResponseDTO> getRoutesByDuration(int duration) {
        return routeRepository.findByDuration(duration)
                .stream()
                .map(this :: toDTO)
                .toList();
    }

    @Override
    public List<RouteResponseDTO> getRoutesByPrice(double price) {
        return routeRepository.findByPrice(price)
                .stream()
                .map(this :: toDTO)
                .toList();
    }


    @Override
    public RouteResponseDTO updateRoute(Long id, RouteRequestDTO dto) {

        //Update route fields
        Route route = routeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Route not found")) ;
        route.setPrice(dto.price());
        route.setDuration(dto.duration());
        route.setLocation(dto.location());

        return toDTO(routeRepository.save(route)) ;
    }

    @Override
    public void deleteRoute(Long id) {
         routeRepository.deleteById(id);
    }
}

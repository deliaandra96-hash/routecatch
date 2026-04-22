package com.routecatch.controller;


import com.routecatch.dto.RouteRequestDTO;
import com.routecatch.dto.RouteResponseDTO;
import com.routecatch.entity.Route;
import com.routecatch.service.RouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
@RequiredArgsConstructor
public class RouteController {

    //Rest controller for managing routes
    //Allows companies to create routes and users to view available routes

    private final RouteService routeService ;

    @PostMapping
    public RouteResponseDTO createRoute(@RequestBody RouteRequestDTO dto) {
        return routeService.createRoute(dto) ;
    }

    @GetMapping
    public List<RouteResponseDTO> getAllRoutes() {
        return  routeService.getAllRoutes();

    }

    @GetMapping("/{id}")
    public RouteResponseDTO getRouteById(@PathVariable Long id) {
        return routeService.getRouteById(id) ;
    }

    @GetMapping("/location")
    public List<RouteResponseDTO> getRoutesByLocation(@RequestParam String location) {
        return routeService.getRoutesByLocaton(location) ;
    }

    @GetMapping("/duration")
    public List<RouteResponseDTO> getRoutesByDuration(@RequestParam int duration) {
        return  routeService.getRoutesByDuration(duration) ;
    }

    @GetMapping("/price")
    public List<RouteResponseDTO> getRoutesByPrice(@RequestParam double price) {
        return routeService.getRoutesByPrice(price) ;
    }

    @DeleteMapping("/{id}")
    public void deleteRoute(@PathVariable Long id){
        routeService.deleteRoute(id);
    }

    @PutMapping("/{id}")
    public RouteResponseDTO updateRoute(@PathVariable Long id ,@RequestBody RouteRequestDTO dto){
        return routeService.updateRoute(id, dto) ;
    }
}

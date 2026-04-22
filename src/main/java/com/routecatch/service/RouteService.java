package com.routecatch.service;

import com.routecatch.dto.RouteRequestDTO;
import com.routecatch.dto.RouteResponseDTO;
import com.routecatch.entity.Route;

import java.util.List;

public interface RouteService {

     RouteResponseDTO createRoute(RouteRequestDTO dto) ;
     List<RouteResponseDTO> getAllRoutes() ;
     RouteResponseDTO getRouteById(Long id)  ;
     List<RouteResponseDTO> getRoutesByLocaton(String location ) ;
     List<RouteResponseDTO> getRoutesByDuration(int duration) ;
     List<RouteResponseDTO> getRoutesByPrice(double price) ;
     RouteResponseDTO updateRoute(Long id , RouteRequestDTO dto) ;
     void  deleteRoute(Long id ) ;

     default RouteResponseDTO toDTO (Route route) {
         return new RouteResponseDTO(
                 route.getId(),
                 route.getLocation(),
                 route.getDuration(),
                 route.getPrice()

         );
     }
}

package com.routecatch.repository;


import com.routecatch.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface RouteRepository extends JpaRepository<Route , Long> {

    List<Route> findByLocation(String location) ;

    List<Route> findByDuration(int duration);

    List<Route> findByPrice(double price);
}

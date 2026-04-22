package com.routecatch.repository;



import com.routecatch.entity.Booking;
import com.routecatch.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking , Long> {

    //check if route is already booked
    boolean existsByRouteIdAndStatus(Long routeId, BookingStatus status);
    List<Booking> findByUserId(Long userId) ;
    List<Booking> findByRouteId(Long routeId) ;


}

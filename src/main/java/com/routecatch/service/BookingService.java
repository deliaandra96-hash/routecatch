package com.routecatch.service;

import com.routecatch.dto.BookingRequestDTO;
import com.routecatch.dto.BookingResponseDTO;
import com.routecatch.entity.Booking;


import java.util.List;

public interface BookingService {

     BookingResponseDTO createBooking(BookingRequestDTO dto );
     BookingResponseDTO confirmBooking(Long id );
     List<BookingResponseDTO> getAllBookings() ;
     BookingResponseDTO getBookingById(Long id) ;
     List<BookingResponseDTO> getBookingByUserId(Long id) ;
     List<BookingResponseDTO> getBookingByRouteId(Long id) ;
     BookingResponseDTO updateBooking(Long id , BookingRequestDTO dto) ;
     void deleteBooking(Long id) ;

     default BookingResponseDTO toDTO(Booking booking) {
         return new BookingResponseDTO(
                 booking.getId(),
                 booking.getUser().getName(),
                 booking.getUser().getEmail(),
                 booking.getRoute().getLocation(),
                 booking.getRoute().getDuration(),
                 booking.getRoute().getPrice(),
                 booking.getStatus()
         );

     }


}

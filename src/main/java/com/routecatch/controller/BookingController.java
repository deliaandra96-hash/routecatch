package com.routecatch.controller;


import com.routecatch.dto.BookingRequestDTO;
import com.routecatch.dto.BookingResponseDTO;
import com.routecatch.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    // Rest controller for managing bookings
    //Handles booking creation, confirmation and retrieval by user or route

    private final BookingService bookingService;

    @PostMapping
    public BookingResponseDTO createBooking(@RequestBody BookingRequestDTO dto){
        return bookingService.createBooking(dto) ;
    }

    @PutMapping("/confirmations/{id}")
    public BookingResponseDTO confirmBooking(@PathVariable Long id){
        return bookingService.confirmBooking(id);
    }

    @GetMapping
    public List<BookingResponseDTO> getAllBookings() {
        return bookingService.getAllBookings() ;
    }

    @GetMapping("/user.{id}")
    public List<BookingResponseDTO> getByUserId(@PathVariable Long id ) {
        return bookingService.getBookingByUserId(id) ;
    }

    @GetMapping("/route/{id}")
    public List<BookingResponseDTO> getByRouteId(@PathVariable Long id){
        return bookingService.getBookingByRouteId(id) ;
    }

    @GetMapping("/{id}")
    public BookingResponseDTO getBookingById(@PathVariable Long id ) {
        return bookingService.getBookingById(id) ;
    }

    @DeleteMapping("/{id}")
    public void deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
    }

    @PutMapping("/{id}")
    public BookingResponseDTO UpdateBooking(@PathVariable Long id ,@RequestBody BookingRequestDTO dto) {
        return bookingService.updateBooking(id, dto);
    }

}

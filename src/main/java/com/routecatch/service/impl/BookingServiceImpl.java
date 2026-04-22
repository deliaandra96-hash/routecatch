package com.routecatch.service.impl;

import com.routecatch.dto.BookingRequestDTO;
import com.routecatch.dto.BookingResponseDTO;
import com.routecatch.entity.Booking;
import com.routecatch.entity.Route;
import com.routecatch.entity.User;
import com.routecatch.enums.BookingStatus;
import com.routecatch.repository.BookingRepository;
import com.routecatch.repository.RouteRepository;
import com.routecatch.repository.UserRepository;
import com.routecatch.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;
@Service
@RequiredArgsConstructor
public class BookingServiceImpl  implements BookingService {

        private final  BookingRepository bookingRepository;
        private final  UserRepository userRepository ;
        private final  RouteRepository routeRepository;



     //Create booking by linking user and route
    @Override
    public BookingResponseDTO createBooking(BookingRequestDTO dto) {
        User user = userRepository.findById(dto.userId())
                .orElseThrow(() -> new RuntimeException("User not found"  )) ;

        Route route = routeRepository.findById(dto.routeId())
                .orElseThrow(() -> new RuntimeException("Route not found"));

        boolean exists = bookingRepository.existsByRouteIdAndStatus(dto.routeId(), BookingStatus.ON_HOLD);
        if(exists){
            throw new RuntimeException("Route already booked");
        }

        Booking booking = new Booking();

        booking.setUser(user);
        booking.setRoute(route);
        booking.setStatus(BookingStatus.ON_HOLD);

        return toDTO(bookingRepository.save(booking)) ;
    }

    @Override
    public BookingResponseDTO confirmBooking(Long id) {

        Booking booking= bookingRepository.findById(id).orElseThrow(()-> new RuntimeException("Booking not found"));
        // Validate booking status before confirmation
        if(booking.getStatus() != BookingStatus.ON_HOLD) {
            throw  new RuntimeException(" Booking is not ON_HOLD");
        }

        //Update booking status to confirmed
        booking.setStatus(BookingStatus.CONFIRMED);

        //Save updated booking
        Booking savedBooking =bookingRepository.save(booking);

        //Return DTO
        return toDTO(savedBooking);

    }

    @Override
    public List<BookingResponseDTO> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(this ::toDTO)
                .toList();

    }

    //Fetch booking by ID or throw exception
    @Override
    public BookingResponseDTO getBookingById(Long id) {
        return bookingRepository.findById(id)
                .map((this ::toDTO))
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    @Override
    public List<BookingResponseDTO> getBookingByUserId(Long id) {
       return bookingRepository.findByUserId(id)
               .stream()
               .map(this ::toDTO)
               .toList();
    }

    @Override
    public List<BookingResponseDTO> getBookingByRouteId(Long id) {
        return bookingRepository.findByRouteId(id)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    //Fetch existing booking or throw error
    //Update booking relationships (user & route)
    @Override
    public BookingResponseDTO updateBooking(Long id, BookingRequestDTO dto) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found  whit id: " +id)) ;

        User user = userRepository.findById(dto.userId())
                .orElseThrow(() -> new RuntimeException(" User not found ")) ;

        Route route = routeRepository.findById(dto.routeId())
                .orElseThrow(() -> new RuntimeException("Route not found ")) ;

        booking.setUser(user);
        booking.setRoute(route);

        return toDTO(bookingRepository.save(booking)) ;
    }



    @Override
    public void deleteBooking(Long id) {
         bookingRepository.deleteById(id);
    }
}

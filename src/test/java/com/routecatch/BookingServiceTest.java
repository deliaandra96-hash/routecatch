package com.routecatch;

import com.routecatch.dto.BookingRequestDTO;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.routecatch.dto.BookingResponseDTO;
import com.routecatch.entity.Booking;
import com.routecatch.entity.Route;
import com.routecatch.entity.User;
import com.routecatch.enums.BookingStatus;
import com.routecatch.repository.BookingRepository;
import com.routecatch.repository.RouteRepository;
import com.routecatch.repository.UserRepository;

import com.routecatch.service.impl.BookingServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BookingServiceTest {

    @Mock
    private  BookingRepository bookingRepository;

    @Mock
    private  UserRepository userRepository;

    @Mock
    private  RouteRepository routeRepository;


    @InjectMocks
    BookingServiceImpl bookingService ;

    @Test
    void createBooking_success(){

        BookingRequestDTO requestDTO = new BookingRequestDTO(1L ,1L);

        User user = new User();
        user.setId(1L);
        user.setEmail("delia@email.com");
        user.setName("Delia");

        Route route = new Route();
        route.setId(1L);
        route.setLocation("London -Watfort");
        route.setDuration(120);
        route.setPrice(90);

        Booking booking = new Booking();
        booking.setId(1L);
        booking.setUser(user);
        booking.setRoute(route);

        booking.setStatus(BookingStatus.ON_HOLD);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(routeRepository.findById(1L)).thenReturn(Optional.of(route));
        when(bookingRepository.save(any(Booking.class)))
                .thenReturn(booking);


        BookingResponseDTO response =bookingService.createBooking(requestDTO);

        assertEquals(BookingStatus.ON_HOLD,
                response.status());
        assertEquals("Delia" ,
                response.userName());

        verify(userRepository).findById(1L);
        verify(routeRepository).findById(1L);
        verify(bookingRepository).save(any(Booking.class));


    }
}

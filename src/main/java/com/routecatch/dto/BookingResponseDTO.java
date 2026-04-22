package com.routecatch.dto;

import com.routecatch.enums.BookingStatus;

public record BookingResponseDTO(
        Long id ,
        String userName,
        String email,
        String location,
        int duration,
        double price,
        BookingStatus status
) {


}

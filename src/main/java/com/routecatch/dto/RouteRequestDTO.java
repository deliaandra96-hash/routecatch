package com.routecatch.dto;

public record RouteRequestDTO(

        String location ,
        int duration ,
        double price,
        Long companyId
) {
}

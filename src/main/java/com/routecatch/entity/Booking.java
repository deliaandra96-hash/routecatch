package com.routecatch.entity;


import com.routecatch.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bookings")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Booking {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    //Multiple bookings can belong to one user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    //Multiple bookings can be associated with one route
    @ManyToOne
    @JoinColumn(name = "route_id")
    private Route route ;


    @Enumerated(EnumType.STRING)
    private BookingStatus status = BookingStatus.ON_HOLD;
}

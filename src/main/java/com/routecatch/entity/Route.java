package com.routecatch.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "routes")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Route {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


    private Long id ;
    private String location ;
    private int duration ;
    private double price ;

    //Many routes belong to one company
    @ManyToOne
    @JoinColumn(name ="company_id")
    private Company company;
}

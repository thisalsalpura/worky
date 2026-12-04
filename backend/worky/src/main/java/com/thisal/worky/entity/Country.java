package com.thisal.worky.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "countries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 2)
    private String code;

    @Column(nullable = false, length = 20)
    private String name;

    @Column(nullable = false, length = 4)
    private String dial;

    @Column(nullable = false, length = 2)
    private String flagCode;

}
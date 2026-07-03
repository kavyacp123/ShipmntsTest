package com.demo.shipmnts.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Table
@Data
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false,unique = true)
    private  String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @OneToOne
    private User user_to;

    @OneToOne
    private  UserRecord userRecord;

    @Column
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime  acceptedAt;

}

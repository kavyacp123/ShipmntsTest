package com.demo.shipmnts.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@Data
@NoArgsConstructor
public class UserRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Id;



    @OneToOne
    @JoinColumn
    private User user;


}

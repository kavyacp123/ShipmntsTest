package com.demo.shipmnts.dto;


import jakarta.validation.constraints.Email;
import lombok.Data;
import lombok.NonNull;

@Data
public class Createdto {

    @NonNull
    private  String name;

    @Email
    private  String email;
}

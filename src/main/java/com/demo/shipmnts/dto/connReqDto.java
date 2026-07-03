package com.demo.shipmnts.dto;


import lombok.Data;
import lombok.NonNull;

@Data
public class connReqDto {

    @NonNull
    private Long to_Id;

    @NonNull
    private Long from_Id;

}

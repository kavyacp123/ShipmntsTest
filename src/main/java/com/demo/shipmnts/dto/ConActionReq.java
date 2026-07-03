package com.demo.shipmnts.dto;

import lombok.Data;

@Data
public class ConActionReq {
    private  Long connectionId;
    private String action;
}

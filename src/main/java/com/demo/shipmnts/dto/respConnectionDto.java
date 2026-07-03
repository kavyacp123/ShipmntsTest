package com.demo.shipmnts.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class respConnectionDto {
    private long ID;
    private long fromUserId;
    private long toUserId;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime acceptedAt;


}

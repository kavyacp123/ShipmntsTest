package com.demo.shipmnts.dto;

import lombok.Data;

@Data
public class connSuccDTO {
    private Long Id;
    private Long fromUserId;
    private Long toUserId;

    public connSuccDTO(Long id, Long fromUserId, Long toUserId) {
        Id = id;
        this.fromUserId = fromUserId;
        this.toUserId = toUserId;
    }
}

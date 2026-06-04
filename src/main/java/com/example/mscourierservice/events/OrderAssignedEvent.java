package com.example.mscourierservice.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class OrderAssignedEvent {
    private Long orderId;
    private Long courierId;
}

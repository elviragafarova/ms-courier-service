package com.example.mscourierservice.mapper;

import com.example.mscourierservice.dto.CourierRequestDto;
import com.example.mscourierservice.dto.CourierResponseDto;
import com.example.mscourierservice.dao.entity.Courier;

import static com.example.mscourierservice.enums.CourierStatus.FREE;

public class CourierMapper {
   public static Courier toEntity(CourierRequestDto request) {
        return Courier.builder()
                .id(request.getId())
                .name(request.getName())
                .status(FREE)
                .build();
    }

    public static CourierResponseDto toResponse(Courier courier) {
        return CourierResponseDto.builder()
                .id(courier.getId())
                .name(courier.getName())
                .status(courier.getStatus())
                .createdAt(courier.getCreatedAt())
                .updatedAt(courier.getUpdatedAt())
                .build();
    }
}

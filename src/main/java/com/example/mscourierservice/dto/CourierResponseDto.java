package com.example.mscourierservice.dto;

import com.example.mscourierservice.enums.CourierStatus;
import jdk.jshell.Snippet;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourierResponseDto {
    private Long id;
    private String name;
    private CourierStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}

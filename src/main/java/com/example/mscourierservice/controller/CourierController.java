package com.example.mscourierservice.controller;

import com.example.mscourierservice.dto.CourierRequestDto;
import com.example.mscourierservice.dto.CourierResponseDto;
import com.example.mscourierservice.enums.CourierStatus;
import com.example.mscourierservice.service.CourierService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/couriers")
@RequiredArgsConstructor
public class CourierController {
    private final CourierService courierService;

    @GetMapping
    public List<CourierResponseDto> getAllCouriers(){
        return courierService.getAllCouriers();
    }

    @GetMapping("/{id}")
    public CourierResponseDto getCourierById(@PathVariable Long id){
        return courierService.getCourierById(id);
    }

    @GetMapping("/available")
    public List<CourierResponseDto> getAvailableCouriers(){
        return courierService.getAvailableCouriers();
    }

    @PutMapping("/{id}/status")
    public void updateCourierStatus(@PathVariable Long id, @RequestParam CourierStatus status){
        courierService.updateCourierStatus(id, status);
    }

    @PostMapping
    @ResponseStatus(CREATED)
    public void createCourier(@RequestBody CourierRequestDto courierRequestDto){
        courierService.createCourier(courierRequestDto);
    }

}

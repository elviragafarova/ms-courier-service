package com.example.mscourierservice.service;

import com.example.mscourierservice.dao.entity.Courier;
import com.example.mscourierservice.dto.CourierRequestDto;
import com.example.mscourierservice.dto.CourierResponseDto;
import com.example.mscourierservice.enums.CourierStatus;
import com.example.mscourierservice.exceptions.CourierNotFoundException;
import com.example.mscourierservice.mapper.CourierMapper;
import com.example.mscourierservice.dao.repository.CourierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.example.mscourierservice.enums.CourierStatus.FREE;

@Service
@RequiredArgsConstructor
public class CourierService {
    private final CourierRepository courierRepository;

    public List<CourierResponseDto> getAllCouriers(){
        List<Courier> couriers = courierRepository.findAll();
        return mapToResponseList(couriers);
    }

    public CourierResponseDto getCourierById(Long id){
        var courier = fetchCourierIfExists(id);
        return CourierMapper.toResponse(courier);
    }

    public List<CourierResponseDto> getAvailableCouriers(){
        List<Courier> couriers = courierRepository.findByStatus(FREE);
        return mapToResponseList(couriers);
    }

    public void updateCourierStatus(Long id, CourierStatus status){
        var courier = fetchCourierIfExists(id);
        courier.setStatus(status);
        courierRepository.save(courier);
    }

    public void createCourier(CourierRequestDto courierRequestDto){
        var courier = CourierMapper.toEntity(courierRequestDto);
        courierRepository.save(courier);
    }

    private Courier fetchCourierIfExists(Long id) {
        return courierRepository
                .findById(id)
                .orElseThrow(() -> new CourierNotFoundException("Courier not found with id: " + id));
    }

    private List<CourierResponseDto> mapToResponseList(List<Courier> couriers) {
        List<CourierResponseDto> responseList = new ArrayList<>();
        for (Courier courier : couriers) {
            responseList.add(CourierMapper.toResponse(courier));
        }
        return responseList;
    }
}

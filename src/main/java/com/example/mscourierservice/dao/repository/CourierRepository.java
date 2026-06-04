package com.example.mscourierservice.dao.repository;

import com.example.mscourierservice.dao.entity.Courier;
import com.example.mscourierservice.enums.CourierStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourierRepository extends JpaRepository<Courier,Long> {
    List<Courier> findByStatus(CourierStatus status);
}

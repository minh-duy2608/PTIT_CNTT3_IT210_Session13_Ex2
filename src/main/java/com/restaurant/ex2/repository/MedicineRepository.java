package com.restaurant.ex2.repository;

import com.restaurant.ex2.entity.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicineRepository extends JpaRepository<Medicine, String> {
}

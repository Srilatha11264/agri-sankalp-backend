package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Farmer;

public interface FarmerRepository extends JpaRepository<Farmer, Long> {

}
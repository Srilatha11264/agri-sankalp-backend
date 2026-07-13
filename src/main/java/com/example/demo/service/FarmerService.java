package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.Farmer;

public interface FarmerService {

    Farmer saveFarmer(Farmer farmer);

    List<Farmer> getAllFarmers();

    Farmer getFarmerById(Long id);

    void deleteFarmer(Long id);
}
package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.Crop;

public interface CropService {

    Crop saveCrop(Crop crop);

    List<Crop> getAllCrops();

    Crop getCropById(Long id);

    void deleteCrop(Long id);
}
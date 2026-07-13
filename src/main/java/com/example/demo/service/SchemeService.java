package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.Scheme;

public interface SchemeService {

    Scheme saveScheme(Scheme scheme);

    List<Scheme> getAllSchemes();

    Scheme getSchemeById(Long id);

    void deleteScheme(Long id);
}
package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Scheme;
import com.example.demo.repository.SchemeRepository;
import com.example.demo.service.SchemeService;

@Service
public class SchemeServiceImpl implements SchemeService {

    @Autowired
    private SchemeRepository schemeRepository;

    @Override
    public Scheme saveScheme(Scheme scheme) {
        return schemeRepository.save(scheme);
    }

    @Override
    public List<Scheme> getAllSchemes() {
        return schemeRepository.findAll();
    }

    @Override
    public Scheme getSchemeById(Long id) {
        return schemeRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteScheme(Long id) {
        schemeRepository.deleteById(id);
    }
}
package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Scheme;
import com.example.demo.service.SchemeService;

@RestController
@RequestMapping("/schemes")
@CrossOrigin("*")
public class SchemeController {

    @Autowired
    private SchemeService schemeService;

    @PostMapping
    public Scheme saveScheme(@RequestBody Scheme scheme) {
        return schemeService.saveScheme(scheme);
    }

    @GetMapping
    public List<Scheme> getAllSchemes() {
        return schemeService.getAllSchemes();
    }

    @GetMapping("/{id}")
    public Scheme getSchemeById(@PathVariable Long id) {
        return schemeService.getSchemeById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteScheme(@PathVariable Long id) {
        schemeService.deleteScheme(id);
        return "Scheme Deleted Successfully";
    }
}
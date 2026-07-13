package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Scheme;

public interface SchemeRepository extends JpaRepository<Scheme, Long> {

}
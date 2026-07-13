package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.MarketPrice;
import com.example.demo.service.MarketPriceService;

@RestController
@RequestMapping("/marketprices")
@CrossOrigin("*")
public class MarketPriceController {

    @Autowired
    private MarketPriceService marketPriceService;

    @PostMapping
    public MarketPrice saveMarketPrice(@RequestBody MarketPrice marketPrice) {
        return marketPriceService.saveMarketPrice(marketPrice);
    }

    @GetMapping
    public List<MarketPrice> getAllMarketPrices() {
        return marketPriceService.getAllMarketPrices();
    }

    @GetMapping("/{id}")
    public MarketPrice getMarketPriceById(@PathVariable Long id) {
        return marketPriceService.getMarketPriceById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteMarketPrice(@PathVariable Long id) {
        marketPriceService.deleteMarketPrice(id);
        return "Market Price Deleted Successfully";
    }
}
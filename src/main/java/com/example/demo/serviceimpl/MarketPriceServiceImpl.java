package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.MarketPrice;
import com.example.demo.repository.MarketPriceRepository;
import com.example.demo.service.MarketPriceService;

@Service
public class MarketPriceServiceImpl implements MarketPriceService {

    @Autowired
    private MarketPriceRepository marketPriceRepository;

    @Override
    public MarketPrice saveMarketPrice(MarketPrice marketPrice) {
        return marketPriceRepository.save(marketPrice);
    }

    @Override
    public List<MarketPrice> getAllMarketPrices() {
        return marketPriceRepository.findAll();
    }

    @Override
    public MarketPrice getMarketPriceById(Long id) {
        return marketPriceRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteMarketPrice(Long id) {
        marketPriceRepository.deleteById(id);
    }
}
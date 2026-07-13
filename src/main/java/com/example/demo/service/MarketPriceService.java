package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.MarketPrice;

public interface MarketPriceService {

    MarketPrice saveMarketPrice(MarketPrice marketPrice);

    List<MarketPrice> getAllMarketPrices();

    MarketPrice getMarketPriceById(Long id);

    void deleteMarketPrice(Long id);
}
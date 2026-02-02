package com.Portfolio.manager.service;

import com.Portfolio.manager.dto.StockResponseDTO;

public interface StockService {
    StockResponseDTO fetchLivePrice(String symbol);
}

package com.Portfolio.manager.mapper;

import com.Portfolio.manager.bean.Stock;
import com.Portfolio.manager.dto.StockResponseDTO;

public class StockMapper {

    public static StockResponseDTO toDTO(Stock stock) {
        StockResponseDTO dto = new StockResponseDTO();
        dto.setSymbol(stock.getSymbol());
        dto.setName(stock.getName());
        dto.setCurrentPrice(stock.getCurrentPrice());
        return dto;
    }
}

package com.Portfolio.manager.controller;

import com.Portfolio.manager.dto.StockResponseDTO;
import com.Portfolio.manager.service.StockService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stocks")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @GetMapping("/live/{symbol}")
    public StockResponseDTO getLivePrice(@PathVariable String symbol) {
        return stockService.fetchLivePrice(symbol);
    }
}

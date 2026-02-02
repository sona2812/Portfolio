package com.Portfolio.manager.service;

import com.Portfolio.manager.bean.Stock;
import com.Portfolio.manager.dto.StockResponseDTO;
import com.Portfolio.manager.exception.StockNotFoundException;
import com.Portfolio.manager.mapper.StockMapper;
import com.Portfolio.manager.repo.StockRepository;
import org.springframework.stereotype.Service;
import yahoofinance.YahooFinance;

import java.io.IOException;
import java.math.BigDecimal;

@Service
public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;

    public StockServiceImpl(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    @Override
    public StockResponseDTO fetchLivePrice(String symbol) {

        Stock stock = stockRepository.findBySymbol(symbol)
                .orElseThrow(() -> new StockNotFoundException("Stock not found"));

        try {
            yahoofinance.Stock yahooStock =
                    YahooFinance.get(symbol + ".NS");

            BigDecimal price = yahooStock.getQuote().getPrice();

            if (price == null) {
                throw new RuntimeException("Price unavailable");
            }

            stock.setCurrentPrice(price);
            stockRepository.save(stock);

            return StockMapper.toDTO(stock);

        } catch (IOException e) {
            throw new RuntimeException("Failed to fetch live price");
        }
    }
}

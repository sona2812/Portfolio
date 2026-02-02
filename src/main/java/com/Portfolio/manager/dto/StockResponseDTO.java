package com.Portfolio.manager.dto;

import java.math.BigDecimal;

public class StockResponseDTO {

    private String symbol;
    private String name;
    private BigDecimal currentPrice;

    public String getSymbol() { return symbol; }
    public String getName() { return name; }
    public BigDecimal getCurrentPrice() { return currentPrice; }

    public void setSymbol(String symbol) { this.symbol = symbol; }
    public void setName(String name) { this.name = name; }
    public void setCurrentPrice(BigDecimal currentPrice) { this.currentPrice = currentPrice; }
}

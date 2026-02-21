package com.example.Binance;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PriceEvent {
	@JsonProperty("symbol")
    private String symbol;
	@JsonProperty("price")
    private String price;
	@JsonProperty("timestamp")
    private long timestamp;

    public PriceEvent(String symbol, String price, long timestamp) {
        this.symbol = symbol;
        this.price = price;
        this.timestamp = timestamp;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getPrice() {
        return price;
    }

    public long getTimestamp() {
        return timestamp;
    }
}

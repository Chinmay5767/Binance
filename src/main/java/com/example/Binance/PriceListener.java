package com.example.Binance;

@FunctionalInterface
public interface PriceListener {
    void onPrice(String price);
}


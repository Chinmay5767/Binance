package com.example.Binance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import com.example.Binance.PortfolioDTO;
import com.example.Binance.PriceEvent;
import com.example.Binance.services.LivePricePublisher;
import com.example.Binance.services.PortFolioService;

import reactor.core.publisher.Flux;

@RestController

public class FetchPriceController {
    @Autowired
    PortFolioService portFolioService;
    @Autowired
    LivePricePublisher livePricePublisher;
    
    @GetMapping(value = "/stream/{userId}")
    public List<PortfolioDTO> FetchUserPortfolio(@PathVariable Long userId) {
    	return portFolioService.fetchPortfolioPrices(userId);
		 
    }    
    
    @GetMapping(value = "/stream/prices", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<PriceEvent> stream() {
    	return livePricePublisher.flux();
		 
    } 
}


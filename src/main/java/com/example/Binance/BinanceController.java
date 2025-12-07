package com.example.Binance;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import ch.qos.logback.classic.Logger;
import reactor.core.publisher.Flux;
@RestController
public class BinanceController {
    
    private static final Logger logger = (Logger) LoggerFactory.getLogger(BinanceController.class);
    
    @Autowired
    private WebsocketService websocketService;
    
    @Autowired
    private PriceCache priceCache;
    
    @Autowired
    private NotifyToFutureSevice priceNotificationService;

//    @GetMapping("/{symbol}")
//    public CompletableFuture<ResponseEntity<Map<String, String>>> getPrice(@PathVariable String symbol) {
//        String pair = symbol.toUpperCase() + "USDT";
//        
//        logger.info("Fetching price for symbol: {}", pair);
//        
//        // Check if price is already in cache
//        String cachedPrice = priceCache.getPrice(pair);
//        if (cachedPrice != null) {
//            logger.info("Returning cached price for {}: {}", pair, cachedPrice);
//            return CompletableFuture.completedFuture(
//                ResponseEntity.ok(Map.of("symbol", pair, "price", cachedPrice))
//            );
//        }
//  
//        websocketService.subscribe(pair);
//        
//        // Wait for price with timeout
//        return priceNotificationService.waitForPrice(pair)
//                .thenApply(price -> {
//                    logger.info("Successfully returning price for {}: {}", pair, price);
//                    return ResponseEntity.ok(Map.of("symbol", pair, "price", price));
//                })
//                .exceptionally(throwable -> {
//                    logger.warn("Failed to get price for {}: {}", pair, throwable.getMessage());
//                    return ResponseEntity.status(HttpStatus.REQUEST_TIMEOUT)
//                            .body(Map.of(
//                                "error", "Price not received within timeout period"+throwable, 
//                                "symbol", pair
//                            ));
//                });
//    }
    
    @GetMapping(value = "/stream/{symbol}", 
            produces = MediaType.TEXT_EVENT_STREAM_VALUE)
public Flux<Map<String, String>> streamPrice(@PathVariable String symbol) {

    String pair = symbol.toUpperCase() + "USDT";

    websocketService.subscribe(pair);
   
    return Flux.interval(Duration.ofSeconds(1))
        .map(tick -> Map.of(
            "symbol", pair,
            "price", priceCache.getPrice(pair)
        ));
}
}


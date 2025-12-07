package com.example.Binance;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class NotifyToFutureSevice {
    
    private final Map<String, CompletableFuture<String>> pendingRequests = new ConcurrentHashMap<>();
    private static final Logger logger = LoggerFactory.getLogger(NotifyToFutureSevice.class);

    public CompletableFuture<String> waitForPrice(String symbol) {
        CompletableFuture<String> future = new CompletableFuture<>();
        pendingRequests.put(symbol, future);
        
       return future.orTimeout(5, TimeUnit.SECONDS);
     
      
     
        
       
    }

//    public void notifyPriceReceived(String symbol, String price) {
//        logger.debug("Notifying price received for {}: {}", symbol, price);
//        CompletableFuture<String> future = pendingRequests.get(symbol);
//        if (future != null && !future.isDone()) {
//            future.complete(price);
//            pendingRequests.remove(symbol);
//        }
//    }
//
//    public void cancelRequest(String symbol) {
//        pendingRequests.remove(symbol);
//    }

	
}

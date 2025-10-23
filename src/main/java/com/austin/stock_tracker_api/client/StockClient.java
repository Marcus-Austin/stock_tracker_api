package com.austin.stock_tracker_api.client;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.austin.stock_tracker_api.dto.AlphaVantageResponse;
import com.austin.stock_tracker_api.dto.StockOverviewResponse;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class StockClient {

    private final WebClient webClient;

    @Value("${alpha.vantage.api.key}")
    private String apiKey;

    public AlphaVantageResponse getStockQuote(final String symbol){
        return webClient.get()
        .uri(uriBuilder -> uriBuilder
        .queryParam("function", "GLOBAL_QUOTE")
        .queryParam("symbol", symbol)
        .queryParam("apikey", apiKey)
        .build())
        .retrieve()
        .bodyToMono(AlphaVantageResponse.class)
        .block();
    }

    public  StockOverviewResponse getStockOverview(final String symbol){
        return webClient.get()
        .uri(uriBuilder -> uriBuilder
        .queryParam("function", "OVERVIEW")
        .queryParam("symbol", symbol)
        .queryParam("apikey", apiKey)
        .build())
        .retrieve()
        .bodyToMono(StockOverviewResponse.class)
        .block();
    }

}

package com.austin.stock_tracker_api.service;
import org.springframework.stereotype.Service;

import com.austin.stock_tracker_api.client.StockClient;
import com.austin.stock_tracker_api.dto.AlphaVantageResponse;
import com.austin.stock_tracker_api.dto.StockOverviewResponse;
import com.austin.stock_tracker_api.dto.StockResponse;
@Service
public class StockService {

    private StockClient stockClient;

    public StockService(StockClient stockClient) {
        this.stockClient = stockClient;
    }

    public StockResponse getStockForSymbol(final String stockSymbol){
     AlphaVantageResponse response = stockClient.getStockQuote(stockSymbol);
        
        return StockResponse.builder()
         .symbol(response.globalQuote().symbol())
         .price(Double.parseDouble(response.globalQuote().price()))
            .lastUpdate(response.globalQuote().latestTradingDay())
         .build();
    }

    public StockOverviewResponse getStockOverviewForSymbol(final String symbol){
        return stockClient.getStockOverview(symbol);
    }
}

package com.austin.stock_tracker_api.dto;
import lombok.Builder;
@Builder
public record StockResponse(
    String symbol,
    double price,
    String lastUpdate
){

}

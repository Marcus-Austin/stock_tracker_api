package com.austin.stock_tracker_api.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient webClient(WebClient.Builder builder,
     @Value("${alpha.vantage.base.url}")
      String baseUrl) {
        return builder.baseUrl(baseUrl).build();
    }

}

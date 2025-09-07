package com.fastcampus.currencymonitor.service;

import com.fastcampus.currencymonitor.model.exchange.ExchangeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;

@Service
public class ExchangeService {

    private final RestClient restClient = RestClient.create();
    private final String apiUri;
    private final String authKey;

    public ExchangeService(@Value("${kexim.api-uri}") String apiUri, @Value("${kexim.auth-key}") String authKey) {
        this.apiUri = apiUri;
        this.authKey = authKey;
    }

    public ExchangeResponse getExchangeByCurrency(String currency) {
        ExchangeResponse[] exchangesResponse = restClient
                .get()
                .uri(apiUri + authKey)
                .retrieve()
                .body(ExchangeResponse[].class);

        if (exchangesResponse == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        return Arrays.stream(exchangesResponse)
                .filter(exchangeResponse -> exchangeResponse.cur_unit().equals(currency.toUpperCase()))
                .findFirst()
                .orElse(new ExchangeResponse("USD", "미국 달러", "1400"));
    }
}

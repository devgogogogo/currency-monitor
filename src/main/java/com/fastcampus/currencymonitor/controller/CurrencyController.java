package com.fastcampus.currencymonitor.controller;

import com.fastcampus.currencymonitor.model.currency.CurrencyResponse;
import com.fastcampus.currencymonitor.model.exchange.ExchangeResponse;
import com.fastcampus.currencymonitor.service.ExchangeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/currencies")
@RequiredArgsConstructor
public class CurrencyController {

    private final ExchangeService exchangeService;

    @GetMapping("/{currency}")
    public ResponseEntity<CurrencyResponse> getCurrency(@PathVariable String currency) {
        ExchangeResponse exchange = exchangeService.getExchangeByCurrency(currency);
        CurrencyResponse currencyResponse = CurrencyResponse.from(exchange);
        return ResponseEntity.ok(currencyResponse);
    }
}

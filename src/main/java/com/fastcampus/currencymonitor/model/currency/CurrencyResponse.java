package com.fastcampus.currencymonitor.model.currency;

import com.fastcampus.currencymonitor.model.exchange.ExchangeResponse;

public record CurrencyResponse(String unit, String name, Double rate) {

    public static CurrencyResponse from(ExchangeResponse exchangeResponse) {
        return new CurrencyResponse(
                exchangeResponse.cur_unit(),
                exchangeResponse.cur_nm(),
                Double.parseDouble(exchangeResponse.deal_bas_r().replace(",","")));// "," 때문에 오류가 날수있어서 지워버린다.
    }

}

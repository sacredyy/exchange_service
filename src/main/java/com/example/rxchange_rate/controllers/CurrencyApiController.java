package com.example.rxchange_rate.controllers;

import com.example.rxchange_rate.model.CodeEnum;
import com.example.rxchange_rate.model.Currency;
import com.example.rxchange_rate.services.CurrencyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class CurrencyApiController {
    private final CurrencyService currencyService;


    public CurrencyApiController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @GetMapping("/code")
    public String getCurrency(){
        return currencyService.getCurrency().getCode().toString();
    }

    @GetMapping("/currencies")
    @ResponseBody
    public Map<CodeEnum, Double> getCurrenciesApi() {
        return currencyService.getCurrencies();
    }
}

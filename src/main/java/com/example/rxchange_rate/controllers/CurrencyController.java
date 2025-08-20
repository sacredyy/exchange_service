package com.example.rxchange_rate.controllers;

import com.example.rxchange_rate.model.CodeEnum;
import com.example.rxchange_rate.services.CurrencyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class CurrencyController {
    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @GetMapping("/")
    public String index(Model model){
        String code = currencyService.getCurrency().getCode().toString();

        Map<CodeEnum, Double> result = currencyService.getCurrencies();
        model.addAttribute("code", code);
        model.addAttribute("currencies", result);
        return "index";
    }

    @PostMapping("/updateCurrency")
    public String updateCurrency(@RequestParam("currency") CodeEnum code){
        currencyService.updateCurrency(code);
        return ("redirect:/");

    }

}

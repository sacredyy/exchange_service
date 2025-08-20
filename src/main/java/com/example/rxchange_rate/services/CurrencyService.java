package com.example.rxchange_rate.services;

import com.example.rxchange_rate.model.CodeEnum;
import com.example.rxchange_rate.model.Currency;
import com.example.rxchange_rate.repo.CurrencyRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.aspectj.apache.bcel.classfile.Code;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;

@Service
public class CurrencyService {
    private CurrencyRepository currencyRepository;


    public CurrencyService(CurrencyRepository currencyRepository) {
        this.currencyRepository = currencyRepository;
    }

    public Currency getCurrency(){
        Optional<Currency> curr = currencyRepository.findById(1L);
        if(curr.isEmpty()){
            Currency currency = new Currency(CodeEnum.USD);
            return currencyRepository.save(currency);
        }
        return curr.get();
    }

    public void updateCurrency(CodeEnum code){
        currencyRepository.updateCode(code);
    }

    public Map<CodeEnum, Double> getCurrencies() {
        try {
            String baseCurrency = getCurrency().getCode().toString();
            String apiKey = "a3f406d0a5-deb8342347-t1aaja";
            String target = "USD,EUR,PLN,UAH";
            String url = "https://api.fastforex.io/fetch-multi?from=" + baseCurrency + "&to=" + target + "&api_key=" + apiKey;
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            ObjectMapper mapper = new ObjectMapper();
            JsonNode json = mapper.readTree(response.body());

            if (!json.has("results")) {
                throw new RuntimeException("error");
            }
            JsonNode res = json.path("results");
            Map<CodeEnum, Double> result = new HashMap<>();
            Iterator<Map.Entry<String, JsonNode>> field = res.fields();
            while (field.hasNext()) {
                Map.Entry<String, JsonNode> entry = field.next();
                String currencyCode = entry.getKey();
                double rate = entry.getValue().asDouble();

                try {
                    CodeEnum codeEnum = CodeEnum.valueOf(currencyCode);
                    result.put(codeEnum, rate);
                }  catch (IllegalArgumentException e) {
                    System.out.println("illegal argument " + currencyCode);
                }
            }
            return result;
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

package com.example.testcryptoexchange.controller;

import com.example.testcryptoexchange.model.BuyCryptoRequest;
import com.example.testcryptoexchange.service.CryptoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class CryptoController {

    @Autowired
    private CryptoService cryptoService;

    @GetMapping("/cryptos")
    public Map<String, String> getSupportedCryptos() {
        return cryptoService.getSupportedCryptos();
    }

    @PostMapping("/buyCrypto")
    public Map<String, Object> buyCrypto(@RequestBody BuyCryptoRequest request) {
        double usdValue = cryptoService.convertToUsd(request.getAmount(), request.getCurrency());
        double cryptoPriceUsd = cryptoService.getCryptoPriceInUsd(request.getCrypto());
        double cryptoAmount = cryptoService.calculateCryptoAmount(usdValue, cryptoPriceUsd);

        Map<String, Object> result = new HashMap<>();
        result.put("fiat_amount", request.getAmount() + " " + request.getCurrency());
        result.put("usd_value", usdValue);
        result.put("crypto", request.getCrypto());
        result.put("crypto_price_usd", cryptoPriceUsd);
        result.put("crypto_amount", cryptoAmount);

        return result;
    }
}

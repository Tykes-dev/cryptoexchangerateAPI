package com.example.testcryptoexchange.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

@Service
public class CryptoService {

    private final RestTemplate restTemplate = new RestTemplate();

    // Supported cryptos
    private final Map<String, String> supported = new HashMap<>() {{
        put("BTC", "bitcoin");
        put("ETH", "ethereum");
        put("DOGE", "dogecoin");
    }};

    public Map<String, String> getSupportedCryptos() {
        return supported;
    }

    public double convertToUsd(double amount, String fromCurrency) {
        String url = "https://v6.exchangerate-api.com/v6/c7115e2e2a14ad7e320effdf/latest/" + fromCurrency;
        Map response = restTemplate.getForObject(url, Map.class);

        if (response != null && response.containsKey("conversion_rates")) {
            Map<String, Object> rates = (Map<String, Object>) response.get("conversion_rates");
            Number rateNum = (Number) rates.get("USD");   // ✅ safe: handles Integer or Double
            double rate = rateNum.doubleValue();          // ✅ always converts to double
            return amount * rate;
        }
        throw new RuntimeException("Unable to fetch exchange rate");
    }




    // Get crypto price in USD from CoinGecko
    public double getCryptoPriceInUsd(String crypto) {
        String coinId = supported.get(crypto.toUpperCase());
        if (coinId == null) throw new RuntimeException("Unsupported crypto: " + crypto);

        String url = "https://api.coingecko.com/api/v3/simple/price?ids=" + coinId + "&vs_currencies=usd";
        Map response = restTemplate.getForObject(url, Map.class);

        if (response != null && response.containsKey(coinId)) {
            Map<String, Object> data = (Map<String, Object>) response.get(coinId);

            // ✅ FIX: use Number to handle Integer OR Double
            Number priceNum = (Number) data.get("usd");
            if (priceNum == null) throw new RuntimeException("Price not available for " + coinId);

            return priceNum.doubleValue();   // ✅ safe conversion
        }

        throw new RuntimeException("Unable to fetch crypto price");
    }


    public double calculateCryptoAmount(double usdAmount, double cryptoPriceUsd) {
        return usdAmount / cryptoPriceUsd;
    }
}

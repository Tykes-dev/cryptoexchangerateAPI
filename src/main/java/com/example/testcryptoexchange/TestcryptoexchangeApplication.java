package com.example.testcryptoexchange;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class TestcryptoexchangeApplication {

    public static void main(String[] args) {
        SpringApplication.run(TestcryptoexchangeApplication.class, args);
    }

}

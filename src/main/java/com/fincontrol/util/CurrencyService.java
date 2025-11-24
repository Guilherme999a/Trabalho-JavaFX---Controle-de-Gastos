package com.fincontrol.util;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CurrencyService {
    private static final String API_URL = "https://economia.awesomeapi.com.br/json/last/USD-BRL";

    public double getUSDtoBRLRate() {
        try {
            URL url = new URL(API_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder content = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            in.close();
            conn.disconnect();

            // Parse JSON response
            JsonObject jsonObject = JsonParser.parseString(content.toString()).getAsJsonObject();
            JsonObject usdBrl = jsonObject.getAsJsonObject("USDBRL");
            return usdBrl.get("bid").getAsDouble();

        } catch (Exception e) {
            System.err.println("Erro ao obter cotação: " + e.getMessage());
            return 0.0;
        }
    }
}
package com.citibank.aem.core.services;

import org.json.JSONObject;
import org.osgi.service.component.annotations.Component;

import java.net.URL;
import java.net.HttpURLConnection;
import java.io.OutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Base64;

@Component(service = PayPalService.class)
public class PayPalService {

    private static final String CLIENT_ID = "AX2TXbvMMNhdHnt7QEZ7Ey9w3F53fh3MvRnayNXUC8o6R7Ddkf1-vTd28jc69AE90o45fq6hAm1KYC1b";
    private static final String SECRET = "EB3_QFHRBS3nO4E6sEfRJR96wuOwooQsQWjyR80MzJtg4sl57kVgdm37n3HkEabP9ufyZ09HpnCSmro9";

    private static final String BASE_URL = "https://api-m.sandbox.paypal.com";

    // 🔹 Step 1: Get Access Token
    private String getAccessToken() throws Exception {

        URL url = new URL(BASE_URL + "/v1/oauth2/token");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setRequestProperty("Accept", "application/json");
        conn.setRequestProperty("Accept-Language", "en_US");

        String auth = CLIENT_ID + ":" + SECRET;
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());

        conn.setRequestProperty("Authorization", "Basic " + encodedAuth);

        conn.setDoOutput(true);

        String payload = "grant_type=client_credentials";

        try (OutputStream os = conn.getOutputStream()) {
            os.write(payload.getBytes());
        }

        BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream()));

        StringBuilder response = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            response.append(line);
        }

        JSONObject json = new JSONObject(response.toString());

        return json.getString("access_token");
    }

    // 🔹 Step 2: Create Order
    public String createOrder() throws Exception {

        String accessToken = getAccessToken();

        URL url = new URL(BASE_URL + "/v2/checkout/orders");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setRequestProperty("Authorization", "Bearer " + accessToken);

        conn.setDoOutput(true);

        String payload = "{"
                + "\"intent\":\"CAPTURE\","
                + "\"purchase_units\":[{"
                + "\"amount\":{"
                + "\"currency_code\":\"USD\","
                + "\"value\":\"50.00\""
                + "}"
                + "}],"
                + "\"application_context\":{"
                + "\"return_url\":\"http://localhost:4502/content/citi-bank/us/en/success.html\","
                + "\"cancel_url\":\"http://localhost:4502/content/citi-bank/us/en/failed.html\""
                + "}"
                + "}";

        try (OutputStream os = conn.getOutputStream()) {
            os.write(payload.getBytes());
        }

        BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream()));

        StringBuilder response = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            response.append(line);
        }

        JSONObject json = new JSONObject(response.toString());

        // 🔹 Extract approval URL
        for (Object linkObj : json.getJSONArray("links")) {
            JSONObject link = (JSONObject) linkObj;
            if ("approve".equals(link.getString("rel"))) {
                return link.getString("href");
            }
        }

        throw new RuntimeException("No approval URL found");
    }
}
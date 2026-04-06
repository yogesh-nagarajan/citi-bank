// package com.citibank.aem.core.services;

// import org.json.JSONObject;
// import org.osgi.service.component.annotations.Component;

// import java.net.URL;
// import java.net.HttpURLConnection;
// import java.io.OutputStream;
// import java.io.BufferedReader;
// import java.io.InputStreamReader;
// import java.util.Base64;

// @Component(service = RazorpayService.class)
// public class RazorpayService {

//     private static final String KEY = "rzp_test_Sa4x7DsCazlspc";
//     private static final String SECRET = "S60oX2BQrDZdZWS3qKsyyaUK";

//     public String createPaymentLink() throws Exception {

//         URL url = new URL("https://api.razorpay.com/v1/payment_links");
//         HttpURLConnection conn = (HttpURLConnection) url.openConnection();

//         conn.setRequestMethod("POST");
//         conn.setRequestProperty("Content-Type", "application/json");

//         String auth = KEY + ":" + SECRET;
//         String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
//         conn.setRequestProperty("Authorization", "Basic " + encodedAuth);

//         conn.setDoOutput(true);

//         String payload = "{"
//                 + "\"amount\":50000,"
//                 + "\"currency\":\"INR\","
//                 + "\"description\":\"Test Payment\","
//                 + "\"callback_url\":\"http://localhost:4502/content/citi-bank/in/en/success.html\","
//                 + "\"callback_method\":\"get\""
//                 + "}";

//         try (OutputStream os = conn.getOutputStream()) {
//             os.write(payload.getBytes());
//         }

//         int status = conn.getResponseCode();

//         BufferedReader br = (status >= 200 && status < 300)
//                 ? new BufferedReader(new InputStreamReader(conn.getInputStream()))
//                 : new BufferedReader(new InputStreamReader(conn.getErrorStream()));

//         StringBuilder response = new StringBuilder();
//         String line;

//         while ((line = br.readLine()) != null) {
//             response.append(line);
//         }

//         JSONObject json = new JSONObject(response.toString());

//         return json.getString("short_url");
//     }
// }
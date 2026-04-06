package com.citibank.aem.core.services;

import com.stripe.Stripe;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;

import org.osgi.service.component.annotations.Component;

import java.util.ArrayList;
import java.util.List;

@Component(service = StripeService.class)
public class StripeService {

    private static final String SECRET_KEY = "sk_test_51TCDK40JPHYWCP9gNZFUN5dWJKWxTUTqorPpqYDZoOCyzx8eRV47SwpCv0QMWoUtJh9QTsYC3EVWEoofWJ3faIwB0001aazwjl"; // move to OSGi later

    public String createCheckoutSession() throws Exception {

        Stripe.apiKey = SECRET_KEY;

        List<SessionCreateParams.LineItem> lineItems = new ArrayList<>();

        lineItems.add(
                SessionCreateParams.LineItem.builder()
                        .setQuantity(1L)
                        .setPriceData(
                                SessionCreateParams.LineItem.PriceData.builder()
                                        .setCurrency("usd")
                                        .setUnitAmount(5000L)
                                        .setProductData(
                                                SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                        .setName("Test Product")
                                                        .build())
                                        .build())
                        .build());

        SessionCreateParams params = SessionCreateParams.builder()
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:4502/content/citi-bank/us/en/success.html")
                .setCancelUrl("http://localhost:4502/content/citi-bank/us/en/failed.html")
                .addAllLineItem(lineItems)
                .build();

        Session session = Session.create(params);

        return session.getUrl();
    }
}
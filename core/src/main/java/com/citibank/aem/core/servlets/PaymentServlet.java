package com.citibank.aem.core.servlets;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;

import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import java.io.IOException;

// Logger
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Stripe
import com.stripe.Stripe;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;

import java.util.ArrayList;
import java.util.List;

@Component(service = Servlet.class,
    property = {
        "sling.servlet.paths=/bin/paymentServlet",
        "sling.servlet.methods=POST",
        "sling.auth.requirements=-/bin/paymentServlet"
    }
)
public class PaymentServlet extends SlingAllMethodsServlet {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentServlet.class);

    private static final String SECRET_KEY = "sk_test_51TCDK40JPHYWCP9gNZFUN5dWJKWxTUTqorPpqYDZoOCyzx8eRV47SwpCv0QMWoUtJh9QTsYC3EVWEoofWJ3faIwB0001aazwjl";

    @Override
    protected void doPost(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws IOException {

        LOG.info("==== Payment Servlet Started ====");

        try {

            // ✅ 1. Get Referer
            String referer = request.getParameter("Referer");
            LOG.info("Referer URL: {}", referer);

            // ✅ 2. Determine country
            boolean isUS = referer != null && referer.contains("/us/");
            LOG.info("Is US Page: {}", isUS);

            if (isUS) {

                LOG.info("Executing Stripe Payment Flow");

                // ✅ 3. Set Stripe Key
                Stripe.apiKey = SECRET_KEY;

                // ✅ 4. Create Line Items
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
                                        .build()
                                )
                                .build()
                        )
                        .build()
                );

                LOG.info("Line items created");

                // ✅ 5. Create Stripe Session
                SessionCreateParams params = SessionCreateParams.builder()
                    .setMode(SessionCreateParams.Mode.PAYMENT)
                    .setSuccessUrl("/content/citi-bank/us/en/success.html")
                    .setCancelUrl("/content/citi-bank/us/en/failed.html")
                    .addAllLineItem(lineItems)
                    .build();

                LOG.info("Creating Stripe session...");

                Session session = Session.create(params);

                LOG.info("Stripe Session Created Successfully");
                LOG.info("Session ID: {}", session.getId());
                LOG.info("Checkout URL: {}", session.getUrl());

                // ✅ 6. Redirect
                response.sendRedirect(session.getUrl());
                LOG.info("Redirecting to Stripe checkout");

            } else {

                LOG.warn("Non-US page detected, redirecting to fallback payment");

                // ❌ Other country flow
                response.sendRedirect("https://your-other-payment.com");
            }

        } catch (Exception e) {

            LOG.error("Error occurred in Payment Servlet", e);

            response.setStatus(500);
            response.setContentType("application/json");

            String msg = e.getMessage() != null
                    ? e.getMessage().replace("\"", "\\\"")
                    : "Unknown error";

            response.getWriter().write("{\"error\":\"Payment failed\",\"details\":\"" + msg + "\"}");
        }

        LOG.info("==== Payment Servlet Ended ====");
    }
}
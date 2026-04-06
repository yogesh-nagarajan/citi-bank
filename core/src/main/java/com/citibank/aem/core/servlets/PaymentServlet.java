package com.citibank.aem.core.servlets;

import com.citibank.aem.core.services.PayPalService;
import com.citibank.aem.core.services.StripeService;
//import com.citibank.aem.core.services.RazorpayService;
import com.citibank.aem.core.utils.PaymentUtils;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.servlet.Servlet;
import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Component(service = Servlet.class, property = {
        "sling.servlet.paths=/bin/paymentServlet",
        "sling.servlet.methods=POST"
})
public class PaymentServlet extends SlingAllMethodsServlet {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentServlet.class);

    @Reference
    private StripeService stripeService;

    // @Reference
    // private RazorpayService razorpayService;

    @Reference
    private PayPalService payPalService;

    @Override
    protected void doPost(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws IOException {

        LOG.info("==== Payment Servlet Started ====");

        try {

            String referer = request.getHeader("Referer");

            if (PaymentUtils.isUS(referer)) {

                LOG.info("Routing to Stripe Service");
                String checkoutUrl = stripeService.createCheckoutSession();
                response.sendRedirect(checkoutUrl);

            } else if (PaymentUtils.isFR(referer)) {

                LOG.info("Routing to Razorpay Service");
                 String url = payPalService.createOrder();
                response.sendRedirect(url);
            } else {

                LOG.warn("Unsupported region");
                response.sendRedirect("/content/citi-bank/us/en/not-available.html");
            }

        } catch (Exception e) {

            LOG.error("Payment failed", e);
            response.setStatus(500);
            response.getWriter().write("{\"error\":\"Payment failed\"}");
        }

        LOG.info("==== Payment Servlet Ended ====");
    }
}
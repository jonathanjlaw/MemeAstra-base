/*package com.example.MemeAstra.service;

import com.stripe.Stripe;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class StripeService {

    @Value("${stripe.secret.key}")
    private String stripeSecretKey;

    public StripeService() {
        // Initialize Stripe API with your secret key
        Stripe.apiKey = stripeSecretKey;
    }

    public String createCheckoutSession(String successUrl, String cancelUrl) throws Exception {
        // Create the checkout session for subscription with a price of $5 per month
        SessionCreateParams params = SessionCreateParams.builder()
                .setPaymentMethodTypes(
                        java.util.List.of(SessionCreateParams.PaymentMethodType.CARD)
                )
                .setLineItems(
                        java.util.List.of(
                                SessionCreateParams.LineItem.builder()
                                        .setPriceData(
                                                SessionCreateParams.LineItem.PriceData.builder()
                                                        .setCurrency("usd")
                                                        .setProductData(
                                                                SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                                        .setName("Premium Membership")
                                                                        .build()
                                                        )
                                                        .setUnitAmount(500L) // Price set to $5 (500 cents)
                                                        .build()
                                        )
                                        .setQuantity(1L)
                                        .build()
                        )
                )
                .setMode(SessionCreateParams.Mode.SUBSCRIPTION)
                .setSuccessUrl(successUrl)
                .setCancelUrl(cancelUrl)
                .build();

        // Create the Stripe session
        Session session = Session.create(params);

        return session.getUrl();  // URL for Stripe Checkout
    }
}*/
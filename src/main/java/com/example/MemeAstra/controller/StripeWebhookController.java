/*package com.example.MemeAstra.controller;

import com.stripe.model.Event;
import com.stripe.net.Webhook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stripe/webhook")
public class StripeWebhookController {

    @Value("${stripe.webhook.secret}")
    private String endpointSecret;

    @PostMapping
    public String handleWebhook(@RequestBody String payload, @RequestHeader("Stripe-Signature") String sigHeader) {
        Event event;
        try {
            event = Webhook.constructEvent(payload, sigHeader, endpointSecret);
        } catch (Exception e) {
            return "Webhook error: " + e.getMessage();
        }

        if ("checkout.session.completed".equals(event.getType())) {
            // Handle the subscription created event
            handleCheckoutSessionCompleted(event);
        }

        return "Event processed successfully";
    }

    private void handleCheckoutSessionCompleted(Event event) {
        // Get the session data from the event
        String sessionId = event.getDataObjectDeserializer().getObject().get().getId();
        // Retrieve the session from Stripe API and get user information
        // Update user subscription status based on this session

        // Update user's premium status
        User user = getUserBySessionId(sessionId); // Implement your method to find the user
        if (user != null) {
            user.setPremium(true);
            userRepository.save(user);
        }
    }

    private User getUserBySessionId(String sessionId) {
        // Retrieve user by session ID or other method
        return new User();  // Placeholder
    }
}*/
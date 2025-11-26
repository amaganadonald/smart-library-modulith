package com.amagana.smartLibrary.subscription;

public interface SubscriptionService {

    Subscription addSubscription(); //api/subscriptions
    Subscription getSubscription(Long id); //api/subscriptions/me  → voir son abonnement
    Subscription renewSubscription(Long id); //api/subscriptions/{id}/renew → renouveler
}

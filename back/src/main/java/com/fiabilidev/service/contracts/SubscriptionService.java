package com.fiabilidev.service.contracts;

import com.fiabilidev.dto.contracts.SubscriptionDTO;

public interface SubscriptionService {

    /**
     * Subscribes a client to a specific contract.
     *
     * @param subscriptionDTO the subscription data transfer object
     */
    void subscribe(SubscriptionDTO subscriptionDTO);

    /**
     * Calculates the final price of a subscription based on the selected options.
     *
     * @param dto the subscription data transfer object
     * @return the final price of the subscription
     */
    Double calculateFinalPrice(SubscriptionDTO dto);
}

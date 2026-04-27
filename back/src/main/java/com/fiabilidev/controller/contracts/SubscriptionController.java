package com.fiabilidev.controller.contracts;

import com.fiabilidev.dto.contracts.SubscriptionDTO;
import com.fiabilidev.service.contracts.SubscriptionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(("api/subscriptions"))
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping
    public void subscribe(@RequestBody SubscriptionDTO subscriptionDTO) {
        subscriptionService.subscribe(subscriptionDTO);
    }

    @PostMapping("/final-price")
    public Double calculateFinalPrice(@RequestBody SubscriptionDTO dto) {
        return subscriptionService.calculateFinalPrice(dto);
    }

}
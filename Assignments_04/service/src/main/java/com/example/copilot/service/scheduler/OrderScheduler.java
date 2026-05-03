package com.example.copilot.service.scheduler;

import com.example.copilot.service.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderScheduler {

    private final OrderService orderService;

    @Scheduled(fixedRate = 3600000) // Run every hour
    public void cancelOldPendingOrders() {
        log.info("Starting scheduled task to cancel old pending orders...");
        orderService.cancelPendingOrdersOlderThan24Hours();
        log.info("Completed scheduled task to cancel old pending orders.");
    }
}

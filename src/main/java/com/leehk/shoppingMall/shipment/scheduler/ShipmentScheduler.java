package com.leehk.shoppingMall.shipment.scheduler;

import com.leehk.shoppingMall.inbound.dto.InBoundResult;
import com.leehk.shoppingMall.inbound.service.InboundService;
import com.leehk.shoppingMall.shipment.service.ShipmentBatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ShipmentScheduler {

    private final InboundService inboundService;
    private final ShipmentBatchService shipmentBatchService;

    @Scheduled(cron = "${assignment.shipment.batch-cron}")
    public void execute() {
        InBoundResult result = inboundService.execute();

        shipmentBatchService.execute(result);
    }
}

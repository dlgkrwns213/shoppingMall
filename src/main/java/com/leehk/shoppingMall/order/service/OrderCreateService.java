package com.leehk.shoppingMall.order.service;

import com.leehk.shoppingMall.ftp.service.FtpService;
import com.leehk.shoppingMall.global.log.MonitoringLog;
import com.leehk.shoppingMall.inbound.dto.InBoundResult;
import com.leehk.shoppingMall.inbound.service.InboundService;
import com.leehk.shoppingMall.order.Order;
import com.leehk.shoppingMall.order.mapper.OrderMapper;
import com.leehk.shoppingMall.order.parser.OrderXmlParser;
import com.leehk.shoppingMall.order.parser.dto.OrdersXml;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class OrderCreateService {

    private final InboundService inboundService;
    private final OrderXmlParser orderXmlParser;
    private final OrderMapper orderMapper;
    private final OrderService orderService;
    private final FtpService ftpService;

    @MonitoringLog("ORDER_CREATE")
    public void create() {
        InBoundResult result = inboundService.execute();

        OrdersXml ordersXml = orderXmlParser.parse(result.sampleXml());

        List<Order> orders = orderMapper.toOrders(
                result.applicantKey(),
                ordersXml
        );

        orderService.saveAll(result.orderDbConn(), orders);

        ftpService.send(result.ftpConn(), orders);
    }
}

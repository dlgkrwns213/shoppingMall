package com.leehk.shoppingMall.order.service;

import com.leehk.shoppingMall.inbound.dto.DbConnectionResult;
import com.leehk.shoppingMall.inbound.dto.FtpConnectionResult;
import com.leehk.shoppingMall.inbound.dto.InBoundResult;
import com.leehk.shoppingMall.ftp.service.FtpService;
import com.leehk.shoppingMall.inbound.service.InboundService;
import com.leehk.shoppingMall.order.Order;
import com.leehk.shoppingMall.order.mapper.OrderMapper;
import com.leehk.shoppingMall.order.parser.OrderXmlParser;
import com.leehk.shoppingMall.order.parser.dto.OrdersXml;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class OrderCreateServiceTest {

    @Mock
    private InboundService inboundService;

    @Mock
    private OrderXmlParser orderXmlParser;

    @Mock
    private OrderMapper orderMapper;

    @Mock
    private OrderService orderService;

    @Mock
    private FtpService ftpService;

    @InjectMocks
    private OrderCreateService orderCreateService;

    @Test
    void create_Success() {
        // given
        InBoundResult result = new InBoundResult(
                "APP001",
                new DbConnectionResult("jdbc:mysql://localhost:3306/order_db", "orderUser", "orderPassword", "ORDER_TB"),
                new DbConnectionResult("jdbc:mysql://localhost:3306/shipment_db", "shipmentUser", "shipmentPassword", "SHIPMENT_TB"),
                new FtpConnectionResult("localhost", 21, "ftpUser", "ftpPassword", "/upload"),
                """
                    <HEADER>
                        <USER_ID>U001</USER_ID>
                        <NAME>Hong</NAME>
                        <ADDRESS>Seoul</ADDRESS>
                        <STATUS>N</STATUS>
                    </HEADER>
                    <ITEM>
                        <USER_ID>U001</USER_ID>
                        <ITEM_ID>I001</ITEM_ID>
                        <ITEM_NAME>Keyboard</ITEM_NAME>
                        <PRICE>30000</PRICE>
                    </ITEM>
                    """
        );

        OrdersXml ordersXml = mock(OrdersXml.class);
        List<Order> orders = List.of(mock(Order.class));

        given(inboundService.execute()).willReturn(result);
        given(orderXmlParser.parse(result.sampleXml())).willReturn(ordersXml);
        given(orderMapper.toOrders(result.applicantKey(), ordersXml)).willReturn(orders);

        // when
        orderCreateService.create();

        // then
        verify(inboundService).execute();
        verify(orderXmlParser).parse(result.sampleXml());
        verify(orderMapper).toOrders(result.applicantKey(), ordersXml);
        verify(orderService).saveAll(result.orderDbConn(), orders);
        verify(ftpService).send(result.ftpConn(), orders);
    }
}

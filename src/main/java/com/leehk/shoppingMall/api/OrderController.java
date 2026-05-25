package com.leehk.shoppingMall.api;

import com.leehk.shoppingMall.global.response.ApiResponse;
import com.leehk.shoppingMall.global.response.SuccessCode;
import com.leehk.shoppingMall.order.service.OrderCreateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderCreateService orderCreateService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> create() {
        orderCreateService.create();

        return ResponseEntity.ok(
                ApiResponse.success(SuccessCode.OK)
        );
    }
}


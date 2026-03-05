package com.mescloud.manufacturing.controller;

import com.mescloud.common.web.ApiResponse;
import com.mescloud.manufacturing.model.WorkOrder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/work-orders")
public class WorkOrderController {

    @GetMapping
    public ApiResponse<List<WorkOrder>> list() {
        return ApiResponse.ok(List.of(
                new WorkOrder("WO-2026001", "PUMP-AX2", 100, "RELEASED"),
                new WorkOrder("WO-2026002", "MOTOR-B12", 60, "IN_PROGRESS")
        ));
    }

    @GetMapping("/{orderNo}")
    public ApiResponse<WorkOrder> detail(@PathVariable String orderNo) {
        return ApiResponse.ok(new WorkOrder(orderNo, "PUMP-AX2", 100, "IN_PROGRESS"));
    }
}

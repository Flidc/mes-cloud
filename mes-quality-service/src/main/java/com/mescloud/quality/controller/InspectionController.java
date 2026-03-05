package com.mescloud.quality.controller;

import com.mescloud.common.web.ApiResponse;
import com.mescloud.quality.client.ManufacturingClient;
import com.mescloud.quality.model.InspectionResult;
import com.mescloud.quality.model.WorkOrderSnapshot;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inspections")
public class InspectionController {

    private final ManufacturingClient manufacturingClient;

    public InspectionController(ManufacturingClient manufacturingClient) {
        this.manufacturingClient = manufacturingClient;
    }

    @GetMapping("/{orderNo}")
    public ApiResponse<InspectionResult> check(@PathVariable String orderNo) {
        ApiResponse<WorkOrderSnapshot> workOrder = manufacturingClient.getWorkOrder(orderNo);
        WorkOrderSnapshot snapshot = workOrder.data();
        String conclusion = snapshot == null ? "工单不存在" : "按抽样标准执行首检并记录";
        boolean passed = snapshot != null && snapshot.quantity() <= 100;
        return ApiResponse.ok(new InspectionResult(orderNo, "QA-01", passed, conclusion));
    }
}

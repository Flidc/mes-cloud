package com.mescloud.quality.client;

import com.mescloud.common.web.ApiResponse;
import com.mescloud.quality.model.WorkOrderSnapshot;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "mes-manufacturing-service")
public interface ManufacturingClient {

    @GetMapping("/work-orders/{orderNo}")
    ApiResponse<WorkOrderSnapshot> getWorkOrder(@PathVariable String orderNo);
}

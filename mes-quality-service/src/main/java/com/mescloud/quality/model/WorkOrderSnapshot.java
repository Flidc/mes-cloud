package com.mescloud.quality.model;

public record WorkOrderSnapshot(String orderNo, String productCode, int quantity, String status) {
}

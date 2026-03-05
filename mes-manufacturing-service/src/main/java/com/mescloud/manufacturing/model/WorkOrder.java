package com.mescloud.manufacturing.model;

public record WorkOrder(String orderNo, String productCode, int quantity, String status) {
}

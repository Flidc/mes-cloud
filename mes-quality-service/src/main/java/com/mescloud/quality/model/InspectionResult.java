package com.mescloud.quality.model;

public record InspectionResult(String orderNo, String inspector, boolean passed, String conclusion) {
}

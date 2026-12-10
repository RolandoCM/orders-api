package com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto;

public record GeneralResponse<T>(T response, String message, int status) {
}

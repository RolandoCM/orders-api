package com.liverpool.orders.orders.infrastructure.adapter.in.controller;

import com.liverpool.orders.orders.application.port.in.ManageCustomerUseCase;
import com.liverpool.orders.orders.application.port.in.OrdersQueryUseCase;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.CreateCustomerRequest;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.CustomerResponse;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.GeneralResponse;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.OrderResponse;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.UpdateCustomerRequest;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

  private final ManageCustomerUseCase customerService;
  private final OrdersQueryUseCase ordersQuery;
  private static final String MESSAGE = "exitoso";

  public CustomerController(ManageCustomerUseCase customerService, OrdersQueryUseCase ordersQuery) {
    this.customerService = customerService;
    this.ordersQuery = ordersQuery;
  }

  @PostMapping
  public ResponseEntity<GeneralResponse<CustomerResponse>> create(
      @Valid @RequestBody CreateCustomerRequest request) {
    CustomerResponse body =
        RestMapper.toResponse(customerService.create(RestMapper.toCommand(request)));
    var response = new GeneralResponse<>(body, MESSAGE, HttpStatus.CREATED.value());
    return ResponseEntity.created(URI.create("/api/v1/customers/" + body.userId())).body(response);
  }

  @GetMapping
  public List<CustomerResponse> getAll() {
    return customerService.getAll().stream().map(RestMapper::toResponse).toList();
  }

  @GetMapping("/{userId}")
  public CustomerResponse getById(@PathVariable String userId) {
    return RestMapper.toResponse(customerService.getById(userId));
  }

  @PutMapping("/{userId}")
  public CustomerResponse update(
      @PathVariable String userId, @Valid @RequestBody UpdateCustomerRequest request) {
    return RestMapper.toResponse(
        customerService.update(userId, RestMapper.toCommand(userId, request)));
  }

  @DeleteMapping("/{userId}")
  public ResponseEntity<Void> delete(@PathVariable String userId) {
    customerService.delete(userId);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/{userId}/orders")
  public ResponseEntity<List<OrderResponse>> getByUserId(@PathVariable String userId) {
    return ResponseEntity.status(HttpStatus.OK)
        .body(ordersQuery.findAllByUserId(userId).stream().map(RestMapper::toResponse).toList());
  }
}

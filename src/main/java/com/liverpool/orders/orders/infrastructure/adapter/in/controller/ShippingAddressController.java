package com.liverpool.orders.orders.infrastructure.adapter.in.controller;

import com.liverpool.orders.orders.application.port.in.ManageShippingAddressUseCase;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.ShippingAddressDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/customers/{userId}/shipping-address")
public class ShippingAddressController {
  private final ManageShippingAddressUseCase manageShippingAddress;

  public ShippingAddressController(ManageShippingAddressUseCase manageShippingAddress) {
    this.manageShippingAddress = manageShippingAddress;
  }

  @GetMapping
  public ResponseEntity<ShippingAddressDto> get(@PathVariable String userId) {
    return ResponseEntity.status(HttpStatus.OK)
        .body(RestMapper.toDto(manageShippingAddress.get(userId)));
  }

  @PutMapping
  public ResponseEntity<ShippingAddressDto> put(
      @PathVariable String userId, @Valid @RequestBody ShippingAddressDto shippingAddressDto) {
    return ResponseEntity.status(HttpStatus.OK)
        .body(
            RestMapper.toDto(
                manageShippingAddress.save(userId, RestMapper.toDomain(shippingAddressDto))));
  }

  @DeleteMapping
  public ResponseEntity<Void> delete(@PathVariable String userId) {
    manageShippingAddress.delete(userId);
    return ResponseEntity.noContent().build();
  }
}

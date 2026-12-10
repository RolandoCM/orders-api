package com.liverpool.orders.orders.infrastructure.adapter.in.controller;

import com.liverpool.orders.orders.domain.exception.CustomerAlreadyExistsException;
import com.liverpool.orders.orders.domain.exception.CustomerNotFoundException;
import com.liverpool.orders.orders.domain.exception.DomainException;
import com.liverpool.orders.orders.domain.exception.OrderNotFoundException;
import com.liverpool.orders.orders.domain.exception.ServiceException;
import com.liverpool.orders.orders.domain.exception.ShippingAddressNotFoundException;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.dto.Error;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

  private static final Logger LOG = LoggerFactory.getLogger(GlobalExceptionHandler.class);

  @ExceptionHandler({
    CustomerNotFoundException.class,
    OrderNotFoundException.class,
    ShippingAddressNotFoundException.class
  })
  public ResponseEntity<Error> handleNotFound(DomainException ex) {
    return problem(HttpStatus.NOT_FOUND, "Recurso no encontrado", ex.getMessage());
  }

  @ExceptionHandler(CustomerAlreadyExistsException.class)
  public ResponseEntity<Error> handleConflict(CustomerAlreadyExistsException ex) {
    return problem(HttpStatus.CONFLICT, "Cliente duplicado", ex.getMessage());
  }

  @ExceptionHandler(ServiceException.class)
  public ResponseEntity<Error> handleExternal(ServiceException ex) {
    LOG.error("Falla en servicio externo", ex);
    return problem(
        HttpStatus.SERVICE_UNAVAILABLE, "Servicio externo no disponible", ex.getMessage());
  }

  private static ResponseEntity<Error> problem(HttpStatus status, String title, String detail) {
    //ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
    //problem.setTitle(title);
    return new ResponseEntity<>(new Error(status.value(), title), status);
    //return problem;
  }
  /**
   * success:
   * {
   * "code":"200",
   * "msg":"exitoso",
   * "response":{
   *     []
   * }
   * }
   *
   *
   * [
   *   {
   *     "orderRef": "3010091676",
   *     "userId": "75c97531-abf5-4524-8107-90aa48d08efc",
   *     "itemId": "3010091676-1132351437",
   *     "skuId": "1132351437",
   *     "displayName": "Pantalón Levi´s",
   *     "quantity": 3,
   *     "deliveryStatus": "Compra en línea"
   *   }
   * ]
   *
   *
   * --------------------------------
   *
   * Error:
   * {
   * "code":"400",
   * "msg":"ocurrio un error no esperado"
   *
   * }
   */
}

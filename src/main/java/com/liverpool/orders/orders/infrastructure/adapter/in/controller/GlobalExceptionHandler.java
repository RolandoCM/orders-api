package com.liverpool.orders.orders.infrastructure.adapter.in.controller;

import com.liverpool.orders.orders.domain.exception.CustomerAlreadyExistsException;
import com.liverpool.orders.orders.domain.exception.CustomerNotFoundException;
import com.liverpool.orders.orders.domain.exception.DomainException;
import com.liverpool.orders.orders.domain.exception.OrderNotFoundException;
import com.liverpool.orders.orders.domain.exception.ServiceException;
import com.liverpool.orders.orders.domain.exception.ShippingAddressNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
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
  public ProblemDetail handleNotFound(DomainException ex) {
    return problem(HttpStatus.NOT_FOUND, "Recurso no encontrado", ex.getMessage());
  }

  @ExceptionHandler(CustomerAlreadyExistsException.class)
  public ProblemDetail handleConflict(CustomerAlreadyExistsException ex) {
    return problem(HttpStatus.CONFLICT, "Cliente duplicado", ex.getMessage());
  }

  @ExceptionHandler(ServiceException.class)
  public ProblemDetail handleExternal(ServiceException ex) {
    LOG.error("Falla en servicio externo", ex);
    return problem(
        HttpStatus.SERVICE_UNAVAILABLE, "Servicio externo no disponible", ex.getMessage());
  }

  private static ProblemDetail problem(HttpStatus status, String title, String detail) {
    ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
    problem.setTitle(title);
    return problem;
  }
}

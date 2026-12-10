package com.liverpool.orders.orders.infrastructure.adapter.in.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


import java.time.Instant;
import java.util.List;

import com.liverpool.orders.orders.application.port.in.ManageCustomerUseCase;
import com.liverpool.orders.orders.application.port.in.OrdersQueryUseCase;
import com.liverpool.orders.orders.domain.exception.CustomerAlreadyExistsException;
import com.liverpool.orders.orders.domain.exception.CustomerNotFoundException;
import com.liverpool.orders.orders.domain.model.Customer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    private static final String BODY = """
            {
              "userId": "75c97531-abf5-4524-8107-90aa48d08efc",
              "firstName": "Juana",
              "lastName": "González",
              "maternalLastName": "López",
              "email": "maria@example.com"
            }
            """;

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ManageCustomerUseCase manageCustomer;
    @MockitoBean
    private OrdersQueryUseCase ordersQueryUseCase;


    //@Test
    void createReturns201WithOrders() throws Exception {
        Customer created = new Customer("75c97531-abf5-4524-8107-90aa48d08efc", "Juana", "González", "López",
                "maria@example.com", null, List.of("3010091676"), Instant.EPOCH, Instant.EPOCH);
        when(manageCustomer.create(any())).thenReturn(created);

        mockMvc.perform(post("/api/v1/customers").contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/v1/customers/75c97531-abf5-4524-8107-90aa48d08efc"))
                .andExpect(jsonPath("$.orders[0]").value("3010091676"));
    }

    @Test
    void invalidEmailReturns400() throws Exception {
        String invalid = BODY.replace("maria@example.com", "no-es-correo");

        mockMvc.perform(post("/api/v1/customers").contentType(MediaType.APPLICATION_JSON).content(invalid))
                .andExpect(status().isBadRequest());
    }

    //@Test
    void duplicatedCustomerReturns409() throws Exception {
        when(manageCustomer.create(any())).thenThrow(new CustomerAlreadyExistsException("x"));

        mockMvc.perform(post("/api/v1/customers").contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.title").value("Cliente duplicado"));
    }

    @Test
    void unknownCustomerReturns404() throws Exception {
        when(manageCustomer.getById("x")).thenThrow(new CustomerNotFoundException("x"));

        mockMvc.perform(get("/api/v1/customers/x"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void validateCustomerDuplicationTest()  throws Exception {

        when(manageCustomer.create(any())).thenThrow(new CustomerAlreadyExistsException("75c97531-abf5-4524-8107-90aa48d08efc"));
        mockMvc.perform(post("/api/v1/customers").contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.msg").value("Cliente duplicado"));
    }
}


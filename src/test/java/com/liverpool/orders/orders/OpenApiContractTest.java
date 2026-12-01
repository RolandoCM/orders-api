package com.liverpool.orders.orders;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import com.liverpool.orders.orders.infrastructure.adapter.in.controller.CustomerController;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.OrderController;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.SearchController;
import com.liverpool.orders.orders.infrastructure.adapter.in.controller.ShippingAddressController;
import org.junit.jupiter.api.Test;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.yaml.snakeyaml.Yaml;

/**
 * Garantiza que el contrato {@code static/openapi.yaml} y los controladores no se desincronicen.
 *
 * <p>La documentación vive fuera del código (sin anotaciones de Swagger), así que esta prueba
 * es la que avisa si se agrega, quita o renombra un endpoint sin actualizar el contrato.</p>
 */
class OpenApiContractTest {

    private static final String CONTRACT = "/static/openapi.yaml";
    private static final Set<String> HTTP_METHODS = Set.of("get", "post", "put", "patch", "delete");
    private static final List<Class<?>> CONTROLLERS = List.of(
            CustomerController.class,
            ShippingAddressController.class,
            OrderController.class,
            SearchController.class);

    @Test
    void contractDocumentsExactlyTheImplementedEndpoints() throws IOException {
        assertEquals(implementedEndpoints(), documentedEndpoints());
    }

    private static Set<String> implementedEndpoints() {
        Set<String> endpoints = new TreeSet<>();
        for (Class<?> controller : CONTROLLERS) {
            RequestMapping base = controller.getAnnotation(RequestMapping.class);
            String prefix = base == null ? "" : first(base.value());
            for (Method method : controller.getDeclaredMethods()) {
                String endpoint = endpoint(method);
                if (endpoint != null) {
                    String[] parts = endpoint.split(" ", 2);
                    endpoints.add(parts[0] + " " + prefix + parts[1]);
                }
            }
        }
        return endpoints;
    }

    private static String endpoint(Method method) {
        if (method.isAnnotationPresent(GetMapping.class)) {
            return "GET " + first(method.getAnnotation(GetMapping.class).value());
        }
        if (method.isAnnotationPresent(PostMapping.class)) {
            return "POST " + first(method.getAnnotation(PostMapping.class).value());
        }
        if (method.isAnnotationPresent(PutMapping.class)) {
            return "PUT " + first(method.getAnnotation(PutMapping.class).value());
        }
        if (method.isAnnotationPresent(PatchMapping.class)) {
            return "PATCH " + first(method.getAnnotation(PatchMapping.class).value());
        }
        if (method.isAnnotationPresent(DeleteMapping.class)) {
            return "DELETE " + first(method.getAnnotation(DeleteMapping.class).value());
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private static Set<String> documentedEndpoints() throws IOException {
        Set<String> endpoints = new TreeSet<>();
        try (InputStream contract = OpenApiContractTest.class.getResourceAsStream(CONTRACT)) {
            assertNotNull(contract, "No se encontró " + CONTRACT);
            Map<String, Object> root = new Yaml().load(contract);
            Map<String, Map<String, Object>> paths = (Map<String, Map<String, Object>>) root.get("paths");
            paths.forEach((path, operations) -> operations.keySet().stream()
                    .filter(HTTP_METHODS::contains)
                    .forEach(httpMethod -> endpoints.add(httpMethod.toUpperCase() + " " + path)));
        }
        return endpoints;
    }

    private static String first(String[] values) {
        return values.length == 0 ? "" : values[0];
    }
}

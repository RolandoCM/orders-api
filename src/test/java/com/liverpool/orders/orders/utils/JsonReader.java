package com.liverpool.orders.orders.utils;

import tools.jackson.databind.JavaType;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class JsonReader {
    public static <T> List<T> readList(String resource, Class<T> type, ObjectMapper mapper) throws IOException {
        try (InputStream input = JsonReader.class.getResourceAsStream(resource)) {
            return read(input, type, mapper);
        }catch (IOException e) {
            throw new RuntimeException("Fail to read the file", e);
        }
    }
    public static <T> List<T> read(InputStream input, Class<T> type, ObjectMapper mapper) throws IOException {
        JavaType listType = mapper.getTypeFactory().constructCollectionType(List.class, type);
        List<T> result = mapper.readValue(input, listType);
        return result == null ? List.of() : List.copyOf(result);
    }

}

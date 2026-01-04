package com.automation.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;

/**
 * JSON utility class for handling JSON operations
 */
public class JSONUtils {
    private static final Logger logger = LogManager.getLogger(JSONUtils.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Read JSON file and return JsonNode
     *
     * @param filePath JSON file path
     * @return JsonNode
     */
    public static JsonNode readJSONFile(String filePath) {
        try {
            File file = new File(filePath);
            return objectMapper.readTree(file);
        } catch (IOException e) {
            logger.error("Error reading JSON file '{}': {}", filePath, e.getMessage());
            return null;
        }
    }

    /**
     * Convert object to JSON string
     *
     * @param object Object to convert
     * @return JSON string
     */
    public static String toJSONString(Object object) {
        try {
            return objectMapper.writeValueAsString(object);
        } catch (Exception e) {
            logger.error("Error converting object to JSON: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Convert JSON string to object
     *
     * @param jsonString JSON string
     * @param clazz      Target class
     * @param <T>        Type
     * @return Object instance
     */
    public static <T> T fromJSONString(String jsonString, Class<T> clazz) {
        try {
            return objectMapper.readValue(jsonString, clazz);
        } catch (Exception e) {
            logger.error("Error converting JSON to object: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Get value from JSON node by key
     *
     * @param jsonNode JSON node
     * @param key      Key
     * @return Value as string
     */
    public static String getValue(JsonNode jsonNode, String key) {
        if (jsonNode != null && jsonNode.has(key)) {
            return jsonNode.get(key).asText();
        }
        return null;
    }
}


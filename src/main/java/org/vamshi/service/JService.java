package org.vamshi.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class JService {
    private final ObjectMapper mapper = new ObjectMapper();

    public String encodeNode(String json, String nodeName) {

        try {
            JsonNode root = mapper.readTree(json);

            JsonNode node = root.get(nodeName);

            if (node == null) {
                throw new RuntimeException("Node not found: " + nodeName);
            }

            String value = node.asText();

            return Base64.getEncoder()
                    .encodeToString(value.getBytes(StandardCharsets.UTF_8));

        } catch (Exception e) {
            throw new RuntimeException("Invalid JSON");
        }
    }
}

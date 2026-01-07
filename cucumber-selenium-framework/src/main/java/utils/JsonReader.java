package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonReader {
    private static JsonNode jsonData;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            jsonData = mapper.readTree(new File("src/test/resources/testdata/loginData.json"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getValue(String key, String field) {
        return jsonData.get(key).get(field).asText();
    }
}

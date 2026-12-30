package org.agentelf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class NormalizeUtil {

    public static String normalize(String text) {
        List<String> lines = text.lines().toList().stream().filter(s -> !s.isBlank()).map(String::trim).toList();
        return String.join("\n", lines);
    }

    public static String normalizeFromResources(Class clazz, String path) throws IOException {
        try (InputStream inputStream = clazz.getResourceAsStream(path)) {
            String text = new String(inputStream.readAllBytes(),
                    StandardCharsets.UTF_8);
            List<String> lines = text.lines().toList().stream().filter(s -> !s.isBlank()).map(String::trim).toList();
            return String.join("\n", lines);
        }
    }

}
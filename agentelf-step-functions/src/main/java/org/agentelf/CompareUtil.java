package org.agentelf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.fail;

public class CompareUtil {

    public void compare(String newText, Class clazz, String path) throws IOException {
        try (InputStream inputStream = clazz.getResourceAsStream(path)) {

            List<String> newLines = newText.lines().toList().stream().filter(s -> !s.isBlank()).toList();
            String oldText = new String(inputStream.readAllBytes(),
                    StandardCharsets.UTF_8);
            List<String> oldLines = oldText.lines().toList().stream().filter(s -> !s.isBlank()).toList();
            int maxLines = Math.max(oldLines.size(), newLines.size());
            boolean different = false;
            for (int i = 0; i < maxLines; i++) {
                String oldLine = i < oldLines.size() ? oldLines.get(i) : null;
                String newLine = i < newLines.size() ? newLines.get(i) : null;
                if (!Objects.equals(oldLine, newLine)) {
                    different = true;
                }
            }
            if (different) {
                System.err.println("old text:");
                System.err.println("-------------------------------------");
                System.err.println(oldText);
                System.err.println("-------------------------------------");
                System.err.println("new text:");
                System.err.println("-------------------------------------");
                System.err.println(newText);
                System.err.println("-------------------------------------");
                fail("files are different");
            }
        }
    }
}
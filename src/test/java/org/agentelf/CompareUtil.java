package org.agentelf;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.fail;

public class CompareUtil {

    public void compare(String newText, String path) throws IOException {
        try (InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream(path)) {
            List<String> newLines = newText.lines().toList();
            List<String> oldLines = new String(
                    inputStream.readAllBytes(),
                    StandardCharsets.UTF_8
            ).lines().toList();
            int maxLines = Math.max(oldLines.size(), newLines.size());
            boolean different = false;

            for (int i = 0; i < maxLines; i++) {
                String oldLine = i < oldLines.size() ? oldLines.get(i) : null;
                String newLine = i < newLines.size() ? newLines.get(i) : null;
                if (!Objects.equals(oldLine, newLine)) {
                    different = true;

                    System.err.println("Difference at line " + (i + 1));
                    System.err.println("Old: " + oldLine);
                    System.err.println("New: " + newLine);
                    System.err.println();
                }
            }

            if (different) {
                System.err.println("new text:");
                System.err.println(newText);
                fail("files are different");
            }
        }
    }
}
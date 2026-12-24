package org.kulagin.orders.io;

import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class WriteToFile {
    public static void writeMapToFile(Map<String, BigDecimal> map, Path path) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            for (Map.Entry<String, BigDecimal> entry : map.entrySet()) {
                writer.write(entry.getKey() + " - " + entry.getValue().toPlainString());
                writer.newLine();
            }
        }
    }
}

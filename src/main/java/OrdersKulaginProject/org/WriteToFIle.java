package OrdersKulaginProject.org;

import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class WriteToFIle {
    public static void writeMapToFile(Map<String, BigDecimal> map, Path path) {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            for (Map.Entry<String, BigDecimal> entry : map.entrySet()) {
                writer.write(
                        entry.getKey() + " - " + entry.getValue().toPlainString()
                );
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Не удалось записать файл " + path + ": " + e.getMessage());
        }
    }
}

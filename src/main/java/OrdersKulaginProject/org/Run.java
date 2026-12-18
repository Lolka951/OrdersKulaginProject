package OrdersKulaginProject.org;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Run {
    private static final PricingConfig DEFAULT_PRICING = new PricingConfig(
            new BigDecimal("100"),
            new BigDecimal("0.50"),
            new BigDecimal("0.05")
    );

    public static List<Order> useAdapter(Path path) {
        String extension = getExtension(path);
        List<Order> orders = new ArrayList<>();
        if (extension.equals("txt")) {
            DelimetrFileReader delimetrFileReader = new DelimetrFileReader(path);
            try {
                return delimetrFileReader.readLines(path);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else if  (extension.isEmpty()) {
            HashTagFileReader hashTagFileReader = new HashTagFileReader(path);
            try {
                return hashTagFileReader.readLines(path);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            throw new IllegalArgumentException("Неподдерживаемое расширение: " + extension);
        }

    }

    public static String getExtension(Path path) {
        String fileName = path.getFileName().toString();
        int dotIndex = fileName.lastIndexOf('.');

        if (dotIndex <= 0 || dotIndex == fileName.length() - 1) {
            return "";
        }

        return fileName.substring(dotIndex + 1).toLowerCase(Locale.ROOT);
    }

    public static void start() {
        start(DEFAULT_PRICING);
    }

    public static void start(PricingConfig pricingConfig) {
        List<Path> inputPaths = List.of(
                Path.of("src/main/resources/discount_day.txt"),
                Path.of("src/main/resources/discount_day_without_ext")
        );

        List<Order> allOrders = new ArrayList<>();
        for (Path path : inputPaths) {
            allOrders.addAll(useAdapter(path));
        }

        OrdersHandler handler = new OrdersHandler(allOrders, pricingConfig);

        Path outputPath = Path.of("src/main/resources/discount_day_totals.txt");

        WriteToFIle.writeMapToFile(handler.packOrders(), outputPath);
    }
}

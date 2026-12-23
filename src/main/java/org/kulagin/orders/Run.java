package org.kulagin.orders;

import org.kulagin.orders.adapter.DelimetrFileReader;
import org.kulagin.orders.adapter.HashTagFileReader;
import org.kulagin.orders.adapter.OrderFileAdapter;
import org.kulagin.orders.config.PricingConfig;
import org.kulagin.orders.io.WriteToFile;
import org.kulagin.orders.model.Order;
import org.kulagin.orders.service.OrderProcessingService;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Run {
    private static final List<OrderFileAdapter> ADAPTERS = List.of(
            new DelimetrFileReader(),
            new HashTagFileReader()
    );

    private static final PricingConfig DEFAULT_PRICING = new PricingConfig(
            new BigDecimal("100"),
            new BigDecimal("0.50"),
            new BigDecimal("0.05")
    );

    public static List<Order> useAdapter(Path path) {
        OrderFileAdapter adapter = ADAPTERS.stream()
                .filter(candidate -> candidate.supports(path))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Нет адаптера для файла: " + path
                ));

        try {
            return adapter.read(path);
        } catch (IOException e) {
            throw new UncheckedIOException("Не удалось прочитать файл: " + path, e);
        }
    }

    public static void start() throws IOException {
        start(DEFAULT_PRICING);
    }

    public static void start(PricingConfig pricingConfig) throws IOException {
        List<Path> inputPaths = List.of(
                Path.of("src/main/resources/discount_day.txt"),
                Path.of("src/main/resources/discount_day_without_ext")
        );

        List<Order> allOrders = new ArrayList<>();
        for (Path path : inputPaths) {
            allOrders.addAll(useAdapter(path));
        }

        OrderProcessingService processingService = new OrderProcessingService(pricingConfig);

        Path outputPath = Path.of("src/main/resources/discount_day_totals.txt");

        WriteToFile.writeMapToFile(processingService.process(allOrders), outputPath);
    }
}

package org.kulagin.orders.adapter;

import org.kulagin.orders.io.FileNotFoundRuntimeException;
import org.kulagin.orders.model.Order;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class HashTagFileReader implements OrderFileAdapter {

    @Override
    public boolean supports(Path path) {
        Path fileName = path.getFileName();
        if (fileName == null) {
            return false;
        }

        String name = fileName.toString();
        int dotIndex = name.lastIndexOf('.');
        return dotIndex <= 0 || dotIndex == name.length() - 1;
    }

    @Override
    public List<Order> read(Path path) throws IOException {
        List<Order> orders = new ArrayList<>();
        String[] fields;

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                fields = line.split("#", -1);
                if (fields.length != 3) {
                    throw new IllegalArgumentException("Некорректная строка заказа: " + line);
                }
                LocalDateTime time = LocalDateTime.parse(fields[0]);
                String companyName = fields[1];
                int quantity = Integer.parseInt(fields[2]);
                orders.add(new Order(companyName, time, quantity));
            }
        } catch (NoSuchFileException e) {
            throw new FileNotFoundRuntimeException(path, e);
        }

        return orders;
    }
}

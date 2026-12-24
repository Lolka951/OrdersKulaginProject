package org.kulagin.orders.adapter;

import org.kulagin.orders.model.Order;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public interface OrderFileAdapter {
    boolean supports(Path path);

    List<Order> read(Path path) throws IOException;
}

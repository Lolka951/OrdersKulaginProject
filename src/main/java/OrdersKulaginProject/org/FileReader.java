package OrdersKulaginProject.org;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public abstract class FileReader {
    private final Path path;

    public FileReader(Path path) {
        this.path = path;
    }

    public Path getPath() {
        return path;
    }

    public abstract List<Order> readLines(Path path) throws IOException;
}

package OrdersKulaginProject.org;

import java.nio.file.Path;

public class FileNotFoundRuntimeException extends RuntimeException {
    public FileNotFoundRuntimeException(Path path, Throwable cause) {
        super("Файл не найден: " + path, cause);
    }
}

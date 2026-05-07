package videogames.db;

import org.basex.core.Context;
import org.basex.core.cmd.CreateDB;
import org.basex.core.cmd.DropDB;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class BaseXConnection implements AutoCloseable {
    private static final String DATABASE_NAME = "cataleg";
    private final Context context;

    public BaseXConnection() throws IOException {
        this.context = new Context();
        initializeDatabase();
    }

    public Context getContext() {
        return context;
    }

    private void initializeDatabase() throws IOException {
        Path tempFile = Files.createTempFile("cataleg", ".xml");
        try (InputStream in = BaseXConnection.class.getResourceAsStream("/cataleg.xml")) {
            if (in == null) {
                throw new IOException("Resource /cataleg.xml not found");
            }
            Files.copy(in, tempFile, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        }

        try {
            new DropDB(DATABASE_NAME).execute(context);
        } catch (Exception ignored) {
        }

        new CreateDB(DATABASE_NAME, tempFile.toString()).execute(context);
        Files.deleteIfExists(tempFile);
    }

    @Override
    public void close() throws IOException {
        try {
            context.close();
        } catch (Exception e) {
            throw new IOException("Error closing context", e);
        }
    }
}

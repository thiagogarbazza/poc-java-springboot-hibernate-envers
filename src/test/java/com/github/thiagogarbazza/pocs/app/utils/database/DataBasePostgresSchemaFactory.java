package com.github.thiagogarbazza.pocs.app.utils.database;

import lombok.RequiredArgsConstructor;
import lombok.extern.apachecommons.CommonsLog;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

import static java.text.MessageFormat.format;
import static java.time.temporal.ChronoUnit.MILLIS;
import static org.apache.commons.lang3.time.DurationFormatUtils.formatDuration;

@Component
@CommonsLog
@RequiredArgsConstructor
public class DataBasePostgresSchemaFactory {

    private static final MutableBoolean DB_CREATED = new MutableBoolean(false);
    private final DataSource dataSource;
    private final SessionFactory sessionFactory;

    public void create() {
        if (DB_CREATED.booleanValue() || alreadyCreated()) {
            log.info("[postgres] Existing schema.");
            return;
        }
        final LocalDateTime inicio = LocalDateTime.now();
        log.info("[postgres] Creating a schema.");
        createSchema();
        log.info("[postgres] Schema created in: " + formatDuration(MILLIS.between(inicio, LocalDateTime.now()), "HH:mm:ss.SSS", true));
    }

    private boolean alreadyCreated() {
        try (final var connection = dataSource.getConnection()) {
            try (final var statement = connection.createStatement()) {
                final var query = """
                        SELECT 1 AS n
                        FROM pg_catalog.pg_tables
                        WHERE schemaname NOT IN ('pg_catalog', 'information_schema')
                        FETCH FIRST 1 ROWS ONLY
                        """;
                try (final var resultSet = statement.executeQuery(query)) {
                    if (resultSet.next()) {
                        DB_CREATED.setValue(resultSet.getInt("n") == 1);
                        return DB_CREATED.booleanValue();
                    }
                    return false;
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(format("[postgres] Error checking if the schema has already been created."), e);
        }
    }

    private void createSchema() {
        sessionFactory.getSchemaManager().exportMappedObjects(true);
    }

    private void execute(final String file) {
        try (
                final var inputStream = getClass().getResourceAsStream(file);
                final var connection = dataSource.getConnection();
                final var statement = connection.createStatement()
        ) {
            final var query = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
            statement.execute(query);
        } catch (Exception e) {
            throw new RuntimeException(format("[postgres] Error executing the query: {0}", file), e);
        }
    }
}

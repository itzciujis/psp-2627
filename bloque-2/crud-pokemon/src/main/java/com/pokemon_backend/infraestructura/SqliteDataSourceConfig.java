package com.pokemon_backend.infraestructura;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Configuration
public class SqliteDataSourceConfig {

    @Bean
    public DataSource dataSource() throws IOException {
        Path database = databasePath();
        Files.createDirectories(database.getParent());

        HikariConfig config = new HikariConfig();
        config.setDriverClassName("org.sqlite.JDBC");
        config.setJdbcUrl("jdbc:sqlite:" + database.toAbsolutePath());
        config.setMaximumPoolSize(1);
        return new HikariDataSource(config);
    }

    static Path databasePath() {
        Path cwd = Path.of("").toAbsolutePath().normalize();
        if (cwd.getFileName() != null && "crud-pokemon".equals(cwd.getFileName().toString())) {
            return cwd.resolve("data/pokemon.db");
        }
        return cwd.resolve("bloque-2/crud-pokemon/data/pokemon.db");
    }
}

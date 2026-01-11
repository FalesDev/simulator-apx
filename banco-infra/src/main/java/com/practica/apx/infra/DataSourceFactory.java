package com.practica.apx.infra;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;
import java.util.Properties;

public class DataSourceFactory {

    private static final String PROPERTY_FILE = "application.properties";

    private static final HikariDataSource dataSource = createDataSource();

    private static HikariDataSource createDataSource() {
        return Optional.ofNullable(DataSourceFactory.class.getClassLoader().getResourceAsStream(PROPERTY_FILE))
                .map(DataSourceFactory::loadPropertiesFromStream)
                .map(DataSourceFactory::mapToHikariConfig)
                .map(HikariDataSource::new)
                .orElseThrow(() -> new RuntimeException("The file was not found.: " + PROPERTY_FILE));
    }

    private static Properties loadPropertiesFromStream(InputStream input) {
        try (InputStream is = input) {
            Properties props = new Properties();
            props.load(is);
            return props;
        } catch (IOException e) {
            throw new RuntimeException("Error reading properties", e);
        }
    }

    private static HikariConfig mapToHikariConfig(Properties props) {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(props.getProperty("db.url"));
        config.setUsername(props.getProperty("db.username"));
        config.setPassword(props.getProperty("db.password"));
        config.setDriverClassName(props.getProperty("db.driver"));

        int poolSize = Optional.ofNullable(props.getProperty("db.pool.size"))
                .map(Integer::parseInt)
                .orElse(5);

        config.setMaximumPoolSize(poolSize);
        return config;
    }

    public static DataSource getDataSource() {
        return dataSource;
    }
}

package com.practica.apx.infra;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

public class JdbcUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(JdbcUtils.class);
    private static final DataSource dataSource = DataSourceFactory.getDataSource();

    public static <T> Optional<T> queryForObject(String sql, RowMapper<T> mapper, Object... params) {
        return executeQuery(sql, rs -> {
            if (rs.next()) {
                return Optional.ofNullable(mapper.mapRow(rs));
            }
            return Optional.empty();
        }, params);
    }

    public static <T> List<T> queryForList(String sql, RowMapper<T> mapper, Object... params) {
        return executeQuery(sql, rs -> {
            List<T> result = new ArrayList<>();
            while (rs.next()) {
                result.add(mapper.mapRow(rs));
            }
            return result;
        }, params);
    }


    private static <R> R executeQuery(String sql, ResultSetExtractor<R> extractor, Object... params) {
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            setParameters(ps, params);

            try (ResultSet rs = ps.executeQuery()) {
                return extractor.extractData(rs);
            }

        } catch (SQLException e) {
            LOGGER.error("Error executing SQL: {}", sql, e);
            throw new RuntimeException("Database Error: " + e.getMessage(), e);
        }
    }

    private static void setParameters(PreparedStatement ps, Object... params) {
        if (params == null || params.length == 0) return;

        IntStream.range(0, params.length).forEach(i -> {
            try {
                ps.setObject(i + 1, params[i]);
            } catch (SQLException e) {
                throw new RuntimeException("Error setting parameter index " + i, e);
            }
        });
    }

    @FunctionalInterface
    private interface ResultSetExtractor<T> {
        T extractData(ResultSet rs) throws SQLException;
    }
}
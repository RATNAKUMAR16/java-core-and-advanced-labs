package io.github.ratnakumar16.labs.advanced;

import java.sql.*;
import java.util.*;

public final class SensorJdbcRepository {
    public record SensorRow(String id, String name, String category, double lastReading) { }

    private final String jdbcUrl;

    public SensorJdbcRepository(String jdbcUrl) {
        this.jdbcUrl = jdbcUrl;
    }

    public void initSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS lab_sensors (id VARCHAR(32) PRIMARY KEY, name VARCHAR(120) NOT NULL, category VARCHAR(64) NOT NULL, last_reading DOUBLE NOT NULL)";
        try (Connection c = DriverManager.getConnection(jdbcUrl); Statement st = c.createStatement()) {
            st.execute(sql);
        }
    }

    public void save(SensorRow row) throws SQLException {
        String sql = "INSERT INTO lab_sensors (id, name, category, last_reading) VALUES (?, ?, ?, ?)";
        try (Connection c = DriverManager.getConnection(jdbcUrl); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, row.id());
            ps.setString(2, row.name());
            ps.setString(3, row.category());
            ps.setDouble(4, row.lastReading());
            ps.executeUpdate();
        }
    }

    public Optional<SensorRow> findById(String id) throws SQLException {
        String sql = "SELECT id, name, category, last_reading FROM lab_sensors WHERE id = ?";
        try (Connection c = DriverManager.getConnection(jdbcUrl); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                return Optional.of(new SensorRow(rs.getString(1), rs.getString(2), rs.getString(3), rs.getDouble(4)));
            }
        }
    }
}

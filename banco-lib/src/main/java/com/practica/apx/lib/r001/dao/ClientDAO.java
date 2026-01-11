package com.practica.apx.lib.r001.dao;

import com.practica.apx.infra.JdbcUtils;

import java.util.*;

public class ClientDAO {
    public Map<String, Object> executeClientSearch(Map<String, Object> request) {
        String dni = (String) request.get("DNI");

        int pageNumber = Integer.parseInt((String) request.get("PAGINATION_KEY"));
        int pageSize = Integer.parseInt((String) request.get("PAGE_SIZE"));
        int offset = pageNumber * pageSize;

        String sqlData = "SELECT ID, DNI, NAME, ACC_NUMBER, AMOUNT, ACC_TYPE, DIR_STREET, DIR_CITY, DIR_ZIP " +
                "FROM CLIENTS " +
                "WHERE DNI LIKE ? " +
                "ORDER BY ID ASC " +
                "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

        String searchParam = (dni != null && !dni.isEmpty()) ? "%" + dni + "%" : "%";

        List<Map<String, Object>> elements = JdbcUtils.queryForList(sqlData, rs -> {
            Map<String, Object> row = new HashMap<>();
            row.put("DNI", rs.getString("DNI"));
            row.put("NAME", rs.getString("NAME"));

            row.put("ACC_NUMBER", rs.getString("ACC_NUMBER"));
            row.put("AMOUNT", rs.getBigDecimal("AMOUNT"));
            row.put("ACC_TYPE", rs.getString("ACC_TYPE"));

            row.put("DIR_STREET", rs.getString("DIR_STREET"));
            row.put("DIR_CITY", rs.getString("DIR_CITY"));
            row.put("DIR_ZIP", rs.getString("DIR_ZIP"));
            return row;
        }, searchParam, offset, pageSize);

        String sqlCount = "SELECT COUNT(*) AS TOTAL FROM CLIENTS WHERE DNI LIKE ?";

        Integer totalElements = JdbcUtils.queryForObject(sqlCount, rs -> rs.getInt("TOTAL"), searchParam)
                .orElse(0);

        Map<String, Object> result = new HashMap<>();
        result.put("elements", elements);
        result.put("totalElements", totalElements);

        return result;
    }
}

package com.example.bonus_api.repository;

import com.example.bonus_api.model.BonusRecord;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class BonusRecordRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public BonusRecordRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(BonusRecord record) {
        String sql = "INSERT INTO bonus_records (employee_id, review_year, total_kpi_score, category, bonus_percentage, bonus_amount, total_compensation) " +
                "VALUES (:employeeId, :reviewYear, :totalKpiScore, :category, :bonusPercentage, :bonusAmount, :totalCompensation)";

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("employeeId", record.getEmployeeId())
                .addValue("reviewYear", record.getReviewYear())
                .addValue("totalKpiScore", record.getTotalKpiScore())
                .addValue("category", record.getCategory())
                .addValue("bonusPercentage", record.getBonusPercentage())
                .addValue("bonusAmount", record.getBonusAmount())
                .addValue("totalCompensation", record.getTotalCompensation());

        jdbcTemplate.update(sql, params);
    }
}
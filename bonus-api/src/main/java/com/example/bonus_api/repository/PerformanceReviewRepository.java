package com.example.bonus_api.repository;

import com.example.bonus_api.dto.KpiSubmissionRequest;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PerformanceReviewRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public PerformanceReviewRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public boolean existsByEmployeeIdAndYear(Integer employeeId, Integer reviewYear) {
        String sql = "SELECT COUNT(*) FROM performance_reviews WHERE employee_id = :employeeId AND review_year = :reviewYear";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("employeeId", employeeId)
                .addValue("reviewYear", reviewYear);

        Integer count = jdbcTemplate.queryForObject(sql, params, Integer.class);
        return count != null && count > 0;
    }


    public void save(KpiSubmissionRequest request) {
        String sql = "INSERT INTO performance_reviews (employee_id, review_year, task_completion, attendance, team_collaboration, problem_solving, communication, leadership, client_satisfaction) " +
                "VALUES (:employeeId, :reviewYear, :tc, :at, :tcb, :ps, :com, :ld, :cs)";

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("employeeId", request.getEmployeeId())
                .addValue("reviewYear", request.getReviewYear())
                .addValue("tc", request.getTaskCompletion())
                .addValue("at", request.getAttendance())
                .addValue("tcb", request.getTeamCollaboration())
                .addValue("ps", request.getProblemSolving())
                .addValue("com", request.getCommunication())
                .addValue("ld", request.getLeadership())
                .addValue("cs", request.getClientSatisfaction());

        jdbcTemplate.update(sql, params);
    }
}
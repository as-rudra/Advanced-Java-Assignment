package com.example.bonus_api.repository;

import com.example.bonus_api.model.Employee;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class EmployeeRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public EmployeeRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<Employee> findById(Integer employeeId) {
        String sql = "SELECT * FROM employees WHERE employee_id = :employeeId";
        MapSqlParameterSource params = new MapSqlParameterSource("employeeId", employeeId);

        RowMapper<Employee> rowMapper = (rs, rowNum) -> {
            Employee emp = new Employee();
            emp.setEmployeeId(rs.getInt("employee_id"));
            emp.setName(rs.getString("name"));
            emp.setBaseSalary(rs.getDouble("base_salary"));
            emp.setRole(rs.getString("role"));
            return emp;
        };

        return jdbcTemplate.query(sql, params, rowMapper).stream().findFirst();
    }
}
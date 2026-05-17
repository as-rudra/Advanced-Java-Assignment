package com.example.bonus_api.service;

import com.example.bonus_api.dto.KpiSubmissionRequest;
import com.example.bonus_api.model.BonusRecord;
import com.example.bonus_api.model.Employee;
import com.example.bonus_api.repository.BonusRecordRepository;
import com.example.bonus_api.repository.EmployeeRepository;
import com.example.bonus_api.repository.PerformanceReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BonusCalculationService {

    private final EmployeeRepository employeeRepository;
    private final PerformanceReviewRepository reviewRepository;
    private final BonusRecordRepository bonusRecordRepository;

    public BonusCalculationService(EmployeeRepository employeeRepository,
                                   PerformanceReviewRepository reviewRepository,
                                   BonusRecordRepository bonusRecordRepository) {
        this.employeeRepository = employeeRepository;
        this.reviewRepository = reviewRepository;
        this.bonusRecordRepository = bonusRecordRepository;
    }

    @Transactional
    public BonusRecord processBonus(KpiSubmissionRequest request) {

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + request.getEmployeeId()));

        if (reviewRepository.existsByEmployeeIdAndYear(request.getEmployeeId(), request.getReviewYear())) {
            throw new RuntimeException("A review already exists for this employee for the year " + request.getReviewYear());
        }


        int totalKpi = request.getTaskCompletion() + request.getAttendance() +
                request.getTeamCollaboration() + request.getProblemSolving() +
                request.getCommunication() + request.getLeadership() +
                request.getClientSatisfaction();

        String category;
        double bonusPercentage;

        if (totalKpi >= 90) {
            category = "Gold Tier";
            bonusPercentage = 20.0;
        } else if (totalKpi >= 75) {
            category = "Silver Tier";
            bonusPercentage = 12.0;
        } else if (totalKpi >= 60) {
            category = "Bronze Tier";
            bonusPercentage = 5.0;
        } else {
            category = "No Tier";
            bonusPercentage = 0.0;
        }

        double bonusAmount = (employee.getBaseSalary() * bonusPercentage) / 100;
        double totalCompensation = employee.getBaseSalary() + bonusAmount;
        reviewRepository.save(request);


        BonusRecord record = new BonusRecord();
        record.setEmployeeId(employee.getEmployeeId());
        record.setReviewYear(request.getReviewYear());
        record.setTotalKpiScore(totalKpi);
        record.setCategory(category);
        record.setBonusPercentage(bonusPercentage);
        record.setBonusAmount(bonusAmount);
        record.setTotalCompensation(totalCompensation);

        bonusRecordRepository.save(record);
        return record;
    }
}
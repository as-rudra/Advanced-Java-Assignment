package com.example.bonus_api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class KpiSubmissionRequest {

    @NotNull(message = "Employee ID is required")
    private Integer employeeId;

    @NotNull(message = "Review year is required")
    private Integer reviewYear;

    @Min(value = 0, message = "Score cannot be negative")
    @Max(value = 25, message = "Task Completion max is 25")
    private Integer taskCompletion;

    @Min(value = 0)
    @Max(value = 15, message = "Attendance max is 15")
    private Integer attendance;

    @Min(value = 0)
    @Max(value = 15, message = "Team Collaboration max is 15")
    private Integer teamCollaboration;

    @Min(value = 0)
    @Max(value = 15, message = "Problem Solving max is 15")
    private Integer problemSolving;

    @Min(value = 0)
    @Max(value = 10, message = "Communication max is 10")
    private Integer communication;

    @Min(value = 0)
    @Max(value = 10, message = "Leadership max is 10")
    private Integer leadership;

    @Min(value = 0)
    @Max(value = 10, message = "Client Satisfaction max is 10")
    private Integer clientSatisfaction;

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public Integer getReviewYear() {
        return reviewYear;
    }

    public void setReviewYear(Integer reviewYear) {
        this.reviewYear = reviewYear;
    }

    public Integer getTaskCompletion() {
        return taskCompletion;
    }

    public void setTaskCompletion(Integer taskCompletion) {
        this.taskCompletion = taskCompletion;
    }

    public Integer getAttendance() {
        return attendance;
    }

    public void setAttendance(Integer attendance) {
        this.attendance = attendance;
    }

    public Integer getTeamCollaboration() {
        return teamCollaboration;
    }

    public void setTeamCollaboration(Integer teamCollaboration) {
        this.teamCollaboration = teamCollaboration;
    }

    public Integer getProblemSolving() {
        return problemSolving;
    }

    public void setProblemSolving(Integer problemSolving) {
        this.problemSolving = problemSolving;
    }

    public Integer getCommunication() {
        return communication;
    }

    public void setCommunication(Integer communication) {
        this.communication = communication;
    }

    public Integer getLeadership() {
        return leadership;
    }

    public void setLeadership(Integer leadership) {
        this.leadership = leadership;
    }

    public Integer getClientSatisfaction() {
        return clientSatisfaction;
    }

    public void setClientSatisfaction(Integer clientSatisfaction) {
        this.clientSatisfaction = clientSatisfaction;
    }
}
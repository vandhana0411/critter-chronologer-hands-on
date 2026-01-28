package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.entity.EmployeeSkill;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class ScheduleDTO {

    private Long internalId;
    private List<Long> employeeRefs;
    private List<Long> petRefs;
    private LocalDate serviceDate;
    private Set<EmployeeSkill> skillSet;

    // ===== methods required by tests =====

    public Long getId() {
        return internalId;
    }

    public void setId(Long id) {
        this.internalId = id;
    }

    public List<Long> getEmployeeIds() {
        return employeeRefs;
    }

    public void setEmployeeIds(List<Long> employeeIds) {
        this.employeeRefs = employeeIds;
    }

    public List<Long> getPetIds() {
        return petRefs;
    }

    public void setPetIds(List<Long> petIds) {
        this.petRefs = petIds;
    }

    public LocalDate getDate() {
        return serviceDate;
    }

    public void setDate(LocalDate date) {
        this.serviceDate = date;
    }

    public Set<EmployeeSkill> getActivities() {
        return skillSet;
    }

    public void setActivities(Set<EmployeeSkill> activities) {
        this.skillSet = activities;
    }
}

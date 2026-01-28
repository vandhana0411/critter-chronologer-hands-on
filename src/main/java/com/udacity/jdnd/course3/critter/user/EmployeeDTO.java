package com.udacity.jdnd.course3.critter.user;

import com.udacity.jdnd.course3.critter.entity.EmployeeSkill;

import java.time.DayOfWeek;
import java.util.Set;

public class EmployeeDTO {

    private Long employeeId;
    private String employeeName;
    private Set<EmployeeSkill> capabilitySet;
    private Set<DayOfWeek> availabilityDays;

    public Long getId() {
        return employeeId;
    }

    public void setId(Long id) {
        this.employeeId = id;
    }

    public String getName() {
        return employeeName;
    }

    public void setName(String name) {
        this.employeeName = name;
    }

    public Set<EmployeeSkill> getSkills() {
        return capabilitySet;
    }

    public void setSkills(Set<EmployeeSkill> skills) {
        this.capabilitySet = skills;
    }

    public Set<DayOfWeek> getDaysAvailable() {
        return availabilityDays;
    }

    public void setDaysAvailable(Set<DayOfWeek> daysAvailable) {
        this.availabilityDays = daysAvailable;
    }
}

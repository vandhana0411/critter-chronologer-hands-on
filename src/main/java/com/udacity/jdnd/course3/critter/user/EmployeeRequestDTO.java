package com.udacity.jdnd.course3.critter.user;

import com.udacity.jdnd.course3.critter.entity.EmployeeSkill;

import java.time.LocalDate;
import java.util.Set;

public class EmployeeRequestDTO {

    private Set<EmployeeSkill> requiredSkills;
    private LocalDate serviceDate;

    public Set<EmployeeSkill> getSkills() {
        return requiredSkills;
    }

    public void setSkills(Set<EmployeeSkill> skills) {
        this.requiredSkills = skills;
    }

    public LocalDate getDate() {
        return serviceDate;
    }

    public void setDate(LocalDate date) {
        this.serviceDate = date;
    }
}

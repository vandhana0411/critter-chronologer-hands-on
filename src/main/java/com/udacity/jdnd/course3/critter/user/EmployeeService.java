package com.udacity.jdnd.course3.critter.user;

import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.EmployeeSkill;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee save(Employee employee) {
        return repository.save(employee);
    }

    public Employee find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));
    }

    public void updateAvailability(Long employeeId, Set<DayOfWeek> days) {
        Employee employee = find(employeeId);
        employee.setDaysAvailable(days);
        repository.save(employee);
    }

    public List<Employee> findAvailableEmployees(
            Set<EmployeeSkill> skills,
            DayOfWeek day) {

        return repository.findAll()
                .stream()
                .filter(e -> e.getDaysAvailable() != null && e.getDaysAvailable().contains(day))
                .filter(e -> e.getSkills() != null && e.getSkills().containsAll(skills))
                .collect(Collectors.toList());
    }
}

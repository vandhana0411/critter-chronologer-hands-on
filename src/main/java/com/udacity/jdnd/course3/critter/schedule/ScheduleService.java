package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.entity.Schedule;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import com.udacity.jdnd.course3.critter.repository.ScheduleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepo;
    private final EmployeeRepository employeeRepo;
    private final PetRepository petRepo;

    public ScheduleService(
            ScheduleRepository scheduleRepo,
            EmployeeRepository employeeRepo,
            PetRepository petRepo) {
        this.scheduleRepo = scheduleRepo;
        this.employeeRepo = employeeRepo;
        this.petRepo = petRepo;
    }

    public ScheduleDTO createSchedule(ScheduleDTO input) {
        Schedule schedule = new Schedule();
        schedule.setDate(input.getDate());
        schedule.setActivities(input.getActivities());

        schedule.setEmployees(employeeRepo.findAllById(input.getEmployeeIds()));
        schedule.setPets(petRepo.findAllById(input.getPetIds()));

        Schedule saved = scheduleRepo.save(schedule);
        return mapSchedule(saved);
    }

    public List<ScheduleDTO> getAllSchedules() {
        return scheduleRepo.findAll()
                .stream()
                .map(this::mapSchedule)
                .collect(Collectors.toList());
    }

    public List<ScheduleDTO> getScheduleForEmployee(Long employeeId) {
        return scheduleRepo.findByEmployees_Id(employeeId)
                .stream()
                .map(this::mapSchedule)
                .collect(Collectors.toList());
    }

    public List<ScheduleDTO> getScheduleForPet(Long petId) {
        return scheduleRepo.findByPets_Id(petId)
                .stream()
                .map(this::mapSchedule)
                .collect(Collectors.toList());
    }

    public List<ScheduleDTO> getScheduleForCustomer(Long customerId) {
        return scheduleRepo.findByPets_Owner_Id(customerId)
                .stream()
                .map(this::mapSchedule)
                .collect(Collectors.toList());
    }

    // ===== PRIVATE MAPPER =====
    private ScheduleDTO mapSchedule(Schedule schedule) {
        ScheduleDTO dto = new ScheduleDTO();
        dto.setId(schedule.getId());
        dto.setDate(schedule.getDate());
        dto.setActivities(schedule.getActivities());

        dto.setEmployeeIds(
                schedule.getEmployees()
                        .stream()
                        .map(Employee::getId)
                        .collect(Collectors.toList())
        );

        dto.setPetIds(
                schedule.getPets()
                        .stream()
                        .map(Pet::getId)
                        .collect(Collectors.toList())
        );

        return dto;
    }
}

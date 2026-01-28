package com.udacity.jdnd.course3.critter.schedule;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    private final ScheduleService service;

    public ScheduleController(ScheduleService service) {
        this.service = service;
    }

    @PostMapping
    public ScheduleDTO createSchedule(@RequestBody ScheduleDTO dto) {
        return service.createSchedule(dto);
    }

    @GetMapping
    public List<ScheduleDTO> getAllSchedules() {
        return service.getAllSchedules();
    }

    // 🔴 REQUIRED BY TEST
    @GetMapping("/employee/{employeeId}")
    public List<ScheduleDTO> getScheduleForEmployee(@PathVariable Long employeeId) {
        return service.getScheduleForEmployee(employeeId);
    }

    // 🔴 REQUIRED BY TEST
    @GetMapping("/pet/{petId}")
    public List<ScheduleDTO> getScheduleForPet(@PathVariable Long petId) {
        return service.getScheduleForPet(petId);
    }

    @GetMapping("/customer/{customerId}")
    public List<ScheduleDTO> getScheduleForCustomer(@PathVariable Long customerId) {
        return service.getScheduleForCustomer(customerId);
    }
}

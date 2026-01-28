package com.udacity.jdnd.course3.critter.user;

import com.udacity.jdnd.course3.critter.entity.*;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/user")
public class UserController {

    private final CustomerRepository customerRepository;
    private final EmployeeRepository employeeRepository;
    private final PetRepository petRepository;

    public UserController(CustomerRepository customerRepository,
                          EmployeeRepository employeeRepository,
                          PetRepository petRepository) {
        this.customerRepository = customerRepository;
        this.employeeRepository = employeeRepository;
        this.petRepository = petRepository;
    }

    // ================= CUSTOMER =================

    @PostMapping("/customer")
    public CustomerDTO saveCustomer(@RequestBody CustomerDTO dto) {
        Customer customer = new Customer();
        customer.setName(dto.getName());
        customer.setPhoneNumber(dto.getPhoneNumber());
        customer.setNotes(dto.getNotes());
        return toCustomerDTO(customerRepository.save(customer));
    }

    // 🔴 REQUIRED BY TEST
    @GetMapping("/customer")
    public List<CustomerDTO> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(this::toCustomerDTO)
                .collect(Collectors.toList());
    }

    // 🔴 REQUIRED BY TEST
    @GetMapping("/owner/pet/{petId}")
    public CustomerDTO getOwnerByPet(@PathVariable Long petId) {
        Pet pet = petRepository.findById(petId).orElseThrow();
        return toCustomerDTO(pet.getOwner());
    }

    // ================= EMPLOYEE =================

    @PostMapping("/employee")
    public EmployeeDTO saveEmployee(@RequestBody EmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setSkills(dto.getSkills());
        employee.setDaysAvailable(dto.getDaysAvailable());
        return toEmployeeDTO(employeeRepository.save(employee));
    }

    // 🔴 REQUIRED BY TEST
    @GetMapping("/employee/{employeeId}")
    public EmployeeDTO getEmployee(@PathVariable Long employeeId) {
        return toEmployeeDTO(employeeRepository.findById(employeeId).orElseThrow());
    }

    // 🔴 REQUIRED BY TEST (SIGNATURE MUST MATCH EXACTLY)
    @PutMapping("/employee/{employeeId}")
    public void setAvailability(@RequestBody Set<DayOfWeek> days,
                                @PathVariable Long employeeId) {
        Employee emp = employeeRepository.findById(employeeId).orElseThrow();
        emp.setDaysAvailable(days);
        employeeRepository.save(emp);
    }

    // 🔴 REQUIRED BY TEST
    @PostMapping("/employee/availability")
    public List<EmployeeDTO> findEmployeesForService(@RequestBody EmployeeRequestDTO req) {
        DayOfWeek day = req.getDate().getDayOfWeek();
        Set<EmployeeSkill> skills = req.getSkills();

        return employeeRepository.findAll()
                .stream()
                .filter(e -> e.getDaysAvailable() != null && e.getDaysAvailable().contains(day))
                .filter(e -> e.getSkills() != null && e.getSkills().containsAll(skills))
                .map(this::toEmployeeDTO)
                .collect(Collectors.toList());
    }

    // ================= HELPERS =================

    private CustomerDTO toCustomerDTO(Customer customer) {
        CustomerDTO dto = new CustomerDTO();
        dto.setId(customer.getId());
        dto.setName(customer.getName());
        dto.setPhoneNumber(customer.getPhoneNumber());
        dto.setNotes(customer.getNotes());

        List<Long> petIds = petRepository.findByOwnerId(customer.getId())
                .stream()
                .map(Pet::getId)
                .collect(Collectors.toList());

        dto.setPetIds(petIds);
        return dto;
    }

    private EmployeeDTO toEmployeeDTO(Employee employee) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setSkills(employee.getSkills());
        dto.setDaysAvailable(employee.getDaysAvailable());
        return dto;
    }
}

package com.udacity.jdnd.course3.critter.repository;

import com.udacity.jdnd.course3.critter.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    // Employee schedules
    List<Schedule> findByEmployees_Id(Long employeeId);

    // Pet schedules
    List<Schedule> findByPets_Id(Long petId);

    // Customer schedules (via pet owner)
    List<Schedule> findByPets_Owner_Id(Long ownerId);
}

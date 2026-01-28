package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.entity.PetType;

import java.time.LocalDate;

public class PetDTO {

    private Long petId;
    private String petName;
    private PetType petType;
    private Long ownerReference;
    private LocalDate dob;
    private String description;

    public Long getId() {
        return petId;
    }

    public void setId(Long id) {
        this.petId = id;
    }

    public PetType getType() {
        return petType;
    }

    public void setType(PetType type) {
        this.petType = type;
    }

    public String getName() {
        return petName;
    }

    public void setName(String name) {
        this.petName = name;
    }

    public Long getOwnerId() {
        return ownerReference;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerReference = ownerId;
    }

    public LocalDate getBirthDate() {
        return dob;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.dob = birthDate;
    }

    public String getNotes() {
        return description;
    }

    public void setNotes(String notes) {
        this.description = notes;
    }
}

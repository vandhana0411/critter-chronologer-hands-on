package com.udacity.jdnd.course3.critter.user;

import java.util.List;

public class CustomerDTO {

    private long customerId;
    private String fullName;
    private String contactNumber;
    private String remarks;
    private List<Long> ownedPets;

    public long getId() {
        return customerId;
    }

    public void setId(long id) {
        this.customerId = id;
    }

    public String getName() {
        return fullName;
    }

    public void setName(String name) {
        this.fullName = name;
    }

    public String getPhoneNumber() {
        return contactNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.contactNumber = phoneNumber;
    }

    public String getNotes() {
        return remarks;
    }

    public void setNotes(String notes) {
        this.remarks = notes;
    }

    public List<Long> getPetIds() {
        return ownedPets;
    }

    public void setPetIds(List<Long> petIds) {
        this.ownedPets = petIds;
    }
}

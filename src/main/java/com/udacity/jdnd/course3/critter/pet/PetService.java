package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {

    private final PetRepository repository;

    public PetService(PetRepository repository) {
        this.repository = repository;
    }

    public Pet storePet(Pet pet) {
        return repository.save(pet);
    }

    public Pet fetchPet(Long petId) {
        return repository.findById(petId)
                .orElseThrow(() -> new IllegalArgumentException("Pet not found"));
    }

    public List<Pet> fetchPetsByOwner(Long ownerId) {
        return repository.findByOwnerId(ownerId);
    }
}

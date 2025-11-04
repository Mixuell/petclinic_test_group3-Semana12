package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.SpecialtyDTO;
import com.tecsup.petclinic.exceptions.SpecialtyNotFoundException;

import java.util.List;

public interface SpecialtyService {

    /**
     * Create a new specialty
     */
    SpecialtyDTO create(SpecialtyDTO specialtyDTO);

    /**
     * Update an existing specialty
     */
    SpecialtyDTO update(SpecialtyDTO specialtyDTO);

    /**
     * Delete a specialty by ID
     */
    void delete(Integer id) throws SpecialtyNotFoundException;

    /**
     * Find specialty by ID
     */
    SpecialtyDTO findById(Integer id) throws SpecialtyNotFoundException;

    /**
     * Find specialties by name
     */
    List<SpecialtyDTO> findByName(String name);

    /**
     * Find all specialties
     */
    List<SpecialtyDTO> findAll();
}

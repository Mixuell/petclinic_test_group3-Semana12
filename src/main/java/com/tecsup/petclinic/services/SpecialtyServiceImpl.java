package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.SpecialtyDTO;
import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.exceptions.SpecialtyNotFoundException;
import com.tecsup.petclinic.mappers.SpecialtyMapper;
import com.tecsup.petclinic.repositories.SpecialtyRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class SpecialtyServiceImpl implements SpecialtyService {

    private SpecialtyRepository specialtyRepository;
    private SpecialtyMapper specialtyMapper;

    public SpecialtyServiceImpl(SpecialtyRepository specialtyRepository, SpecialtyMapper specialtyMapper) {
        this.specialtyRepository = specialtyRepository;
        this.specialtyMapper = specialtyMapper;
    }

    /**
     * Create a new specialty
     */
    @Override
    public SpecialtyDTO create(SpecialtyDTO specialtyDTO) {
        Specialty newSpecialty = specialtyRepository.save(specialtyMapper.mapToEntity(specialtyDTO));
        return specialtyMapper.mapToDto(newSpecialty);
    }

    /**
     * Update an existing specialty
     */
    @Override
    public SpecialtyDTO update(SpecialtyDTO specialtyDTO) {
        Specialty updatedSpecialty = specialtyRepository.save(specialtyMapper.mapToEntity(specialtyDTO));
        return specialtyMapper.mapToDto(updatedSpecialty);
    }

    /**
     * Delete a specialty by ID
     */
    @Override
    public void delete(Integer id) throws SpecialtyNotFoundException {
        SpecialtyDTO specialty = findById(id);
        specialtyRepository.delete(this.specialtyMapper.mapToEntity(specialty));
    }

    /**
     * Find specialty by ID
     */
    @Override
    public SpecialtyDTO findById(Integer id) throws SpecialtyNotFoundException {
        Optional<Specialty> specialty = specialtyRepository.findById(id);

        if (!specialty.isPresent())
            throw new SpecialtyNotFoundException("Specialty not found...!");

        return this.specialtyMapper.mapToDto(specialty.get());
    }

    /**
     * Find specialties by name
     */
    @Override
    public List<SpecialtyDTO> findByName(String name) {
        List<Specialty> specialties = specialtyRepository.findByName(name);

        specialties.forEach(specialty -> log.info("" + specialty));

        return specialties
                .stream()
                .map(this.specialtyMapper::mapToDto)
                .collect(Collectors.toList());
    }

    /**
     * Find all specialties
     */
    @Override
    public List<SpecialtyDTO> findAll() {
        return specialtyRepository.findAll()
                .stream()
                .map(this.specialtyMapper::mapToDto)
                .collect(Collectors.toList());
    }
}

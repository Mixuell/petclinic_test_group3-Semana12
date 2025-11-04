package com.tecsup.petclinic.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;
import java.util.Optional;

import com.tecsup.petclinic.dtos.SpecialtyDTO;
import com.tecsup.petclinic.mappers.SpecialtyMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.exceptions.SpecialtyNotFoundException;
import com.tecsup.petclinic.repositories.SpecialtyRepository;
import com.tecsup.petclinic.util.TObjectCreator;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@Slf4j
@SpringBootTest
public class SpecialtyServiceMockitoTest {

    @Autowired
    private SpecialtyService specialtyService;

    @Autowired
    private SpecialtyMapper specialtyMapper;

    @MockitoBean
    private SpecialtyRepository repository;

    @BeforeEach
    void setUp() {
    }

    /**
     * Test find specialty by ID
     */
    @Test
    public void testFindSpecialtyById() {

        Specialty specialtyExpected = new Specialty(1, "radiology");

        Mockito.when(this.repository.findById(1))
                .thenReturn(Optional.of(specialtyExpected));

        SpecialtyDTO specialty = null;

        try {
            specialty = this.specialtyService.findById(1);
        } catch (SpecialtyNotFoundException e) {
            fail(e.getMessage());
        }

        log.info("" + specialtyExpected);
        log.info("" + specialty);
        assertEquals(specialtyExpected.getName(), specialty.getName());
    }

    /**
     * Test find specialty by name
     */
    @Test
    public void testFindSpecialtyByName() {

        String FIND_NAME = "surgery";

        List<Specialty> specialtiesExpected = List.of(
                new Specialty(2, "surgery")
        );

        Mockito.when(this.repository.findByName(FIND_NAME))
                .thenReturn(specialtiesExpected);

        List<SpecialtyDTO> specialties = this.specialtyService.findByName(FIND_NAME);

        assertEquals(specialtiesExpected.size(), specialties.size());
    }

    /**
     * Test create specialty
     */
    @Test
    public void testCreateSpecialty() {

        Specialty newSpecialty = new Specialty(0, "cardiology");
        Specialty newSpecialtyCreated = new Specialty(100, "cardiology");

        SpecialtyDTO newSpecialtyDTO = this.specialtyMapper.mapToDto(newSpecialty);
        SpecialtyDTO hopeSpecialtyDTOCreated = this.specialtyMapper.mapToDto(newSpecialtyCreated);

        Mockito.when(this.repository.save(newSpecialty))
                .thenReturn(newSpecialtyCreated);

        SpecialtyDTO newSpecialtyDTOCreated = this.specialtyService.create(newSpecialtyDTO);

        log.info("Specialty created: {}", newSpecialtyDTOCreated);

        assertNotNull(newSpecialtyDTOCreated.getId());
        assertEquals(hopeSpecialtyDTOCreated.getName(), newSpecialtyDTOCreated.getName());
    }

    /**
     * Test update specialty
     */
    @Test
    public void testUpdateSpecialty() {

        String UP_SPECIALTY_NAME = "dermatology advanced";

        Specialty newSpecialty = new Specialty(0, "dermatology");
        Specialty newSpecialtyCreate = new Specialty(400, "dermatology");

        SpecialtyDTO newSpecialtyDTO = specialtyMapper.mapToDto(newSpecialty);

        // ------------ Create ---------------

        Mockito.when(this.repository.save(newSpecialty))
                .thenReturn(newSpecialtyCreate);

        SpecialtyDTO newSpecialtyDTOCreate = this.specialtyService.create(newSpecialtyDTO);
        log.info("{}", newSpecialtyDTOCreate);

        // ------------ Update ---------------

        // Prepare data for update
        newSpecialtyDTOCreate.setName(UP_SPECIALTY_NAME);

        SpecialtyDTO newSpecialtyDTOUpdate = newSpecialtyDTOCreate;
        Specialty newSpecialtyUpdate = this.specialtyMapper.mapToEntity(newSpecialtyDTOUpdate);

        // Mock save for update
        Mockito.when(this.repository.save(newSpecialtyUpdate))
                .thenReturn(newSpecialtyUpdate);

        // Execute update
        SpecialtyDTO specialtyDTOUpdate = this.specialtyService.update(newSpecialtyDTOCreate);
        log.info("{}", specialtyDTOUpdate);

        //            EXPECTED              ACTUAL
        assertEquals(UP_SPECIALTY_NAME, specialtyDTOUpdate.getName());
    }

    /**
     * Test delete specialty
     */
    @Test
    public void testDeleteSpecialty() {

        Specialty newSpecialty = new Specialty(0, "neurology");
        Specialty newSpecialtyCreate = new Specialty(200, "neurology");

        SpecialtyDTO newSpecialtyDTO = this.specialtyMapper.mapToDto(newSpecialty);

        // ------------ Create ---------------

        Mockito.when(this.repository.save(newSpecialty))
                .thenReturn(newSpecialtyCreate);

        SpecialtyDTO specialtyDTOCreate = this.specialtyService.create(newSpecialtyDTO);
        log.info("{}", specialtyDTOCreate);

        // ------------ Delete ---------------

        Mockito.doNothing().when(this.repository).delete(newSpecialtyCreate);
        Mockito.when(this.repository.findById(newSpecialtyCreate.getId()))
                .thenReturn(Optional.of(newSpecialtyCreate));

        try {
            this.specialtyService.delete(specialtyDTOCreate.getId());
        } catch (SpecialtyNotFoundException e) {
            fail(e.getMessage());
        }

        // ------------ Validate ---------------

        Mockito.when(this.repository.findById(newSpecialtyCreate.getId()))
                .thenReturn(Optional.ofNullable(null));

        try {
            this.specialtyService.findById(specialtyDTOCreate.getId());
            assertTrue(false);
        } catch (SpecialtyNotFoundException e) {
            assertTrue(true);
        }
    }
}

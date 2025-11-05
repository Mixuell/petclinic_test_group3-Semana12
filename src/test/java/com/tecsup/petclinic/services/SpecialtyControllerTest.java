package com.tecsup.petclinic.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tecsup.petclinic.dtos.SpecialtyDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class SpecialtyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    // Método para crear y obtener ID
    private Integer createSpecialty(String name) throws Exception {
        SpecialtyDTO specialty = new SpecialtyDTO(null, name);

        MvcResult result = mockMvc.perform(post("/specialties")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(specialty)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andReturn();

        return objectMapper.readTree(result.getResponse().getContentAsString()).get("id").asInt();
    }

    @Test
    public void testCreateSpecialty() throws Exception {
        createSpecialty("cardiology");
    }

    @Test
    public void testGetAllSpecialties() throws Exception {
        mockMvc.perform(get("/specialties"))
                .andExpect(status().isOk());
    }

    @Test
    public void testFindSpecialtyById() throws Exception {
        Integer id = createSpecialty("dermatology");

        mockMvc.perform(get("/specialties/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id));
    }

    @Test
    public void testUpdateSpecialty() throws Exception {
        Integer id = createSpecialty("oldName");

        SpecialtyDTO updated = new SpecialtyDTO(null, "newName");

        mockMvc.perform(put("/specialties/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("newName"));
    }

    @Test
    public void testDeleteSpecialty() throws Exception {
        Integer id = createSpecialty("toDelete");

        mockMvc.perform(delete("/specialties/" + id))
                .andExpect(status().isOk());
    }
}

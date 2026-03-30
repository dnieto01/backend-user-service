package com.ditech.backenduserservice.controller;

import com.ditech.backenduserservice.model.User;
import com.ditech.backenduserservice.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Test del controlador UserController usando MockMvc.
 * Se mockea el servicio para no depender de lógica real ni base de datos.
 */
@WebMvcTest(UserController.class)
public class UserControllerTest {

    /**
     * Permite simular peticiones HTTP al controlador.
     */
    @Autowired
    private MockMvc mockMvc;

    /**
     * Mock del servicio, inyectado en el controlador.
     */
    @MockBean
    private UserService userService;

    /**
     * Para convertir objetos a JSON.
     */
    @Autowired
    private ObjectMapper objectMapper;

    /**
     * Test: GET /users
     * Verifica que retorna HTTP 200 y una lista de usuarios en JSON.
     */
    @Test
    void getAllUsers_shouldReturnList() throws Exception {
        // Arrange
        User user = new User();
        user.setId(1L);
        user.setUsername("juan");
        user.setEmail("juan@email.com");

        when(userService.getAllUsers()).thenReturn(List.of(user));

        // Act & Assert
        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].username").value("juan"))
                .andExpect(jsonPath("$[0].email").value("juan@email.com"));
    }

    /**
     * Test: POST /users
     * Verifica que crea un usuario y retorna HTTP 201 con el JSON.
     */
    @Test
    void createUser_shouldReturnCreatedUser() throws Exception {
        // Arrange
        User inputUser = new User();
        inputUser.setUsername("juan");
        inputUser.setEmail("juan@email.com");

        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setUsername("juan");
        savedUser.setEmail("juan@email.com");

        when(userService.saveUser(inputUser)).thenReturn(savedUser);

        // Act & Assert
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inputUser)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.username").value("juan"))
                .andExpect(jsonPath("$.email").value("juan@email.com"));
    }
}
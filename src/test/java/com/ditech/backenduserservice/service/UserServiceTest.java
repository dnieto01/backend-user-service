package com.ditech.backenduserservice.service;

import com.ditech.backenduserservice.model.User;
import com.ditech.backenduserservice.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.persistence.EntityNotFoundException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para la clase UserService usando Mockito.
 */
@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository repository;

    @InjectMocks
    private UserService userService;

    // ------------------- SAVE USER -------------------
    @Test
    void saveUser_shouldSaveAndReturnUserWithId() {
        // Arrange
        User inputUser = new User();
        inputUser.setUsername("juan");
        inputUser.setEmail("juan@email.com");

        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setUsername("juan");
        savedUser.setEmail("juan@email.com");

        when(repository.save(inputUser)).thenReturn(savedUser);

        // Act
        User result = userService.saveUser(inputUser);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("juan", result.getUsername());
        assertEquals("juan@email.com", result.getEmail());

        verify(repository, times(1)).save(inputUser);
    }

    @Test
    void saveUser_shouldThrowException_whenUsernameMissing() {
        // Arrange
        User inputUser = new User();
        inputUser.setEmail("test@email.com");

        // Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> userService.saveUser(inputUser));
        assertEquals("Username is required", ex.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void saveUser_shouldThrowException_whenEmailMissing() {
        // Arrange
        User inputUser = new User();
        inputUser.setUsername("test");

        // Act & Assert
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> userService.saveUser(inputUser));
        assertEquals("Email is required", ex.getMessage());
        verify(repository, never()).save(any());
    }

    // ------------------- GET USER BY ID -------------------
    @Test
    void getUserById_shouldReturnUser_whenExists() {
        // Arrange
        User user = new User();
        user.setId(1L);
        user.setUsername("juan");
        user.setEmail("juan@email.com");

        when(repository.findById(1L)).thenReturn(Optional.of(user));

        // Act
        User result = userService.getUserById(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("juan", result.getUsername());

        verify(repository, times(1)).findById(1L);
    }

    @Test
    void getUserById_shouldThrowException_whenUserNotFound() {
        // Arrange
        when(repository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFoundException ex = assertThrows(EntityNotFoundException.class,
                () -> userService.getUserById(1L));
        assertEquals("User not found with id: 1", ex.getMessage());

        verify(repository, times(1)).findById(1L);
    }

    // ------------------- DELETE USER -------------------
    @Test
    void deleteUser_shouldDelete_whenUserExists() {
        // Arrange
        when(repository.existsById(1L)).thenReturn(true);
        doNothing().when(repository).deleteById(1L);

        // Act
        userService.deleteUser(1L);

        // Assert
        verify(repository, times(1)).existsById(1L);
        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void deleteUser_shouldThrowException_whenUserNotFound() {
        // Arrange
        when(repository.existsById(1L)).thenReturn(false);

        // Act & Assert
        EntityNotFoundException ex = assertThrows(EntityNotFoundException.class,
                () -> userService.deleteUser(1L));
        assertEquals("Cannot delete. User not found with id: 1", ex.getMessage());

        verify(repository, times(1)).existsById(1L);
        verify(repository, never()).deleteById(anyLong());
    }
}
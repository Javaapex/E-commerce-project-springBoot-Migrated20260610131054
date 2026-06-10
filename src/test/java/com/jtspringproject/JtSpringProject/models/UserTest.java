package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import com.jtspringproject.JtSpringProject.services.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private User user;

    @BeforeEach
    public void setup() {
        user = new User();
    }

    @Test
    public void testGetId() {
        // Test happy path
        user.setId(1);
        assertThat(user.getId()).isEqualTo(1);

        // Test null input
        assertThrows(NullPointerException.class, () -> user.getId());
    }

    @Test
    public void testSetId() {
        // Test happy path
        user.setId(1);
        assertThat(user.getId()).isEqualTo(1);

        // Test null input
        assertThrows(NullPointerException.class, () -> user.setId(null));
    }

    @Test
    public void testGetUsername() {
        // Test happy path
        user.setUsername("username");
        assertThat(user.getUsername()).isEqualTo("username");

        // Test null input
        assertThrows(NullPointerException.class, () -> user.getUsername());
    }

    @Test
    public void testSetUsername() {
        // Test happy path
        user.setUsername("username");
        assertThat(user.getUsername()).isEqualTo("username");

        // Test null input
        assertThrows(NullPointerException.class, () -> user.setUsername(null));
    }

    @Test
    public void testGetEmail() {
        // Test happy path
        user.setEmail("email");
        assertThat(user.getEmail()).isEqualTo("email");

        // Test null input
        assertThrows(NullPointerException.class, () -> user.getEmail());
    }

    @Test
    public void testSetEmail() {
        // Test happy path
        user.setEmail("email");
        assertThat(user.getEmail()).isEqualTo("email");

        // Test null input
        assertThrows(NullPointerException.class, () -> user.setEmail(null));
    }

    @Test
    public void testGetPassword() {
        // Test happy path
        user.setPassword("password");
        assertThat(user.getPassword()).isEqualTo("password");

        // Test null input
        assertThrows(NullPointerException.class, () -> user.getPassword());
    }

    @Test
    public void testSetPassword() {
        // Test happy path
        user.setPassword("password");
        assertThat(user.getPassword()).isEqualTo("password");

        // Test null input
        assertThrows(NullPointerException.class, () -> user.setPassword(null));
    }

    @Test
    public void testGetRole() {
        // Test happy path
        user.setRole("role");
        assertThat(user.getRole()).isEqualTo("role");

        // Test null input
        assertThrows(NullPointerException.class, () -> user.getRole());
    }

    @Test
    public void testSetRole() {
        // Test happy path
        user.setRole("role");
        assertThat(user.getRole()).isEqualTo("role");

        // Test null input
        assertThrows(NullPointerException.class, () -> user.setRole(null));
    }

    @Test
    public void testGetAddress() {
        // Test happy path
        user.setAddress("address");
        assertThat(user.getAddress()).isEqualTo("address");

        // Test null input
        assertThrows(NullPointerException.class, () -> user.getAddress());
    }

    @Test
    public void testSetAddress() {
        // Test happy path
        user.setAddress("address");
        assertThat(user.getAddress()).isEqualTo("address");

        // Test null input
        assertThrows(NullPointerException.class, () -> user.setAddress(null));
    }
}
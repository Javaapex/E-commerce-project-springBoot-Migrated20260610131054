package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class CategoryTest {

    @Mock
    private Category category;

    @InjectMocks
    private Category categoryInstance;

    @BeforeEach
    void setup() {
        categoryInstance = new Category();
    }

    @Test
    void testGetId() {
        categoryInstance.setId(1);
        int id = categoryInstance.getId();
        assertThat(id).isEqualTo(1);
    }

    @Test
    void testSetId() {
        categoryInstance.setId(1);
        int id = categoryInstance.getId();
        assertThat(id).isEqualTo(1);
    }

    @Test
    void testGetName() {
        categoryInstance.setName("Test Category");
        String name = categoryInstance.getName();
        assertThat(name).isEqualTo("Test Category");
    }

    @Test
    void testSetName() {
        categoryInstance.setName("Test Category");
        String name = categoryInstance.getName();
        assertThat(name).isEqualTo("Test Category");
    }

    @Test
    void testGetIdNull() {
        assertThrows(NullPointerException.class, () -> categoryInstance.getId());
    }

    @Test
    void testSetIdNull() {
        assertThrows(NullPointerException.class, () -> categoryInstance.setId(null));
    }

    @Test
    void testGetNameNull() {
        categoryInstance.setName(null);
        String name = categoryInstance.getName();
        assertThat(name).isNull();
    }

    @Test
    void testSetNameNull() {
        categoryInstance.setName(null);
        String name = categoryInstance.getName();
        assertThat(name).isNull();
    }
}
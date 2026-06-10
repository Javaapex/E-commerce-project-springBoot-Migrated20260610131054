package com.jtspringproject.JtSpringProject.controller;

.jtspringproject.JtSpringProject.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@ExtendWith(MockitoExtension.class)
public class ErrorControllerTest {

    @Mock
    private MockMvc mockMvc;

    @InjectMocks
    private ErrorController errorController;

    private MockMvc mvc;

    @BeforeEach
    public void setup() {
        mvc = MockMvcBuilders.standaloneSetup(errorController).build();
    }

    @Test
    public void testAccessDenied() throws Exception {
        // Test happy path
        when(mockMvc.perform(get("/403"))).thenReturn(mvc);
        mvc.perform(get("/403")).andExpect(status().isOk()).andExpect(view().name("403"));
    }

    @Test
    public void testAccessDeniedWithNullRequest() {
        // Test null request
        assertThrows(NullPointerException.class, () -> errorController.accessDenied());
    }

    @Test
    public void testAccessDeniedWithEmptyRequest() {
        // Test empty request
        assertEquals("403", errorController.accessDenied());
    }
}
package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import com.jtspringproject.JtSpringProject.models.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CartTest {

    @Mock
    private User customer;

    @InjectMocks
    private Cart cart;

    @BeforeEach
    void setup() {
        cart = new Cart();
    }

    @Test
    void testGetId() {
        cart.setId(1);
        assertThat(cart.getId()).isEqualTo(1);
    }

    @Test
    void testSetId() {
        cart.setId(1);
        assertThat(cart.getId()).isEqualTo(1);
    }

    @Test
    void testGetCustomer() {
        cart.setCustomer(customer);
        assertThat(cart.getCustomer()).isSameAs(customer);
    }

    @Test
    void testSetCustomer() {
        cart.setCustomer(customer);
        assertThat(cart.getCustomer()).isSameAs(customer);
    }

    @Test
    void testGetCustomerNull() {
        assertThatThrownBy(() -> cart.getCustomer()).isInstanceOf(NullPointerException.class);
    }

    @Test
    void testSetCustomerNull() {
        assertDoesNotThrow(() -> cart.setCustomer(null));
        assertThat(cart.getCustomer()).isNull();
    }
}
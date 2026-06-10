package com.jtspringproject.JtSpringProject.controller;

.jtspringproject.JtSpringProject.controller;

import com.jtspringproject.JtSpringProject.models.Product;
import com.jtspringproject.JtSpringProject.models.User;
import com.jtspringproject.JtSpringProject.services.userService;
import com.jtspringproject.JtSpringProject.services.productService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;
import org.springframework.web.servlet.ModelAndView;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserControllerTest {

    @Mock
    private userService userService;

    @Mock
    private productService productService;

    @InjectMocks
    private UserController userController;

    @BeforeEach
    void setup() {
        SecurityContextHolder.getContext().setAuthentication(null);
    }

    @Test
    void testRegisterUser() {
        ModelAndView modelAndView = userController.registerUser();
        assertEquals("register", modelAndView.getViewName());
    }

    @Test
    void testBuy() {
        ModelAndView modelAndView = userController.buy();
        assertEquals("buy", modelAndView.getViewName());
    }

    @Test
    void testUserLogin() {
        ModelAndView modelAndView = userController.userLogin("true");
        assertEquals("userLogin", modelAndView.getViewName());
        assertEquals("Please enter correct email and password", modelAndView.getModel().get("msg"));
    }

    @Test
    void testIndexPage() {
        when(productService.getProducts()).thenReturn(List.of(new Product()));
        ModelAndView modelAndView = userController.indexPage();
        assertEquals("index", modelAndView.getViewName());
        assertEquals("username", modelAndView.getModel().get("username"));
        assertEquals(List.of(new Product()), modelAndView.getModel().get("products"));
    }

    @Test
    void testGetProducts() {
        when(productService.getProducts()).thenReturn(List.of(new Product()));
        ModelAndView modelAndView = userController.getProducts();
        assertEquals("uproduct", modelAndView.getViewName());
        assertEquals(List.of(new Product()), modelAndView.getModel().get("products"));
    }

    @Test
    void testRegisterNewUser() {
        User user = new User();
        user.setUsername("testUser");
        when(userService.checkUserExists(any())).thenReturn(false);
        ModelAndView modelAndView = userController.registerNewUser(user);
        assertEquals("userLogin", modelAndView.getViewName());
    }

    @Test
    void testRegisterNewUserExistingUser() {
        User user = new User();
        user.setUsername("testUser");
        when(userService.checkUserExists(any())).thenReturn(true);
        ModelAndView modelAndView = userController.registerNewUser(user);
        assertEquals("register", modelAndView.getViewName());
        assertEquals("testUser is taken. Please choose a different username.", modelAndView.getModel().get("msg"));
    }

    @Test
    void testProfileDisplay() {
        String username = "testUser";
        User user = new User();
        user.setUsername(username);
        when(userService.getUserByUsername(any())).thenReturn(user);
        String viewName = userController.profileDisplay(new Model<>());
        assertEquals("updateProfile", viewName);
        assertEquals(user.getId(), ((Model) userController.profileDisplay(new Model<>())).getAttribute("userid"));
        assertEquals(user.getUsername(), ((Model) userController.profileDisplay(new Model<>())).getAttribute("username"));
        assertEquals(user.getEmail(), ((Model) userController.profileDisplay(new Model<>())).getAttribute("email"));
        assertEquals("", ((Model) userController.profileDisplay(new Model<>())).getAttribute("password"));
        assertEquals(user.getAddress(), ((Model) userController.profileDisplay(new Model<>())).getAttribute("address"));
    }

    @Test
    void testUpdateUserProfile() {
        User user = new User();
        user.setId(1);
        user.setUsername("testUser");
        user.setEmail("testEmail");
        user.setPassword("testPassword");
        user.setAddress("testAddress");
        when(userService.updateUserProfile(anyInt(), any(), any(), any(), any())).thenReturn(user);
        String viewName = userController.updateUserProfile(1, "testUser", "testEmail", "testPassword", "testAddress");
        assertEquals("redirect:/", viewName);
    }

    @Test
    void testUpdateUserProfileNullUser() {
        when(userService.updateUserProfile(anyInt(), any(), any(), any(), any())).thenReturn(null);
        assertThrows(NullPointerException.class, () -> userController.updateUserProfile(1, "testUser", "testEmail", "testPassword", "testAddress"));
    }
}
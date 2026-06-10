package com.jtspringproject.JtSpringProject.dao;

.jtspringproject.JtSpringProject.dao;

import com.jtspringproject.JtSpringProject.models.User;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class userDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @InjectMocks
    private userDao userDao;

    @BeforeEach
    public void setup() {
        userDao = new userDao(sessionFactory);
    }

    @Test
    public void testGetAllUser() {
        // Arrange
        User user1 = new User();
        User user2 = new User();
        when(sessionFactory.getCurrentSession()).thenReturn(new Session());
        when(sessionFactory.getCurrentSession().createQuery(any(String.class), any(Class.class))).thenReturn(new Query<>());
        when(sessionFactory.getCurrentSession().createQuery("from CUSTOMER", User.class).list()).thenReturn(List.of(user1, user2));

        // Act
        List<User> users = userDao.getAllUser();

        // Assert
        assertThat(users).isNotNull();
        assertThat(users).hasSize(2);
        assertThat(users).contains(user1, user2);
    }

    @Test
    public void testGetAllUser_EmptyList() {
        // Arrange
        when(sessionFactory.getCurrentSession()).thenReturn(new Session());
        when(sessionFactory.getCurrentSession().createQuery(any(String.class), any(Class.class))).thenReturn(new Query<>());
        when(sessionFactory.getCurrentSession().createQuery("from CUSTOMER", User.class).list()).thenReturn(List.of());

        // Act
        List<User> users = userDao.getAllUser();

        // Assert
        assertThat(users).isNotNull();
        assertThat(users).isEmpty();
    }

    @Test
    public void testSaveUser() {
        // Arrange
        User user = new User();
        when(sessionFactory.getCurrentSession()).thenReturn(new Session());
        when(sessionFactory.getCurrentSession().saveOrUpdate(any(User.class))).thenReturn(user);

        // Act
        User savedUser = userDao.saveUser(user);

        // Assert
        assertThat(savedUser).isNotNull();
        assertThat(savedUser).isEqualTo(user);
    }

    @Test
    public void testSaveUser_NullUser() {
        // Arrange
        when(sessionFactory.getCurrentSession()).thenReturn(new Session());

        // Act and Assert
        assertThatThrownBy(() -> userDao.saveUser(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testUserExists() {
        // Arrange
        User user = new User();
        when(sessionFactory.getCurrentSession()).thenReturn(new Session());
        when(sessionFactory.getCurrentSession().createQuery(any(String.class), any(Class.class))).thenReturn(new Query<>());
        when(sessionFactory.getCurrentSession().createQuery("from CUSTOMER where username = :username", User.class).getResultList()).thenReturn(List.of(user));

        // Act
        boolean exists = userDao.userExists(user.getUsername());

        // Assert
        assertThat(exists).isTrue();
    }

    @Test
    public void testUserExists_NotExists() {
        // Arrange
        when(sessionFactory.getCurrentSession()).thenReturn(new Session());
        when(sessionFactory.getCurrentSession().createQuery(any(String.class), any(Class.class))).thenReturn(new Query<>());
        when(sessionFactory.getCurrentSession().createQuery("from CUSTOMER where username = :username", User.class).getResultList()).thenReturn(List.of());

        // Act
        boolean exists = userDao.userExists("username");

        // Assert
        assertThat(exists).isFalse();
    }

    @Test
    public void testUserExists_NullUsername() {
        // Act and Assert
        assertThatThrownBy(() -> userDao.userExists(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testGetUserByUsername() {
        // Arrange
        User user = new User();
        when(sessionFactory.getCurrentSession()).thenReturn(new Session());
        when(sessionFactory.getCurrentSession().createQuery(any(String.class), any(Class.class))).thenReturn(new Query<>());
        when(sessionFactory.getCurrentSession().createQuery("from CUSTOMER where username = :username", User.class).getSingleResult()).thenReturn(user);

        // Act
        User foundUser = userDao.getUserByUsername(user.getUsername());

        // Assert
        assertThat(foundUser).isNotNull();
        assertThat(foundUser).isEqualTo(user);
    }

    @Test
    public void testGetUserByUsername_NotFound() {
        // Arrange
        when(sessionFactory.getCurrentSession()).thenReturn(new Session());
        when(sessionFactory.getCurrentSession().createQuery(any(String.class), any(Class.class))).thenReturn(new Query<>());
        when(sessionFactory.getCurrentSession().createQuery("from CUSTOMER where username = :username", User.class).getSingleResult()).thenThrow(NoResultException.class);

        // Act
        User foundUser = userDao.getUserByUsername("username");

        // Assert
        assertThat(foundUser).isNull();
    }

    @Test
    public void testGetUserByUsername_NullUsername() {
        // Act and Assert
        assertThatThrownBy(() -> userDao.getUserByUsername(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testGetUserById() {
        // Arrange
        User user = new User();
        when(sessionFactory.getCurrentSession()).thenReturn(new Session());
        when(sessionFactory.getCurrentSession().get(any(Class.class), any(Integer.class))).thenReturn(user);

        // Act
        User foundUser = userDao.getUserById(1);

        // Assert
        assertThat(foundUser).isNotNull();
        assertThat(foundUser).isEqualTo(user);
    }

    @Test
    public void testGetUserById_NotFound() {
        // Arrange
        when(sessionFactory.getCurrentSession()).thenReturn(new Session());
        when(sessionFactory.getCurrentSession().get(any(Class.class), any(Integer.class))).thenReturn(null);

        // Act
        User foundUser = userDao.getUserById(1);

        // Assert
        assertThat(foundUser).isNull();
    }
}
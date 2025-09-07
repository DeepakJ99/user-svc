package com.squiggy.user_svc.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.squiggy.user_svc.model.DAO.User;
@DataJpaTest
public class UserRepositoryTests {

    @Autowired
    UserRepository userRepository;

    @Test
    void testUserSave(){
        User user = new User();
        user.setName("Alice");
        user.setPassword("Password");
        userRepository.save(user);

        assert !userRepository.findAll().isEmpty();
    }

}

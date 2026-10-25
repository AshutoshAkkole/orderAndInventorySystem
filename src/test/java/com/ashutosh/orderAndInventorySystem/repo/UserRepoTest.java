package com.ashutosh.orderAndInventorySystem.repo;

import com.ashutosh.orderAndInventorySystem.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class UserRepoTest {

    private final UserRepo userRepo;

    @Autowired
    UserRepoTest(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    @Test
    void savesAndLoadsUser() {
        User user = new User(
                "sam-test",
                "Sam",
                "Lee",
                User.Type.User,
                "test-hash"
        );

        User savedUser = userRepo.saveAndFlush(user);

        User loadedUser = userRepo.findByUsername("sam-test")
                .orElseThrow();

        assertEquals("Sam", loadedUser.getFirstname());
        assertEquals("Lee", loadedUser.getLastname());
        assertEquals(User.Type.User, loadedUser.getUserType());
        assertEquals("test-hash", loadedUser.getHashPassword());
    }

}

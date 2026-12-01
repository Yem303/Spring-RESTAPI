package com.spring.restapi.init;

import com.spring.restapi.model.User;
import com.spring.restapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserInitialize implements CommandLineRunner {

    private final UserRepository userRepository;
    @Override
    public void run(String... args) throws Exception {
        if(userRepository.count()== 0){
            User useEntity1 = new User();
            useEntity1.setId(UUID.randomUUID());
            useEntity1.setFullName("Administrator");
            useEntity1.setName("admin");
            useEntity1.setPassword("admin123");
            userRepository.save(useEntity1);

            User useEntity2 = new User();
            useEntity2.setId(UUID.randomUUID());
            useEntity2.setFullName("Designer");
            useEntity2.setName("designer");
            useEntity2.setPassword("designer123");
            userRepository.save(useEntity2);
        }
    }
}

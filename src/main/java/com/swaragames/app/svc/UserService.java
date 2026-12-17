package com.swaragames.app.svc;

import com.swaragames.app.entity.User;
import com.swaragames.app.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void saveUser(User user) {
        List<User> users = userRepository.findAllByEmail(user.getEmail());
        if (users.isEmpty()) {
            User savedUser = userRepository.save(user);
            log.info("Created user record with id={}", savedUser.getId());
        } else {
            log.info("User record already exists with id={}", users.get(0).getId());
        }
    }
}

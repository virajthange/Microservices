package com.viraj.user.serviceImplementations;

import com.viraj.user.Repository.UserRepository;
import com.viraj.user.entities.User;
import com.viraj.user.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public User createUser(User user) {
        user.setId(UUID.randomUUID().toString());
        User save = userRepository.save(user);
        return save;
    }

    @Override
    public User getUser(String id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found...!"));
        return user;
    }

    @Override
    public List<User> getAllUsers() {
        List<User> all = userRepository.findAll();
        return all;
    }
}

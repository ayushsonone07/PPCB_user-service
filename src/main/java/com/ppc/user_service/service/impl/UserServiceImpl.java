package com.ppc.user_service.service.impl;

import com.ppc.user_service.entity.User;
import com.ppc.user_service.repository.UserRepository;
import com.ppc.user_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

//    public UserServiceImpl(UserRepository userRepository){this.userRepository = userRepository;}

    @Override
    public User createUser(User user) {
        return(User) userRepository.save(user);
    }

    @Override
    public Optional<User> getUserById(long id) {
        return userRepository.findById(id);
    }

    @Override
    public List<User> getAllUsres() {
        return userRepository.findAll();
    }
}

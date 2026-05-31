package com.ppc.user_service.service;

import com.ppc.user_service.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(User user);
    Optional<User> getUserById(long id);
    List<User> getAllUsres();
}

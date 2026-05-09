package com.pavsol.service;

import com.pavsol.exception.UserException;
import com.pavsol.modal.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User getUserById(Long id) throws UserException;
    List<User> getAllUsers();
    String deleteUser(Long id) throws UserException;
    User updateUser(Long id, User user) throws UserException;
}

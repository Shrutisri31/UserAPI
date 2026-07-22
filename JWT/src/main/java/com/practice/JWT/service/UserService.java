package com.practice.JWT.service;

import com.practice.JWT.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    // CRUD - Create, Read, Update, Delete - list of users

    User createUser(User user);
    User getById(Long id);
    List<User> getAll();

    User update(User user, Long id);
    void deleteById(Long id);
    void deleteAll();




}

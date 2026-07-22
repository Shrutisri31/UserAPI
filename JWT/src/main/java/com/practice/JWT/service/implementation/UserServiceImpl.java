package com.practice.JWT.service.implementation;

import com.practice.JWT.entity.User;
import com.practice.JWT.exception.UserNotFoundException;
import com.practice.JWT.repository.UserRepository;
import com.practice.JWT.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User getById(Long id) {
//        return userRepository.findById(id);
        Optional<User> optionalUser = userRepository.findById(id);
        if(optionalUser.isPresent()){
            return optionalUser.get();
        }else{
            throw new UserNotFoundException("User not found with id " + id);
        }
    }

    @Override
    public List<User> getAll() {
        return userRepository.findAll();
    }

    @Override
    public User update(User user, Long id) {
        Optional<User> optionalUser = userRepository.findById(id);
        if(optionalUser.isPresent()){
            user.setId(id);
            return userRepository.save(user);
        }else{
            throw new UserNotFoundException("User doesn't exists with id " + id);
        }
    }

    @Override
    public void deleteById(Long id) {
        if(userRepository.existsById(id)) {
            userRepository.deleteById(id);
        }else{
            throw new UserNotFoundException("User doesn't exists with id " + id);
        }
    }

    @Override
    public void deleteAll() {
        userRepository.deleteAll();
    }
}

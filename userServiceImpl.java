package com.gt.employee.service;

import com.gt.employee.dto.userRequestDto;
import com.gt.employee.entity.User;
import com.gt.employee.exception.ResourceNotFoundException;
import com.gt.employee.repository.userRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class userServiceImpl implements userService {

    private final userRepository userRepository;
    public userServiceImpl(userRepository userRepository) {
        this.userRepository = userRepository;

    }

    @Override
    public User createUser(userRequestDto dto) {
      User user = new User();
      user.setName(dto.getName());
      user.setEmail(dto.getEmail());
        user.setAge(dto.getAge());
       System.out.println(dto.getAge());

        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) {

        return userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found"));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUser(Long id, userRequestDto dto) {
        User user = getUserById(id);
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setAge(dto.getAge());
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
      User user = getUserById(id);
      userRepository.delete(user);
    }
}

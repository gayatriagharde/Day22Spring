package com.gt.employee.service;

import com.gt.employee.dto.userRequestDto;
import com.gt.employee.entity.User;

import java.util.List;

public interface userService
{
    public  User createUser(userRequestDto dto);
    public User getUserById(Long id);
    public List<User> getAllUsers();
    public User updateUser(Long id, userRequestDto dto);
    public  void deleteUser(Long id);
}

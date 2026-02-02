package com.demo.project.service;

import com.demo.project.dto.UserDto;
//import org.springframework.stereotype.Service;


public interface UserService {
    UserDto createUser(UserDto userDto);
    UserDto getUserByUsername(String username);
    UserDto updateUser(Long userId, UserDto userDto);
}

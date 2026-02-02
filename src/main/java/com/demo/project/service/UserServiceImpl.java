package com.demo.project.service;


import com.demo.project.Exception.UserNotFoundException;
import com.demo.project.Mapper.UserMapper;
import com.demo.project.Repository.UserRepository;
import com.demo.project.dto.UserDto;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    @Override
    public UserDto createUser(UserDto userDto) {
        User user = userMapper.toEntity(userDto);
        user = userRepository.save(user);
        return userMapper.toDto(user);
    }

    @Override
    public UserDto getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(username));
        return userMapper.toDto(user);
    }

    @Override
    public UserDto updateUser(Long userId, UserDto userDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId.toString()));
        user.setUsername(userDto.getUsername());
        //user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user = userRepository.save(user);
        return userMapper.toDto(user);
    }
}


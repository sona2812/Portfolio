package com.demo.project.Mapper;


import com.demo.project.dto.UserDto;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    User user;
    @Autowired
    public UserMapper(User user)
    {
        this.user=user;
    }
    public User toEntity(UserDto userDto) {

        //user.setId(userDto.getId());
        user.setUsername(userDto.getUsername());
        //user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        return user;
    }

    public UserDto toDto(User user) {
        UserDto userDto = new UserDto();
        //userDto.setId(user.getId());
        userDto.setUsername(user.getUsername());
        //userDto.setEmail(user.getEmail());
        userDto.setPassword(user.getPassword());
        return userDto;
    }
}

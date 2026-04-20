package com.example.demo.dto;

import com.example.demo.entity.user.User;


public class UserMapper {

    public static UserDto ToDto(User user) {
        UserDto userDto = new UserDto();
        userDto.setEmail(user.getEmail());
        userDto.setName(user.getName());
        userDto.setId(user.getId());
        return userDto;
    }



}

package com.spring.restapi.mapper;

import com.spring.restapi.dto.UserAddDto;
import com.spring.restapi.dto.UserDto;
import com.spring.restapi.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    // TODO Implement mapping logic
    User userAddDtoToUser(UserAddDto userAddDto);

    UserDto uerToUserDto(User user);
}

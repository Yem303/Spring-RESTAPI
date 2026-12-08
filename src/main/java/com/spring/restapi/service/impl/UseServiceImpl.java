package com.spring.restapi.service.impl;

import com.spring.restapi.dto.UserAddDto;
import com.spring.restapi.dto.UserDto;
import com.spring.restapi.dto.UserUpdateDto;
import com.spring.restapi.mapper.UserMapper;
import com.spring.restapi.model.User;
import com.spring.restapi.repository.UserRepository;
import com.spring.restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UseServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;



    @Override
    public List<UserDto> getUsers() {
        return userRepository.findAll()
                .stream().map(userMapper::uerToUserDto).toList();
    }

    @Override
    public UserDto addNew(UserAddDto userAddDto) {
        if(userRepository.existsByName(userAddDto.name())){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username already Exists"
            );

        }
        User addUser = userMapper.userAddDtoToUser(userAddDto);
        addUser.setId(UUID.randomUUID());
        User saveUser = userRepository.save(addUser);
        return new UserDto(saveUser.getId(),saveUser.getFullName());
    }

    @Override
    public UserDto getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::uerToUserDto)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NO_CONTENT,
                        "User not fount"
                ));
    }

    @Override
    public void deleteById(UUID id) {
        if(!userRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NO_CONTENT, "User not fount");
        }
        userRepository.deleteById(id);
    }

    @Override
    public UserDto updateById(UUID id, UserUpdateDto userUpdateDto) {
        User user = userRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NO_CONTENT,
                        "User not fount"
                ));
        user.setFullName(userUpdateDto.fullName());
        userRepository.save(user);
        return userMapper.uerToUserDto(user);
    }
}

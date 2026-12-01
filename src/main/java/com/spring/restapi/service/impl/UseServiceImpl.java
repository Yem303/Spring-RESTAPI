package com.spring.restapi.service.impl;

import com.spring.restapi.dto.UserAddDto;
import com.spring.restapi.dto.UserDto;
import com.spring.restapi.dto.UserUpdateDto;
import com.spring.restapi.model.User;
import com.spring.restapi.repository.UserRepository;
import com.spring.restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UseServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<UserDto> getUsers() {
        return userRepository.findAll()
                .stream().map(user -> new UserDto(user.getId(), user.getFullName())).toList();
    }

    @Override
    public UserDto addNew(UserAddDto userAddDto) {

        User addUser = new User();
        addUser.setId(UUID.randomUUID());
        addUser.setFullName(userAddDto.fullName());
        addUser.setName(userAddDto.name());
        addUser.setPassword(userAddDto.password());
        User saveUser = userRepository.save(addUser);
        return new UserDto(saveUser.getId(),saveUser.getFullName());
    }

    @Override
    public UserDto getById(UUID id) {
        return userRepository.findById(id)
                .map(user -> new UserDto(user.getId(), user.getFullName()))
                .orElse(null);
    }

    @Override
    public void deleteById(UUID id) {

    }

    @Override
    public UserDto updateById(UUID id, UserUpdateDto userUpdateDto) {
        return null;
    }
}

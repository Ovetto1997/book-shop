package com.luca.bookshop.service;

import com.luca.bookshop.dto.RegisterRequest;
import com.luca.bookshop.dto.UserResponse;
import com.luca.bookshop.exception.UsernameAlreadyExistsException;
import com.luca.bookshop.mapper.UserMapper;
import com.luca.bookshop.model.Role;
import com.luca.bookshop.model.Users;
import com.luca.bookshop.repository.UserDao;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserDao userDao;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserDao userDao, UserMapper userMapper, PasswordEncoder passwordEncoder) {
        this.userDao = userDao;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(RegisterRequest requestDto) {
        if (userDao.existsByUsername(requestDto.username())) {
            throw new UsernameAlreadyExistsException(requestDto.username());
        }
        Users user = new Users();
        user.setUsername(requestDto.username());
        user.setPassword(passwordEncoder.encode(requestDto.password()));
        user.setRole(Role.USER);

        return userMapper.toResponse(userDao.save(user));
    }

    public List<UserResponse> findAll() {
        return userMapper.toResponseList(userDao.findAll());
    }
}

package com.luca.bookshop.mapper;


import com.luca.bookshop.dto.UserResponse;
import com.luca.bookshop.model.Users;
import org.mapstruct.Mapper;

import java.util.List;


@Mapper(componentModel = "Spring")
public interface UserMapper {
    UserResponse toResponse(Users user);

    List<UserResponse> toResponseList(List<Users> users);


}

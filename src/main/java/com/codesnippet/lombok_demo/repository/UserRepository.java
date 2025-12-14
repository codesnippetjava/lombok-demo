package com.codesnippet.lombok_demo.repository;

import com.codesnippet.lombok_demo.model.UserDto;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    public UserDto findById(Long id) {
        return new UserDto(id, "Chetan", "chetan@email.com");
    }
}

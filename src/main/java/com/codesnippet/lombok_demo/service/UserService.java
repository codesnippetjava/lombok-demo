package com.codesnippet.lombok_demo.service;

import com.codesnippet.lombok_demo.model.Product;
import com.codesnippet.lombok_demo.model.UserDto;
import com.codesnippet.lombok_demo.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    public UserDto getUser(Long id) {

        Product product = Product.builder()
                .name("A")
                .price(1)
                .build();
        log.info("product{}", product);
        UserDto byId = userRepository.findById(id);
        log.info("name:{}", byId.getId());
        return byId;
    }
}

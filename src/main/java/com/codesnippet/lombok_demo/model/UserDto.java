package com.codesnippet.lombok_demo.model;

import lombok.*;



@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserDto {

    private Long id;
    private String name;
    private String email;

}

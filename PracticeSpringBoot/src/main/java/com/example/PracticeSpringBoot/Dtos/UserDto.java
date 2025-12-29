package com.example.PracticeSpringBoot.Dtos;

import com.example.PracticeSpringBoot.Models.Product;
import lombok.Getter;
import lombok.Setter;

import javax.management.relation.Role;
import java.util.List;

@Getter
@Setter
public class UserDto {
    private String name;
    private String email;
    private List<RoleDto> roleList;

}

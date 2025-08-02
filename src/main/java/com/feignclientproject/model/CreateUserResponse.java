package com.feignclientproject.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CreateUserResponse {
    private String name;
    private String job;
    private String id;
    private String createdAt;
}

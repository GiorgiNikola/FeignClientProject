package com.feignclientproject.model;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@Size
@AllArgsConstructor
public class UpdateUserResponse {
    private String name;
    private String job;
    private String updatedAt;
}

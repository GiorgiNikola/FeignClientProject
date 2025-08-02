package com.feignclientproject.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class SingleUserResponse {
    private UserData data;
    private Support support;
}

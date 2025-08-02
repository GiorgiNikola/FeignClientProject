package com.feignclientproject.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserData {
    private int id;
    private String email;
    @JsonProperty("first_name")
    private String firstName;
    @JsonProperty("last_name")
    private String lastName;
    private String avatar;
}

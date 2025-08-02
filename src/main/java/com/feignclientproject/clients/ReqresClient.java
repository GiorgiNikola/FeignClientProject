package com.feignclientproject.clients;

import com.feignclientproject.config.ReqresClientConfig;
import com.feignclientproject.model.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "reqresClient", url = "https://reqres.in/api", configuration = ReqresClientConfig.class)
public interface ReqresClient {
    // GET /users?page=2
    @GetMapping("/users")
    UserListResponse getUsers(@RequestParam("page") int page);

    // GET /users/{id}
    @GetMapping("/users/{id}")
    SingleUserResponse getUserById(@PathVariable("id") int id);

    // POST /users
    @PostMapping("/users")
    CreateUserResponse createUser(@RequestBody UserRequest request);

    // PUT /users/{id}
    @PutMapping("/users/{id}")
    UpdateUserResponse updateUser(@PathVariable("id") int id, @RequestBody UserRequest request);

    // PATCH /users/{id}
    @PatchMapping("/users/{id}")
    UpdateUserResponse patchUser(@PathVariable("id") int id, @RequestBody UserRequest request);

    // DELETE /users/{id}
    @DeleteMapping("/users/{id}")
    void deleteUser(@PathVariable("id") int id);

    // POST /register
    @PostMapping("/register")
    RegisterResponse register(@RequestBody RegisterRequest request);

    // POST /login
    @PostMapping("/login")
    LoginResponse login(@RequestBody LoginRequest request);
}

package com.feignclientproject.controllers;

import com.feignclientproject.clients.ReqresClient;
import com.feignclientproject.model.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reqres")
@RequiredArgsConstructor
public class ReqresController {

    private final ReqresClient reqresClient;

    @Operation(summary = "მომხმარებლების სიის წამოღება", description = "აბრუნებს მომხმარებლების სია მითითებული გვერდისთვის")
    @ApiResponse(responseCode = "200", description = "მომხმარებლების სია დაბრუნდა წარმატებით")
    @GetMapping("/users")
    public ResponseEntity<UserListResponse> getUsers(@RequestParam(defaultValue = "1") int page) {
        return ResponseEntity.ok(reqresClient.getUsers(page));
    }

    @Operation(summary = "მომხმარებლის დეტალები ID-ით", description = "აბრუნებს კონკრეტული მომხმარებლის დეტალებს")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "მომხმარებელი მოიძებნა"),
            @ApiResponse(responseCode = "404", description = "მომხმარებელი ვერ მოიძებნა")
    })
    @GetMapping("/users/{id}")
    public ResponseEntity<SingleUserResponse> getUserById(@PathVariable int id) {
        return ResponseEntity.ok(reqresClient.getUserById(id));
    }

    @Operation(summary = "მომხმარებლის შექმნა", description = "ახალი მომხმარებლის შექმნა სახელით და პროფესიით")
    @ApiResponse(responseCode = "201", description = "მომხმარებელი წარმატებით შეიქმნა")
    @PostMapping("/users")
    public ResponseEntity<CreateUserResponse> createUser(@RequestBody UserRequest request) {
        return ResponseEntity.ok(reqresClient.createUser(request));
    }

    @Operation(summary = "მომხმარებლის განახლება", description = "მომხმარებლის სრული განახლება ID-ის მიხედვით")
    @PutMapping("/users/{id}")
    public ResponseEntity<UpdateUserResponse> updateUser(@PathVariable int id, @RequestBody UserRequest request) {
        return ResponseEntity.ok(reqresClient.updateUser(id, request));
    }

    @Operation(summary = "მომხმარებლის ნაწილობრივი განახლება", description = "მხოლოდ ზოგი ველის განახლება PATCH-ით")
    @PatchMapping("/users/{id}")
    public ResponseEntity<UpdateUserResponse> patchUser(@PathVariable int id, @RequestBody UserRequest request) {
        return ResponseEntity.ok(reqresClient.patchUser(id, request));
    }

    @Operation(summary = "მომხმარებლის წაშლა", description = "მომხმარებლის წაშლა ID-ის მიხედვით")
    @ApiResponse(responseCode = "204", description = "წაშლა წარმატებით განხორციელდა")
    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable int id) {
        reqresClient.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "რეგისტრაცია", description = "მომხმარებლის რეგისტრაცია ელფოსტით და პაროლით")
    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(reqresClient.register(request));
    }

    @Operation(summary = "შესვლა", description = "შესვლა მომხმარებლის ელფოსტით და პაროლით")
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(reqresClient.login(request));
    }
}

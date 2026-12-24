package com.portfolio.nestdecouser.presentation.rest.v1.controller;

import com.portfolio.nestdecouser.application.user.command.CreateUserCommand;
import com.portfolio.nestdecouser.application.user.command.UpdateUserCommand;
import com.portfolio.nestdecouser.presentation.rest.v1.dto.CreateUserRequest;
import com.portfolio.nestdecouser.presentation.rest.v1.dto.UpdateUserRequest;
import com.portfolio.nestdecouser.presentation.rest.v1.mapper.UserRequestMapper;
import com.portfolio.shared.web.dto.SuccessResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(value = "/api/{version}/users", version = "v1")
@AllArgsConstructor
public class UserController {
    private final UserRequestMapper userRequestMapper;
    private final CommandGateway commandGateway;

    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody CreateUserRequest request) {
        CreateUserCommand cmd = this.userRequestMapper.toUserCommand(request);

        this.commandGateway.sendAndWait(cmd);

        SuccessResponse<Void> response = SuccessResponse
                .of("Create user successfully.", null);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable(name = "id") UUID id,
                                        @Valid @RequestBody UpdateUserRequest request) {

        UpdateUserCommand cmd = this.userRequestMapper.toUserCommand(id, request);

        this.commandGateway.sendAndWait(cmd);

        SuccessResponse<Void> response = SuccessResponse
                .of("Update user successfully.", null);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}

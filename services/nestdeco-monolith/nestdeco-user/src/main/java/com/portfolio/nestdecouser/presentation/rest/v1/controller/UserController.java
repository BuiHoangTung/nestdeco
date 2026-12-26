package com.portfolio.nestdecouser.presentation.rest.v1.controller;

import com.portfolio.nestdecouser.application.user.command.UpdateUserCommand;
import com.portfolio.nestdecouser.application.user.query.FindUserByIdQuery;
import com.portfolio.nestdecouser.application.user.query.result.UserResult;
import com.portfolio.nestdecouser.presentation.rest.v1.dto.UpdateUserRequest;
import com.portfolio.nestdecouser.presentation.rest.v1.mapper.UserRequestMapper;
import com.portfolio.shared.web.dto.SuccessResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseType;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(value = "/api/{version}/users", version = "v1")
@AllArgsConstructor
public class UserController {
    private final UserRequestMapper userRequestMapper;
    private final QueryGateway queryGateway;
    private final CommandGateway commandGateway;

    @GetMapping("/{userId}")
    public ResponseEntity<SuccessResponse<UserResult>> getUserById(@PathVariable(name = "userId") UUID userId) {
        UserResult result = this.queryGateway
                .query(new FindUserByIdQuery(userId), UserResult.class)
                .join();

        return ResponseEntity.ok().body(SuccessResponse.of("Successful", result));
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

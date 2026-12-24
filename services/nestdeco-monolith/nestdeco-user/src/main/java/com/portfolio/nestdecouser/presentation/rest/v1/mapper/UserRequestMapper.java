package com.portfolio.nestdecouser.presentation.rest.v1.mapper;

import com.portfolio.nestdecouser.application.user.command.CreateUserCommand;
import com.portfolio.nestdecouser.application.user.command.UpdateUserCommand;
import com.portfolio.nestdecouser.presentation.rest.v1.dto.CreateUserRequest;
import com.portfolio.nestdecouser.presentation.rest.v1.dto.UpdateUserRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface UserRequestMapper {
    CreateUserCommand toUserCommand(CreateUserRequest request);
    UpdateUserCommand toUserCommand(UUID userId, UpdateUserRequest request);
}

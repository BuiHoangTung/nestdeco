package com.portfolio.nestdecouser.presentation.rest.v1.mapper;

import com.portfolio.nestdecouser.application.user.command.CreateUserCommand;
import com.portfolio.nestdecouser.presentation.rest.v1.dto.CreateUserRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserRequestMapper {
    CreateUserCommand toUserCommand(CreateUserRequest request);
}

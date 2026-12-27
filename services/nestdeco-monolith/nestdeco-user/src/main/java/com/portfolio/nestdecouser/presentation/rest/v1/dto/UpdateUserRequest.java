package com.portfolio.nestdecouser.presentation.rest.v1.dto;

import com.portfolio.nestdecouser.domain.model.user.Gender;
import com.portfolio.nestdecouser.presentation.rest.validator.AbsentConstraint;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record UpdateUserRequest(
        @AbsentConstraint
        @Size(max = 100, message = "{user.validation.name.length}")
        String name,

        Gender gender,

        @Past(message = "{user.validation.dob.past}")
        LocalDate dob,

        @AbsentConstraint
        @Size(max = 255, message = "{user.validation.avatarKey.length}")
        String avatarKey
) {}

package com.portfolio.nestdecouser.infrastructure.persistence.user;

import com.portfolio.nestdecouser.domain.model.user.*;
import org.mapstruct.Mapper;

import java.time.LocalDate;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {
    UserEntity toEntity(User user);

    default UUID map(UserId userId) {
        return userId != null
                ? userId.value()
                : null;
    }

    default String map(UserName userName) {
        return userName != null
                ? userName.value()
                : null;
    }

    default String map(PhoneNumber phoneNumber) {
        return phoneNumber != null
                ? phoneNumber.value()
                : null;
    }

    default LocalDate map(DateOfBirth dob) {
        return dob != null
                ? dob.value()
                : null;
    }
}

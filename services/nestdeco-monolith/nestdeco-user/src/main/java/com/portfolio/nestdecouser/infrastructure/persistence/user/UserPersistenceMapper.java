package com.portfolio.nestdecouser.infrastructure.persistence.user;

import com.portfolio.nestdecouser.domain.model.user.*;
import org.mapstruct.Mapper;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;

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

    default User toDomain(UserEntity e) {
        if(e == null) return null;

        return User.reconstitute(
                new UserId(e.getId()),
                wrap(e.getName(), UserName::new),
                wrap(e.getPhoneNumber(), PhoneNumber::new),
                e.getGender(),
                wrap(e.getDob(), DateOfBirth::new),
                e.getAvatarKey()
        );
    }

    private static <T, R>R wrap(T value, Function<T, R> constructor) {
        return value == null ? null : constructor.apply(value);
    }
}

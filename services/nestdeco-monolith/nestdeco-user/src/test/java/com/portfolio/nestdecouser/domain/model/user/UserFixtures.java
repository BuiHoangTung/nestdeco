package com.portfolio.nestdecouser.domain.model.user;

import java.time.LocalDate;

final class UserFixtures {
    static final UserName NAME = new UserName("Bui Hoang Tung");
    static final PhoneNumber PHONE_NUMBER = new PhoneNumber("0902123321");
    static final DateOfBirth DOB = new DateOfBirth(LocalDate.of(2004, 1, 16));
    static final String AVATAR_KEY = "avatar/abc-123.png";

    private UserFixtures() {}

    static User newUser() {
        return User.create(new UserId(), NAME, PHONE_NUMBER);
    }

    static User completedUser() {
        return User.reconstitute(
                new UserId(),
                NAME,
                PHONE_NUMBER,
                Gender.MALE,
                DOB,
                AVATAR_KEY
        );
    }
}

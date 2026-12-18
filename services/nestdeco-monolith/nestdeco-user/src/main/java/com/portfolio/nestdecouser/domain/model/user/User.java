package com.portfolio.nestdecouser.domain.model.user;

import com.portfolio.shared.core.dddabstraction.domain.AggregateRoot;

public class User extends AggregateRoot<UserId> {
    private UserName name;
    private PhoneNumber phoneNumber;
    private Gender gender;
    private DateOfBirth dob;
    private String avatarKey;

    private User(UserId userId) {
        super(userId);
    }

    public static User create(UserId userId) {
        return new User(userId);
    }
}

package com.portfolio.nestdecouser.domain.model.user;

import com.portfolio.core.dddabstraction.domain.AggregateRoot;

import java.util.Date;

public class User extends AggregateRoot<UserId> {
    private UserId userId;
    private String name;
    private Gender gender;
    private Date dob;
    private String avatar;

    private User(UserId userId) {
        super(userId);
    }

    public User createUser() {
        return new User(new UserId());
    }
}

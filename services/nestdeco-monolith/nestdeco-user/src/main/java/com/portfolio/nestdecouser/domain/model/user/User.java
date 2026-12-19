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

    public static User create(UserId userId, UserName name, PhoneNumber phoneNumber) {
        User user = new User(userId);

        user.name = name;
        user.phoneNumber = phoneNumber;

        return user;
    }

    public UserName getName() {return name;}
    public PhoneNumber getPhoneNumber() {return phoneNumber;}
    public Gender getGender() {return gender;}
    public DateOfBirth getDob() {return dob;}
    public String getAvatarKey() {return avatarKey;}
}

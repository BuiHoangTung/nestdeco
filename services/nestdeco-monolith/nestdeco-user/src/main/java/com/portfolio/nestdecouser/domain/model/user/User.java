package com.portfolio.nestdecouser.domain.model.user;

import com.portfolio.nestdecouser.domain.exception.UserDomainException;
import com.portfolio.nestdecouser.domain.exception.UserErrorCode;
import com.portfolio.shared.core.dddabstraction.domain.AggregateRoot;

import java.time.LocalDate;

public class User extends AggregateRoot<UserId> {
    private UserName name;
    private PhoneNumber phoneNumber;
    private Gender gender;
    private DateOfBirth dob;
    private String avatarKey;

    private User(UserId userId) {
        super(userId);
    }

    private User(UserId userId,
                 UserName name,
                 PhoneNumber phoneNumber,
                 Gender gender,
                 DateOfBirth dob,
                 String avatarKey) {
        this(userId);
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.dob = dob;
        this.avatarKey = avatarKey;
    }

    public static User create(UserId userId, UserName name, PhoneNumber phoneNumber) {
        User user = new User(userId);

        user.name = name;
        user.phoneNumber = phoneNumber;

        return user;
    }

    public static User reconstitute(UserId userId,
                                    UserName name,
                                    PhoneNumber phoneNumber,
                                    Gender gender,
                                    DateOfBirth dob,
                                    String avatarKey) {
        return new User(userId, name, phoneNumber, gender, dob, avatarKey);
    }

    public void update(String name,
                       Gender gender,
                       LocalDate dob,
                       String avatarKey) {
        if(name != null) this.name = new UserName(name);
        if(gender != null)this.gender = gender;
        if(dob != null) this.dob = new DateOfBirth(dob);
        if(avatarKey != null) {
            if(avatarKey.isBlank()) {
                throw new UserDomainException(UserErrorCode.USER_AVATAR_KEY_VALUE_REQUIRED);
            }
            this.avatarKey = avatarKey;
        }
    }

    public UserName getName() {return name;}
    public PhoneNumber getPhoneNumber() {return phoneNumber;}
    public Gender getGender() {return gender;}
    public DateOfBirth getDob() {return dob;}
    public String getAvatarKey() {return avatarKey;}
}

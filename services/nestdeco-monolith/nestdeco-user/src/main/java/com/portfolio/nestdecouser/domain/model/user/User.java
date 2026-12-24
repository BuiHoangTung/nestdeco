package com.portfolio.nestdecouser.domain.model.user;

import com.portfolio.nestdecouser.domain.exception.UserDomainException;
import com.portfolio.nestdecouser.domain.exception.UserErrorCode;
import com.portfolio.shared.core.dddabstraction.domain.AggregateRoot;

import java.time.LocalDate;
import java.util.Objects;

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

        // Initiating and validating before insert value:
        UserName newName = (name != null) ? new UserName(name) : null;
        DateOfBirth newDob = (dob != null) ? new DateOfBirth(dob) : null;

        if(this.gender != null && (gender != null && this.gender != gender)) {
            throw new UserDomainException(UserErrorCode.USER_GENDER_ALREADY_SET);
        }
        if(this.dob != null && (dob != null && !this.dob.equals(newDob))){
            throw new UserDomainException(UserErrorCode.USER_DOB_ALREADY_SET);
        }

        if(avatarKey != null && avatarKey.isBlank()) {
            throw new UserDomainException(UserErrorCode.USER_AVATAR_KEY_VALUE_REQUIRED);
        }

        // Insert:
        if(newName != null) this.name = newName;
        if(gender != null) this.gender = gender;
        if(newDob != null) this.dob = newDob;
        if(avatarKey != null) this.avatarKey = avatarKey;
    }

    public UserName getName() {return name;}
    public PhoneNumber getPhoneNumber() {return phoneNumber;}
    public Gender getGender() {return gender;}
    public DateOfBirth getDob() {return dob;}
    public String getAvatarKey() {return avatarKey;}
}

package com.portfolio.nestdecouser.domain.model.user;

import static org.junit.jupiter.api.Assertions.*;

import com.portfolio.nestdecouser.domain.exception.UserDomainException;
import com.portfolio.nestdecouser.domain.exception.UserErrorCode;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.function.Consumer;


class UserTest {
    @Nested
    class Update {
        @Test
        void setsGenderAndDobFirstTime() {
            User user = UserFixtures.newUser();

            user.update(null, Gender.FEMALE, UserFixtures.DOB.value(), null);

            assertEquals(UserFixtures.NAME, user.getName());
            assertEquals(Gender.FEMALE, user.getGender());
            assertEquals(UserFixtures.DOB, user.getDob());
        }

        @Test
        void changesNameAndAvatar() {
            User user = UserFixtures.completedUser();

            user.update("Nguyen Van A", null, null, "avatar/new.png");

            assertEquals(new UserName("Nguyen Van A"), user.getName());
            assertEquals("avatar/new.png", user.getAvatarKey());
            assertEquals(Gender.MALE, user.getGender());
            assertEquals(UserFixtures.DOB, user.getDob());
        }

        @Test
        void keepsValuesWhenAllNull() {
            User user = UserFixtures.completedUser();
            user.update(null, null, null, null);
            assertOriginal(user);
        }

        @Test
        void acceptsSameGenderAndDob() {
            User user = UserFixtures.completedUser();
            user.update(null, Gender.MALE, UserFixtures.DOB.value(), null);

            assertOriginal(user);
        }

        @Test
        void rejectsDifferentGender() {
            assertRejected(UserErrorCode.USER_GENDER_ALREADY_SET,
                    u -> u.update("Other", Gender.FEMALE, null, null));
        }

        @Test
        void rejectsDifferentDob() {
            assertRejected(UserErrorCode.USER_DOB_ALREADY_SET,
                    u -> u.update("Other", null, UserFixtures.DOB.value().plusDays(1), null));
        }


        @Test
        void rejectsBlankAvatar() {
            assertRejected(UserErrorCode.USER_AVATAR_KEY_VALUE_REQUIRED,
                    u -> u.update("Other", null, null, "  "));
        }

        // Invalid because date of birth is in feature!!!
        @Test
        void invalidDobChangesNothing() {
            User user = UserFixtures.newUser();
            assertThrows(UserDomainException.class, () ->
                    user.update("Other", Gender.MALE, LocalDate.now().plusDays(1), null));
            assertEquals(UserFixtures.NAME, user.getName());
            assertNull(user.getGender());
            assertNull(user.getDob());
        }



        private void assertRejected(UserErrorCode code, Consumer<User> action) {
            User user = UserFixtures.completedUser();

            var ex = assertThrows(UserDomainException.class, () -> action.accept(user));  // Learn more!!!

            assertEquals(code, ex.getBusinessErrorCode());
            assertOriginal(user);
        }

        private void assertOriginal(User user) {
            assertEquals(UserFixtures.NAME, user.getName());
            assertEquals(UserFixtures.PHONE_NUMBER, user.getPhoneNumber());
            assertEquals(Gender.MALE, user.getGender());
            assertEquals(UserFixtures.DOB, user.getDob());
            assertEquals("avatar/abc-123.png", user.getAvatarKey());
        }
    }
}

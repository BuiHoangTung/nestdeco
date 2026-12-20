package com.portfolio.nestdecouser.domain;

import com.portfolio.nestdecouser.domain.exception.UserDomainException;
import com.portfolio.nestdecouser.domain.model.user.PhoneNumber;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PhoneNumberTest {
    @ParameterizedTest
    @CsvSource({
            "0901234567,     +84901234567",
            "84901234567,    +84901234567",
            "+84901234567,   +84901234567",
            "0901 234 567,   +84901234567",
            "090-123-4567,   +84901234567"
    })
    void testNormalize(String input, String expected) {
       assertThat(new PhoneNumber(input).value()).isEqualTo(expected);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"0201234567", "090123456", "+840901234567", "abc", "09028ab30c", " "})
    void shouldRejectInvalidFormat(String input) {
        assertThatThrownBy(() -> new PhoneNumber(input))
                .isInstanceOf(UserDomainException.class);
    }
}

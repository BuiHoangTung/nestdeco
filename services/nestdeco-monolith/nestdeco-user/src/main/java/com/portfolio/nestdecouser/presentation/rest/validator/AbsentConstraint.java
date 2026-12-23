package com.portfolio.nestdecouser.presentation.rest.validator;

import jakarta.validation.Payload;
import jakarta.validation.constraints.Pattern;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Pattern(regexp = "^(?!\\s*$).+")
public @interface AbsentConstraint {
    String message() default "Giá trị không được để trống.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

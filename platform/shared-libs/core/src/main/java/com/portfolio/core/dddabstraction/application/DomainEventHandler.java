package com.portfolio.core.dddabstraction.application;

import org.springframework.stereotype.Component;

import java.lang.annotation.*;

@Documented
@Component
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface DomainEventHandler {}

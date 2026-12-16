package com.portfolio.core.dddabstraction.domain;

import java.time.Instant;

public interface DomainEvent {
    Instant occurredOn();
}

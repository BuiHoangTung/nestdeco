package com.portfolio.shared.core.dddabstraction.domain;

import java.time.Instant;

public interface DomainEvent {
    Instant occurredOn();
}

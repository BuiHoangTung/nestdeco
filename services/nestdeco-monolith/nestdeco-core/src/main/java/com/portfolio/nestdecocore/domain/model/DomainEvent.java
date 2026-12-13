package com.portfolio.nestdecocore.domain.model;

import java.time.Instant;

public interface DomainEvent {
    Instant occurredOn();
}

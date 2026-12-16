package com.portfolio.core.dddabstraction.infrastructure.event;

import com.portfolio.core.dddabstraction.domain.DomainEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class DomainEventPublisher {
    private final ApplicationEventPublisher applicationEventPublisher;

    public DomainEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    public void publishDomainEvent(DomainEvent domainEvent) {
        this.applicationEventPublisher.publishEvent(domainEvent);
    }
}

package com.portfolio.nestdecocore.infrastructure.event;

import com.portfolio.nestdecocore.domain.model.DomainEvent;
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

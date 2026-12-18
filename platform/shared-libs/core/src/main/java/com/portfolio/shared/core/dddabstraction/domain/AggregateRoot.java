package com.portfolio.shared.core.dddabstraction.domain;

import java.util.ArrayList;
import java.util.List;

public abstract class AggregateRoot<ID extends Identifier> extends Entity<ID> {
    private final List<DomainEvent> domainEventList = new ArrayList<>();

    protected AggregateRoot(ID id) {
        super(id);
    }

    protected void raiseDomainEvent(DomainEvent domainEvent) {
        this.domainEventList.add(domainEvent);
    }

    public List<DomainEvent> pullDomainEvents() {
        List<DomainEvent> lst = List.copyOf(this.domainEventList);
        this.domainEventList.clear();
        return lst;
    }
}

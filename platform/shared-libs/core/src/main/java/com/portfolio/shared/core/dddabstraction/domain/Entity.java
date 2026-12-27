package com.portfolio.shared.core.dddabstraction.domain;

import java.util.Objects;

public abstract class Entity<ID extends Identifier>{
    private final ID id;

    protected Entity(ID id) {
        this.id = Objects.requireNonNull(id, "Id must not be null!");
    }

    public ID getId() {
        return this.id;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Entity<?> that = (Entity<?>)o;
        return Objects.equals(this.id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

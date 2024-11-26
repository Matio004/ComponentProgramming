package org.example.observer;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;


public abstract class AbstractObserver implements Observer {
    private final String name;

    /**
     * Base class for observers.
     *
     * @param name used later on for hash code
     */
    public AbstractObserver(String name) {
        this.name = name;
    }

    /**
     * Get the name of the given observer.
     *
     * @return the name of the observer
     */
    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        AbstractObserver that = (AbstractObserver) o;

        return new EqualsBuilder().append(name, that.name).isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(name).toHashCode();
    }
}

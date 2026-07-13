package com.e_commerce.souq.common.exception;

public class IllegalStateTransitionException extends RuntimeException {
    public IllegalStateTransitionException(String resource, String from, String to) {
        super("%s cannot transition from %s to %s".formatted(resource, from, to));
    }
}

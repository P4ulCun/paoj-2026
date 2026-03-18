package com.pao.laboratory03.bonus.exception;

import com.pao.laboratory03.bonus.enums.Status;

public class InvalidTransitionException extends RuntimeException {
    private final Status fromStatus;
    private final Status toStatus;

    public InvalidTransitionException(Status fromStatus, Status toStatus) {
        super("Trecerea din " + fromStatus.name() + " in " + toStatus.name() + " este imposibila!");
        this.fromStatus = fromStatus;
        this.toStatus = toStatus;
    }

    public Status getFromStatus() {
        return fromStatus;
    }

    public Status getToStatus() {
        return toStatus;
    }
}

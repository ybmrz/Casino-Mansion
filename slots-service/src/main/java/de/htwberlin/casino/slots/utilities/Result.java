package de.htwberlin.casino.slots.utilities;

import java.util.Objects;

public class Result<T, E> {

    private final boolean success;
    private final T successData;
    private final E failureData;

    private Result(boolean success, T successData, E failureData) {

        this.success = success;
        this.successData = successData;
        this.failureData = failureData;
    }

    public static <T, E> Result<T, E> success(T data) {
        return new Result<>(
                true, Objects.requireNonNull(data), null);
    }

    public static <T, E> Result<T, E> failure(E error) {
        return new Result<>(
                false, null, Objects.requireNonNull(error));
    }

    public boolean isSuccess() {
        return success;
    }

    public boolean isFailure() {
        return !success;
    }

    public T getSuccessData() {
        return successData;
    }

    public E getFailureData() {
        return failureData;
    }
}

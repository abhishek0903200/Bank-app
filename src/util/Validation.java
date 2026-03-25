package util;

import exception.ValidationException;

@FunctionalInterface
public interface Validation<T> {
    void vaildate(T value) throws ValidationException;
}

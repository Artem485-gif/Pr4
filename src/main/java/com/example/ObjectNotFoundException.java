package com.example;

/**
 * Виняток для операцій над об'єктами, яких немає в колекції.
 */
public class ObjectNotFoundException extends RuntimeException {

    public ObjectNotFoundException(String message) {
        super(message);
    }
}
package com.amagana.smartLibrary.books.domain.model;

import org.hibernate.validator.internal.constraintvalidators.hv.ISBNValidator;

public record Isbn(String value) {

    /*private static final ISBNValidator VALIDATOR = new ISBNValidator();

    static {
        VALIDATOR.initialize(null);
    }

    public  Isbn {
        if (!VALIDATOR.isValid(value, null)) {
            throw  new IllegalArgumentException("invalid isbn: " + value);
        }
    }*/
}

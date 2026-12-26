package com.quiz.model;

/**
 * The answer to a true / false question. It stores one boolean, which
 * {@link TrueFalseQuestion} compares with its own correct value.
 */
public class BooleanAnswer implements Answer {
    private final boolean value;

    public BooleanAnswer(boolean value) {
        this.value = value;
    }

    public boolean getValue() {
        return value;
    }

    @Override
    public String displayText() {
        return value ? "True" : "False";
    }
}

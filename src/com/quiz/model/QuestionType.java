package com.quiz.model;

/**
 * The three question types the application supports, each with the label that
 * is shown in the interface.
 * <p>
 * The enum is also the key of the factory registry, so adding a fourth type
 * means adding one constant here, one question class and one factory.
 */
public enum QuestionType {
    MULTIPLE_CHOICE("Multiple Choice"),
    TRUE_FALSE("True / False"),
    SHORT_ANSWER("Short Answer");

    private final String label;

    QuestionType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}

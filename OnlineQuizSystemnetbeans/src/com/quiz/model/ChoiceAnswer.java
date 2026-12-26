package com.quiz.model;

/**
 * The answer to a multiple choice question. It keeps the index of the option
 * the student picked rather than the option text, so comparing it with the
 * correct answer is an integer comparison.
 */
public class ChoiceAnswer implements Answer {
    private final int optionIndex;

    public ChoiceAnswer(int optionIndex) {
        this.optionIndex = optionIndex;
    }

    public int getOptionIndex() {
        return optionIndex;
    }

    @Override
    public String displayText() {
        return "Option " + (optionIndex + 1);
    }
}

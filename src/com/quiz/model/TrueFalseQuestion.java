package com.quiz.model;

/**
 * A question whose answer is either true or false. The correct value is fixed
 * when the question is created, and {@link #isCorrect(Answer)} only accepts a
 * {@link BooleanAnswer} that matches it.
 */
public class TrueFalseQuestion extends Question {
    private final boolean correctValue;

    public TrueFalseQuestion(String id, String prompt, int points, boolean correctValue) {
        super(id, prompt, points);
        this.correctValue = correctValue;
    }

    public boolean getCorrectValue() {
        return correctValue;
    }

    @Override
    public QuestionType getType() {
        return QuestionType.TRUE_FALSE;
    }

    @Override
    public boolean isCorrect(Answer answer) {
        return answer instanceof BooleanAnswer
                && ((BooleanAnswer) answer).getValue() == correctValue;
    }

    @Override
    public String getCorrectAnswerText() {
        return correctValue ? "True" : "False";
    }
}

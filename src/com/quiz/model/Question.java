package com.quiz.model;

/**
 * Base class for every question type.
 * <p>
 * It holds what all questions share (id, prompt, points) and leaves three
 * things to the subclasses: the type, the check of an answer and the text of
 * the correct answer. Because of this, a quiz can keep a list of
 * {@code Question} and score it without ever asking which subclass it is
 * holding.
 * <p>
 * This is the product side of the Factory pattern: the classes in
 * {@code com.quiz.patterns.factory} are the only place that calls the
 * constructors of the three subclasses.
 */
public abstract class Question {
    private final String id;
    private final String prompt;
    private final int points;

    protected Question(String id, String prompt, int points) {
        // A question worth nothing would make the total score meaningless.
        if (points <= 0) {
            throw new IllegalArgumentException("A question needs at least 1 point.");
        }
        this.id = id;
        this.prompt = prompt;
        this.points = points;
    }

    public String getId() {
        return id;
    }

    public String getPrompt() {
        return prompt;
    }

    public int getPoints() {
        return points;
    }

    public abstract QuestionType getType();

    public abstract boolean isCorrect(Answer answer);

    public abstract String getCorrectAnswerText();

    public String describeAnswer(Answer answer) {
        return answer == null ? "No answer" : answer.displayText();
    }

    @Override
    public String toString() {
        return "[" + getType().getLabel() + "] " + prompt;
    }
}

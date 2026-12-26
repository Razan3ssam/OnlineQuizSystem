package com.quiz.model;

import com.quiz.patterns.strategy.ScoringStrategy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A finished quiz: title, description, questions, the grading strategy and
 * the time limit.
 * <p>
 * The object is immutable. It is created only by
 * {@link com.quiz.patterns.builder.StandardQuizBuilder#build()}, after the
 * builder has checked that the quiz has a title and at least one question.
 * The strategy is stored as a field, so the quiz does not decide how it is
 * graded, it just carries the strategy that will do it.
 */
public class Quiz {
    public static final double PASS_RATIO = 0.6;

    private final String id;
    private final String title;
    private final String description;
    private final List<Question> questions;
    private final ScoringStrategy scoringStrategy;
    private final int timeLimitMinutes;

    public Quiz(String id, String title, String description, List<Question> questions,
                ScoringStrategy scoringStrategy, int timeLimitMinutes) {
        this.id = id;
        this.title = title;
        this.description = description == null ? "" : description;
        this.questions = Collections.unmodifiableList(new ArrayList<>(questions));
        this.scoringStrategy = scoringStrategy;
        this.timeLimitMinutes = timeLimitMinutes;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public Question getQuestion(int index) {
        return questions.get(index);
    }

    public ScoringStrategy getScoringStrategy() {
        return scoringStrategy;
    }

    public int getTimeLimitMinutes() {
        return timeLimitMinutes;
    }

    public int getQuestionCount() {
        return questions.size();
    }

    public int getTotalPoints() {
        int total = 0;
        for (Question question : questions) {
            total += question.getPoints();
        }
        return total;
    }

    // 60% of the total, rounded up, so 60% is a pass and 59% is not.
    public int getPassMark() {
        return (int) Math.ceil(getTotalPoints() * PASS_RATIO);
    }
}

package com.quiz.model;

/**
 * A student's answer to one question.
 * <p>
 * The interface is deliberately tiny: every answer can describe itself as
 * text, and that is all the result screen needs. Each question type has its
 * own implementation, so a multiple choice answer carries an option index
 * while a short answer carries a string.
 */
public interface Answer {
    String displayText();
}

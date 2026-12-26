package com.quiz.model;

/**
 * A typed answer. The text is trimmed in the constructor, and an empty string
 * is displayed as "No answer" so the result screen never shows a blank line.
 */
public class TextAnswer implements Answer {
    private final String text;

    public TextAnswer(String text) {
        this.text = text == null ? "" : text.trim();
    }

    public String getText() {
        return text;
    }

    @Override
    public String displayText() {
        return text.isEmpty() ? "No answer" : text;
    }
}

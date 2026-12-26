package com.quiz.model;

/**
 * The three user roles. The enum keeps the label used in the interface and
 * the one rule that depends on the role, which is whether the user may build
 * quizzes. Administrators and teachers may, students may not.
 */
public enum Role {
    ADMIN("Administrator"),
    TEACHER("Teacher"),
    STUDENT("Student");

    private final String label;

    Role(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public boolean canBuildQuizzes() {
        return this != STUDENT;
    }
}

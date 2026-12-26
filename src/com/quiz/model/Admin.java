package com.quiz.model;

/**
 * An administrator. The only thing it adds is the fixed role, so the rest of
 * the program can ask {@code canBuildQuizzes()} without checking the role
 * name anywhere.
 * <p>
 * Users are created through {@link com.quiz.patterns.factory.UserFactory},
 * not with {@code new Admin(...)}.
 */
public class Admin extends User {
    public Admin(String name) {
        super(name, Role.ADMIN);
    }
}

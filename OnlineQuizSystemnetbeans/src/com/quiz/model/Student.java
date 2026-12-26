package com.quiz.model;

/**
 * A student. The role is fixed here, and {@link Role#canBuildQuizzes()}
 * returns false for it, which is why the home screen hides the "New quiz"
 * button for this kind of user.
 */
public class Student extends User {
    public Student(String name) {
        super(name, Role.STUDENT);
    }
}

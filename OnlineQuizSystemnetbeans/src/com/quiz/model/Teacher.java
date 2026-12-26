package com.quiz.model;

/**
 * A teacher. Same shape as {@link Admin}: the constructor pins the role and
 * the behaviour comes from {@link Role}.
 */
public class Teacher extends User {
    public Teacher(String name) {
        super(name, Role.TEACHER);
    }
}

# Online Quiz System

A desktop quiz application built for the **Selected Labs in Software Engineering** course at the Faculty of Computer and Information Technology, Egyptian E-Learning University.

An instructor builds a quiz, a student takes it, and the result is graded and shown at the end. It is plain Java Swing with no database: the quizzes and the scores live in memory for the length of the session.

The point of the project was the structure rather than the screens. The application is built on five design patterns, and each one is there because the code needed it, not to tick a box.

## Design patterns

| Pattern | Package | What it does here |
|---|---|---|
| Singleton | `com.quiz.patterns.singleton` | `QuizManager` and `ScoreManager` are single instances, and they are the only state that survives between screens |
| Factory | `com.quiz.patterns.factory` | The screens ask a factory for a question instead of calling `new` on a concrete class. Adding a fourth question type means one new class and one new factory, with no change to the screens. `UserFactory` turns a role into a user |
| Builder | `com.quiz.patterns.builder` | A quiz has six parts, some of them optional, so it is assembled step by step instead of through a long constructor |
| Strategy | `com.quiz.patterns.strategy` | The grading rule is an object: all-or-nothing, partial credit, or forgiving on typed answers. A new rule is a new class implementing the same interface |
| Observer | `com.quiz.patterns.observer` | The session publishes an event and the question card, the progress bar and the answered badge react to it. The model never imports a screen |

## Project structure

```
src/com/quiz/app          Main, the entry point
src/com/quiz/model        Question, Quiz, Answer, User, QuizSession and the enums
src/com/quiz/patterns     One package per design pattern
src/com/quiz/ui/screens   The five screens: role select, home, builder, play, result
src/com/quiz/ui/components  Reusable Swing components
src/com/quiz/ui/theme     Colours and fonts
```

## Running it

The project is a NetBeans project and needs JDK 11 or newer.

**NetBeans:** File > Open Project, choose this folder, then Run.

**Command line:** from this folder,

```
ant clean jar
java -jar dist/OnlineQuizSystem.jar
```

The main class is `com.quiz.app.Main`.

## Screenshots

| | |
|---|---|
| ![Role select](docs/screenshots/Role%20select.jpeg) | ![Home](docs/screenshots/Home.jpeg) |
| Role select | Home |
| ![Builder](docs/screenshots/Builder.jpeg) | ![Taking a quiz](docs/screenshots/Taking%20a%20quiz.jpeg) |
| Build a quiz | Taking a quiz |
| ![Result](docs/screenshots/Result.jpeg) | |
| Result | |

## Documentation

- `docs/report.pdf` — the design document: every class, every pattern and the reason it is there
- `docs/presentation.pdf` — the discussion slides

## Team

Sandra, Razan, Menna and Gaser.

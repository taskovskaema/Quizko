package mk.ukim.finki.wp.quizko.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.quizko.model.*;
import mk.ukim.finki.wp.quizko.model.enums.Difficulty;
import mk.ukim.finki.wp.quizko.model.enums.Role;
import mk.ukim.finki.wp.quizko.repository.jpa.AnswerRepository;
import mk.ukim.finki.wp.quizko.repository.jpa.CategoryRepository;
import mk.ukim.finki.wp.quizko.repository.jpa.QuestionRepository;
import mk.ukim.finki.wp.quizko.repository.jpa.QuizRepository;
import mk.ukim.finki.wp.quizko.repository.jpa.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {

    public static List<Category> categories = null;
    public static List<User> users = null;
    public static List<Quiz> quizzes = null;

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;
    private final PasswordEncoder passwordEncoder;

    public DataHolder(
            UserRepository userRepository,
            CategoryRepository categoryRepository,
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            AnswerRepository answerRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.answerRepository = answerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init() {
        if (userRepository.findAll().isEmpty()) {
            users = new ArrayList<>();
            users.add(new User("admin", passwordEncoder.encode("admin"), Role.ROLE_ADMIN));
            users.add(new User("user", passwordEncoder.encode("user"), Role.ROLE_USER));
            userRepository.saveAll(users);
        }

        if (categoryRepository.findAll().isEmpty()) {
            categories = new ArrayList<>();
            categories.add(new Category("General Knowledge", "Trivia about everything and anything."));
            categories.add(new Category("Science", "Physics, chemistry, biology."));
            categories.add(new Category("History", "People and events that shaped the world."));
            categories.add(new Category("Programming", "Languages, algorithms and software concepts."));
            categoryRepository.saveAll(categories);
        }

        if (quizRepository.findAll().isEmpty()) {
            User admin = userRepository.findByUsername("admin").orElseThrow();
            List<Category> categoryList = categoryRepository.findAll();
            Difficulty[] difficulties = Difficulty.values();

            //generiranje prahsanja odgovori
            quizzes = new ArrayList<>();
            for (int i = 1; i <= 8; i++) {
                Category category = categoryList.get((i - 1) % categoryList.size());
                Difficulty difficulty = difficulties[(i - 1) % difficulties.length];

                Quiz quiz = new Quiz(
                        "Quiz " + i + " - " + category.getName(),
                        "A sample " + difficulty + " quiz about " + category.getName() + ".",
                        difficulty,
                        category,
                        admin
                );
                quiz.setPublished(i % 2 == 1);
                quiz = quizRepository.save(quiz);
                quizzes.add(quiz);

                for (int q = 1; q <= 3; q++) {
                    Question question = questionRepository.save(
                            new Question("Question " + q + " of quiz " + i + "?", quiz));

                    int correctPoints = q * 10;
                    for (int a = 1; a <= 4; a++) {
                        boolean correct = (a == 1);
                        int points = correct ? correctPoints : 0;
                        answerRepository.save(
                                new Answer("Answer " + a + " (Q" + q + ")", correct, points, question));
                    }
                }
            }
        }
    }
}

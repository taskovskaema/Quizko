package mk.ukim.finki.wp.quizko.service.impl;

import mk.ukim.finki.wp.quizko.model.Category;
import mk.ukim.finki.wp.quizko.model.Quiz;
import mk.ukim.finki.wp.quizko.model.User;
import mk.ukim.finki.wp.quizko.model.enums.Difficulty;
import mk.ukim.finki.wp.quizko.model.exceptions.QuizNotFoundException;
import mk.ukim.finki.wp.quizko.repository.jpa.QuizRepository;
import mk.ukim.finki.wp.quizko.service.CategoryService;
import mk.ukim.finki.wp.quizko.service.QuizService;
import mk.ukim.finki.wp.quizko.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

import static mk.ukim.finki.wp.quizko.service.FieldFilterSpecification.*;

@Service
public class QuizServiceImpl implements QuizService {

    private final QuizRepository quizRepository;
    private final CategoryService categoryService;
    private final UserService userService;

    public QuizServiceImpl(QuizRepository quizRepository, CategoryService categoryService, UserService userService) {
        this.quizRepository = quizRepository;
        this.categoryService = categoryService;
        this.userService = userService;
    }

    @Override
    public List<Quiz> listQuizzes() {
        return quizRepository.findAll();
    }

    @Override
    public Page<Quiz> find(String title, Long categoryId, Difficulty difficulty, Boolean published,
                           Integer pageNum, Integer pageSize) {
        Specification<Quiz> specification = Specification.allOf(
                filterContainsText(Quiz.class, "title", title),
                filterEquals(Quiz.class, "category.id", categoryId),
                filterEqualsV(Quiz.class, "difficulty", difficulty),
                filterEqualsV(Quiz.class, "published", published)
        );

        return this.quizRepository.findAll(
                specification,
                PageRequest.of(pageNum, pageSize, Sort.by(Sort.Direction.DESC, "id")));
    }

    @Override
    public Quiz findById(Long id) {
        return quizRepository.findById(id).orElseThrow(() -> new QuizNotFoundException(id));
    }

    @Override
    public Quiz create(String title, String description, Difficulty difficulty, Long categoryId, String authorUsername) {
        if (title == null || title.isEmpty() || difficulty == null || categoryId == null) {
            throw new IllegalArgumentException();
        }

        Category category = categoryService.findById(categoryId);
        User author = (User) userService.loadUserByUsername(authorUsername);

        Quiz quiz = new Quiz(title, description, difficulty, category, author);
        return quizRepository.save(quiz);
    }

    @Override
    public Quiz update(Long id, String title, String description, Difficulty difficulty, Long categoryId) {
        if (title == null || title.isEmpty() || difficulty == null || categoryId == null) {
            throw new IllegalArgumentException();
        }

        Quiz quiz = findById(id);
        Category category = categoryService.findById(categoryId);

        quiz.setTitle(title);
        quiz.setDescription(description);
        quiz.setDifficulty(difficulty);
        quiz.setCategory(category);
        return quizRepository.save(quiz);
    }

    @Override
    public void delete(Long id) {
        quizRepository.deleteById(id);
    }

    @Override
    public void togglePublished(Long id) {
        Quiz quiz = findById(id);
        quiz.setPublished(!quiz.isPublished());
        quizRepository.save(quiz);
    }
}

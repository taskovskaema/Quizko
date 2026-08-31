package mk.ukim.finki.wp.quizko.service;

import mk.ukim.finki.wp.quizko.model.Quiz;
import mk.ukim.finki.wp.quizko.model.enums.Difficulty;
import org.springframework.data.domain.Page;

import java.util.List;

public interface QuizService {
    List<Quiz> listQuizzes();

    Page<Quiz> find(String title, Long categoryId, Difficulty difficulty, Boolean published,
                    Integer pageNum, Integer pageSize);

    Quiz findById(Long id);

    Quiz create(String title, String description, Difficulty difficulty, Long categoryId, String authorUsername);

    Quiz update(Long id, String title, String description, Difficulty difficulty, Long categoryId);

    void delete(Long id);

    void togglePublished(Long id);
}

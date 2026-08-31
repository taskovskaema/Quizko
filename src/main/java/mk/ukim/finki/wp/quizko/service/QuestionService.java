package mk.ukim.finki.wp.quizko.service;

import mk.ukim.finki.wp.quizko.model.Question;

import java.util.List;

public interface QuestionService {
    List<Question> findAllByQuiz(Long quizId);

    Question findById(Long id);

    Question create(String text, Long quizId);

    Question update(Long id, String text);

    void delete(Long id);
}

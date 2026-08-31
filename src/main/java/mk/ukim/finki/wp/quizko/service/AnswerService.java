package mk.ukim.finki.wp.quizko.service;

import mk.ukim.finki.wp.quizko.model.Answer;

import java.util.List;

public interface AnswerService {
    List<Answer> findAllByQuestion(Long questionId);

    Answer findById(Long id);

    Answer create(String text, boolean correct, Integer points, Long questionId);

    Answer update(Long id, String text, boolean correct, Integer points);

    void delete(Long id);
}

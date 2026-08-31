package mk.ukim.finki.wp.quizko.service.impl;

import mk.ukim.finki.wp.quizko.model.Answer;
import mk.ukim.finki.wp.quizko.model.Question;
import mk.ukim.finki.wp.quizko.model.exceptions.AnswerNotFoundException;
import mk.ukim.finki.wp.quizko.repository.jpa.AnswerRepository;
import mk.ukim.finki.wp.quizko.service.AnswerService;
import mk.ukim.finki.wp.quizko.service.QuestionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnswerServiceImpl implements AnswerService {

    private final AnswerRepository answerRepository;
    private final QuestionService questionService;

    public AnswerServiceImpl(AnswerRepository answerRepository, QuestionService questionService) {
        this.answerRepository = answerRepository;
        this.questionService = questionService;
    }

    @Override
    public List<Answer> findAllByQuestion(Long questionId) {
        Question question = questionService.findById(questionId);
        return answerRepository.findAllByQuestion(question);
    }

    @Override
    public Answer findById(Long id) {
        return answerRepository.findById(id).orElseThrow(() -> new AnswerNotFoundException(id));
    }

    @Override
    public Answer create(String text, boolean correct, Integer points, Long questionId) {
        if (text == null || text.isEmpty() || points == null) {
            throw new IllegalArgumentException();
        }

        Question question = questionService.findById(questionId);
        Answer answer = new Answer(text, correct, points, question);
        return answerRepository.save(answer);
    }

    @Override
    public Answer update(Long id, String text, boolean correct, Integer points) {
        if (text == null || text.isEmpty() || points == null) {
            throw new IllegalArgumentException();
        }

        Answer answer = findById(id);
        answer.setText(text);
        answer.setCorrect(correct);
        answer.setPoints(points);
        return answerRepository.save(answer);
    }

    @Override
    public void delete(Long id) {
        answerRepository.deleteById(id);
    }
}

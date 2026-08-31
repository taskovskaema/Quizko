package mk.ukim.finki.wp.quizko.service.impl;

import mk.ukim.finki.wp.quizko.model.Question;
import mk.ukim.finki.wp.quizko.model.Quiz;
import mk.ukim.finki.wp.quizko.model.exceptions.QuestionNotFoundException;
import mk.ukim.finki.wp.quizko.repository.jpa.QuestionRepository;
import mk.ukim.finki.wp.quizko.service.QuestionService;
import mk.ukim.finki.wp.quizko.service.QuizService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final QuizService quizService;

    public QuestionServiceImpl(QuestionRepository questionRepository, QuizService quizService) {
        this.questionRepository = questionRepository;
        this.quizService = quizService;
    }

    @Override
    public List<Question> findAllByQuiz(Long quizId) {
        Quiz quiz = quizService.findById(quizId);
        return questionRepository.findAllByQuiz(quiz);
    }

    @Override
    public Question findById(Long id) {
        return questionRepository.findById(id).orElseThrow(() -> new QuestionNotFoundException(id));
    }

    @Override
    public Question create(String text, Long quizId) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException();
        }

        Quiz quiz = quizService.findById(quizId);
        Question question = new Question(text, quiz);
        return questionRepository.save(question);
    }

    @Override
    public Question update(Long id, String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException();
        }

        Question question = findById(id);
        question.setText(text);
        return questionRepository.save(question);
    }

    @Override
    public void delete(Long id) {
        questionRepository.deleteById(id);
    }
}

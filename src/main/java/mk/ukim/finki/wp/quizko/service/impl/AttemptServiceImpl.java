package mk.ukim.finki.wp.quizko.service.impl;

import mk.ukim.finki.wp.quizko.model.Answer;
import mk.ukim.finki.wp.quizko.model.Attempt;
import mk.ukim.finki.wp.quizko.model.Question;
import mk.ukim.finki.wp.quizko.model.Quiz;
import mk.ukim.finki.wp.quizko.model.User;
import mk.ukim.finki.wp.quizko.repository.jpa.AnswerRepository;
import mk.ukim.finki.wp.quizko.repository.jpa.AttemptRepository;
import mk.ukim.finki.wp.quizko.repository.jpa.projections.LeaderboardEntry;
import mk.ukim.finki.wp.quizko.service.AttemptService;
import mk.ukim.finki.wp.quizko.service.QuestionService;
import mk.ukim.finki.wp.quizko.service.QuizService;
import mk.ukim.finki.wp.quizko.service.UserService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class AttemptServiceImpl implements AttemptService {

    private final AttemptRepository attemptRepository;
    private final QuizService quizService;
    private final QuestionService questionService;
    private final AnswerRepository answerRepository;
    private final UserService userService;

    public AttemptServiceImpl(AttemptRepository attemptRepository, QuizService quizService,
                              QuestionService questionService, AnswerRepository answerRepository,
                              UserService userService) {
        this.attemptRepository = attemptRepository;
        this.quizService = quizService;
        this.questionService = questionService;
        this.answerRepository = answerRepository;
        this.userService = userService;
    }

    @Override
    public Attempt submit(Long quizId, String username, Map<Long, Long> selectedAnswerIds) {
        Quiz quiz = quizService.findById(quizId);
        User user = (User) userService.loadUserByUsername(username);

        int score = 0;
        List<Question> questions = questionService.findAllByQuiz(quizId);
        for (Question question : questions) {
            Long selectedAnswerId = selectedAnswerIds.get(question.getId());
            if (selectedAnswerId == null) {
                continue;
            }
            Answer selected = answerRepository.findById(selectedAnswerId).orElse(null);
            if (selected != null && selected.isCorrect()
                    && selected.getQuestion().getId().equals(question.getId())) {
                score += selected.getPoints();
            }
        }

        Attempt attempt = new Attempt(score, LocalDateTime.now(), user, quiz);
        return attemptRepository.save(attempt);
    }

    @Override
    public List<Attempt> findAllForUser(String username) {
        User user = (User) userService.loadUserByUsername(username);
        return attemptRepository.findAllByUserOrderByTakenAtDesc(user);
    }

    @Override
    public List<LeaderboardEntry> leaderboard() {
        return attemptRepository.findLeaderboard();
    }
}

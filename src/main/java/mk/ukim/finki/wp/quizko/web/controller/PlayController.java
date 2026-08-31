package mk.ukim.finki.wp.quizko.web.controller;

import mk.ukim.finki.wp.quizko.model.Attempt;
import mk.ukim.finki.wp.quizko.model.Question;
import mk.ukim.finki.wp.quizko.model.Quiz;
import mk.ukim.finki.wp.quizko.service.AnswerService;
import mk.ukim.finki.wp.quizko.service.AttemptService;
import mk.ukim.finki.wp.quizko.service.QuestionService;
import mk.ukim.finki.wp.quizko.service.QuizService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/quizzes")
public class PlayController {

    private final QuizService quizService;
    private final QuestionService questionService;
    private final AnswerService answerService;
    private final AttemptService attemptService;

    public PlayController(QuizService quizService, QuestionService questionService,
                          AnswerService answerService, AttemptService attemptService) {
        this.quizService = quizService;
        this.questionService = questionService;
        this.answerService = answerService;
        this.attemptService = attemptService;
    }

    @GetMapping("/{id}/take")
    public String takeQuizPage(@PathVariable Long id, Model model) {
        Quiz quiz = quizService.findById(id);
        List<Question> questions = questionService.findAllByQuiz(id);

        Map<Long, Object> answersByQuestion = new LinkedHashMap<>();
        for (Question question : questions) {
            answersByQuestion.put(question.getId(), answerService.findAllByQuestion(question.getId()));
        }

        model.addAttribute("quiz", quiz);
        model.addAttribute("questions", questions);
        model.addAttribute("answersByQuestion", answersByQuestion);
        return "take";
    }

    @PostMapping("/{id}/submit")
    public String submitQuiz(@PathVariable Long id,
                             @RequestParam Map<String, String> params,
                             Principal principal,
                             Model model) {
        // Params for selected answers are named "question_{questionId}" -> the selected answer id.
        Map<Long, Long> selectedAnswerIds = new HashMap<>();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            if (entry.getKey().startsWith("question_")) {
                Long questionId = Long.parseLong(entry.getKey().substring("question_".length()));
                Long answerId = Long.parseLong(entry.getValue());
                selectedAnswerIds.put(questionId, answerId);
            }
        }

        Attempt attempt = attemptService.submit(id, principal.getName(), selectedAnswerIds);
        model.addAttribute("attempt", attempt);
        return "result";
    }
}

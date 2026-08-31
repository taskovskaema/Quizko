package mk.ukim.finki.wp.quizko.web.controller;

import mk.ukim.finki.wp.quizko.model.Question;
import mk.ukim.finki.wp.quizko.service.AnswerService;
import mk.ukim.finki.wp.quizko.service.QuestionService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/questions/{questionId}/answers")
public class AnswerController {

    private final AnswerService answerService;
    private final QuestionService questionService;

    public AnswerController(AnswerService answerService, QuestionService questionService) {
        this.answerService = answerService;
        this.questionService = questionService;
    }

    @GetMapping()
    @PreAuthorize("hasRole('ADMIN')")
    public String getAnswersPage(@PathVariable Long questionId, Model model) {
        Question question = questionService.findById(questionId);
        model.addAttribute("question", question);
        model.addAttribute("quizId", question.getQuiz().getId());
        model.addAttribute("answers", answerService.findAllByQuestion(questionId));
        return "answers";
    }

    @GetMapping("/add-form")
    @PreAuthorize("hasRole('ADMIN')")
    public String addAnswerPage(@PathVariable Long questionId, Model model) {
        model.addAttribute("question", questionService.findById(questionId));
        return "answer-form";
    }

    @GetMapping("/edit-form/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String editAnswerPage(@PathVariable Long questionId, @PathVariable Long id, Model model) {
        model.addAttribute("question", questionService.findById(questionId));
        model.addAttribute("answer", answerService.findById(id));
        return "answer-form";
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String saveAnswer(@PathVariable Long questionId,
                             @RequestParam String text,
                             @RequestParam(required = false, defaultValue = "false") boolean correct,
                             @RequestParam Integer points) {
        answerService.create(text, correct, points, questionId);
        return "redirect:/questions/" + questionId + "/answers";
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateAnswer(@PathVariable Long questionId,
                               @PathVariable Long id,
                               @RequestParam String text,
                               @RequestParam(required = false, defaultValue = "false") boolean correct,
                               @RequestParam Integer points) {
        answerService.update(id, text, correct, points);
        return "redirect:/questions/" + questionId + "/answers";
    }

    @PostMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteAnswer(@PathVariable Long questionId, @PathVariable Long id) {
        answerService.delete(id);
        return "redirect:/questions/" + questionId + "/answers";
    }
}

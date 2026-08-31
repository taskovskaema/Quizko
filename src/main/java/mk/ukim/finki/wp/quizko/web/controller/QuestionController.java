package mk.ukim.finki.wp.quizko.web.controller;

import mk.ukim.finki.wp.quizko.service.QuestionService;
import mk.ukim.finki.wp.quizko.service.QuizService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/quizzes/{quizId}/questions")
public class QuestionController {

    private final QuestionService questionService;
    private final QuizService quizService;

    public QuestionController(QuestionService questionService, QuizService quizService) {
        this.questionService = questionService;
        this.quizService = quizService;
    }

    @GetMapping()
    @PreAuthorize("hasRole('ADMIN')")
    public String getQuestionsPage(@PathVariable Long quizId, Model model) {
        model.addAttribute("quiz", quizService.findById(quizId));
        model.addAttribute("questions", questionService.findAllByQuiz(quizId));
        return "questions";
    }

    @GetMapping("/add-form")
    @PreAuthorize("hasRole('ADMIN')")
    public String addQuestionPage(@PathVariable Long quizId, Model model) {
        model.addAttribute("quiz", quizService.findById(quizId));
        return "question-form";
    }

    @GetMapping("/edit-form/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String editQuestionPage(@PathVariable Long quizId, @PathVariable Long id, Model model) {
        model.addAttribute("quiz", quizService.findById(quizId));
        model.addAttribute("question", questionService.findById(id));
        return "question-form";
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String saveQuestion(@PathVariable Long quizId, @RequestParam String text) {
        questionService.create(text, quizId);
        return "redirect:/quizzes/" + quizId + "/questions";
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateQuestion(@PathVariable Long quizId, @PathVariable Long id, @RequestParam String text) {
        questionService.update(id, text);
        return "redirect:/quizzes/" + quizId + "/questions";
    }

    @PostMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteQuestion(@PathVariable Long quizId, @PathVariable Long id) {
        questionService.delete(id);
        return "redirect:/quizzes/" + quizId + "/questions";
    }
}

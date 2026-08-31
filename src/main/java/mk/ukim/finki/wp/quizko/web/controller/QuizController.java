package mk.ukim.finki.wp.quizko.web.controller;

import mk.ukim.finki.wp.quizko.model.Quiz;
import mk.ukim.finki.wp.quizko.model.enums.Difficulty;
import mk.ukim.finki.wp.quizko.service.CategoryService;
import mk.ukim.finki.wp.quizko.service.QuizService;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/quizzes")
public class QuizController {

    private final QuizService quizService;
    private final CategoryService categoryService;

    public QuizController(QuizService quizService, CategoryService categoryService) {
        this.quizService = quizService;
        this.categoryService = categoryService;
    }

    @GetMapping()
    public String getQuizPage(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Difficulty difficulty,
            @RequestParam(required = false) Boolean published,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            Model model
    ) {
        Page<Quiz> quizzes = quizService.find(title, categoryId, difficulty, published, pageNum - 1, pageSize);
        model.addAttribute("page", quizzes);

        model.addAttribute("title", title);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("difficulty", difficulty);
        model.addAttribute("published", published);

        model.addAttribute("categories", categoryService.listCategories());
        model.addAttribute("difficulties", Difficulty.values());

        return "quizzes";
    }

    @PostMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteQuiz(@PathVariable Long id) {
        quizService.delete(id);
        return "redirect:/quizzes";
    }

    @GetMapping("/edit-form/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String editQuizPage(@PathVariable Long id, Model model) {
        model.addAttribute("quiz", quizService.findById(id));
        model.addAttribute("categories", categoryService.listCategories());
        model.addAttribute("difficulties", Difficulty.values());
        return "quiz-form";
    }

    @GetMapping("/add-form")
    @PreAuthorize("hasRole('ADMIN')")
    public String addQuizPage(Model model) {
        model.addAttribute("categories", categoryService.listCategories());
        model.addAttribute("difficulties", Difficulty.values());
        return "quiz-form";
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String saveQuiz(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam Difficulty difficulty,
            @RequestParam Long category,
            Principal principal
    ) {
        quizService.create(title, description, difficulty, category, principal.getName());
        return "redirect:/quizzes";
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateQuiz(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam Difficulty difficulty,
            @RequestParam Long category
    ) {
        quizService.update(id, title, description, difficulty, category);
        return "redirect:/quizzes";
    }

    @PostMapping("/toggle-status/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String toggleQuizStatus(@PathVariable Long id) {
        quizService.togglePublished(id);
        return "redirect:/quizzes";
    }
}

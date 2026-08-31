package mk.ukim.finki.wp.quizko.web.controller;

import mk.ukim.finki.wp.quizko.model.Category;
import mk.ukim.finki.wp.quizko.service.CategoryService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping()
    public String getCategoryPage(
            @RequestParam(required = false) String search,
            Model model
    ) {
        List<Category> categories;
        if (search != null && !search.isEmpty()) {
            categories = categoryService.searchCategories(search);
        } else {
            categories = categoryService.listCategories();
        }

        model.addAttribute("categories", categories);
        return "categories";
    }

    @PostMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteCategory(@PathVariable Long id) {
        categoryService.delete(id);
        return "redirect:/categories";
    }

    @GetMapping("/edit-form/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String editCategoryPage(@PathVariable Long id, Model model) {
        model.addAttribute("category", categoryService.findById(id));
        return "category-form";
    }

    @GetMapping("/add-form")
    @PreAuthorize("hasRole('ADMIN')")
    public String addCategoryPage(Model model) {
        return "category-form";
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String saveCategory(
            @RequestParam String name,
            @RequestParam String description
    ) {
        categoryService.create(name, description);
        return "redirect:/categories";
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateCategory(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam String description
    ) {
        categoryService.update(id, name, description);
        return "redirect:/categories";
    }
}

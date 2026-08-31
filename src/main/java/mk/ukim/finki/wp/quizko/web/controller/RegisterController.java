package mk.ukim.finki.wp.quizko.web.controller;

import lombok.AllArgsConstructor;
import mk.ukim.finki.wp.quizko.model.enums.Role;
import mk.ukim.finki.wp.quizko.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/register")
@AllArgsConstructor
public class RegisterController {

    private final UserService userService;

    @GetMapping
    public String getRegisterPage(Model model) {
        return "register";
    }

    @PostMapping
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String repeatPassword,
                           Model model) {
        try {
            // Self-registration always creates a regular user - only admins created via DataHolder get ROLE_ADMIN.
            this.userService.register(username, password, repeatPassword, Role.ROLE_USER);
            return "redirect:/login";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }
}

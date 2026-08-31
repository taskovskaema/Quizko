package mk.ukim.finki.wp.quizko.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Only the GET mapping lives here - the POST to /login is intercepted and
 * handled by Spring Security's own filter chain (see WebSecurityConfig).
 */
@Controller
@RequestMapping("/login")
public class LoginController {

    @GetMapping
    public String getLoginPage(Model model) {
        return "login";
    }
}

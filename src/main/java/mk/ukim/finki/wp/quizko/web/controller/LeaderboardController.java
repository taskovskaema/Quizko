package mk.ukim.finki.wp.quizko.web.controller;

import mk.ukim.finki.wp.quizko.service.AttemptService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class LeaderboardController {

    private final AttemptService attemptService;

    public LeaderboardController(AttemptService attemptService) {
        this.attemptService = attemptService;
    }

    @GetMapping("/leaderboard")
    public String getLeaderboardPage(Model model) {
        model.addAttribute("entries", attemptService.leaderboard());
        return "leaderboard";
    }

    @GetMapping("/my-attempts")
    public String getMyAttemptsPage(Principal principal, Model model) {
        model.addAttribute("attempts", attemptService.findAllForUser(principal.getName()));
        return "my-attempts";
    }
}

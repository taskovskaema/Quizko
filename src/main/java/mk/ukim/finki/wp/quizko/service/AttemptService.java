package mk.ukim.finki.wp.quizko.service;

import mk.ukim.finki.wp.quizko.model.Attempt;
import mk.ukim.finki.wp.quizko.repository.jpa.projections.LeaderboardEntry;

import java.util.List;
import java.util.Map;

public interface AttemptService {
    Attempt submit(Long quizId, String username, Map<Long, Long> selectedAnswerIds);

    List<Attempt> findAllForUser(String username);

    List<LeaderboardEntry> leaderboard();
}

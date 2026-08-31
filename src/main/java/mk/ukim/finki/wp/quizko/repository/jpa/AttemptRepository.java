package mk.ukim.finki.wp.quizko.repository.jpa;

import mk.ukim.finki.wp.quizko.model.Attempt;
import mk.ukim.finki.wp.quizko.model.User;
import mk.ukim.finki.wp.quizko.repository.jpa.projections.LeaderboardEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttemptRepository extends JpaRepository<Attempt, Long> {

    List<Attempt> findAllByUserOrderByTakenAtDesc(User user);

    @Query("SELECT a.user.username AS username, SUM(a.score) AS totalScore, COUNT(a) AS attemptsCount " +
            "FROM Attempt a GROUP BY a.user.username ORDER BY SUM(a.score) DESC")
    List<LeaderboardEntry> findLeaderboard();
}

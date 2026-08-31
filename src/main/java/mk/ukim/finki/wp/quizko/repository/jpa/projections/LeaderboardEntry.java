package mk.ukim.finki.wp.quizko.repository.jpa.projections;

public interface LeaderboardEntry {
    String getUsername();

    Long getTotalScore();

    Long getAttemptsCount();
}

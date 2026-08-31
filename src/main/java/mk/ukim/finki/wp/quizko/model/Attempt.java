package mk.ukim.finki.wp.quizko.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Attempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer score;
    private LocalDateTime takenAt;

    @ManyToOne
    private User user;

    @ManyToOne
    private Quiz quiz;

    public Attempt(Integer score, LocalDateTime takenAt, User user, Quiz quiz) {
        this.score = score;
        this.takenAt = takenAt;
        this.user = user;
        this.quiz = quiz;
    }
}

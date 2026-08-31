package mk.ukim.finki.wp.quizko.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String text;
    private boolean correct;
    private Integer points;

    @ManyToOne
    private Question question;

    public Answer(String text, boolean correct, Integer points, Question question) {
        this.text = text;
        this.correct = correct;
        this.points = points;
        this.question = question;
    }
}

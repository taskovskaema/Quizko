package mk.ukim.finki.wp.quizko.repository.jpa;

import mk.ukim.finki.wp.quizko.model.Answer;
import mk.ukim.finki.wp.quizko.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {
    List<Answer> findAllByQuestion(Question question);
}

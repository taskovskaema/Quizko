package mk.ukim.finki.wp.quizko.repository.jpa;

import mk.ukim.finki.wp.quizko.model.Quiz;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizRepository extends JpaSpecificationRepository<Quiz, Long> {
}

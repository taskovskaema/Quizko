package mk.ukim.finki.wp.quizko.model.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class QuizNotFoundException extends RuntimeException {

    public QuizNotFoundException(Long quizId) {
        super(String.format("Quiz with id %d does not exist.", quizId));
    }
}

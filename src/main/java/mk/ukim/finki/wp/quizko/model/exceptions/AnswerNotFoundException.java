package mk.ukim.finki.wp.quizko.model.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class AnswerNotFoundException extends RuntimeException {

    public AnswerNotFoundException(Long answerId) {
        super(String.format("Answer with id %d does not exist.", answerId));
    }
}

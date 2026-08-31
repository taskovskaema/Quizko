package mk.ukim.finki.wp.quizko.service;

import mk.ukim.finki.wp.quizko.model.User;
import mk.ukim.finki.wp.quizko.model.enums.Role;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    User register(String username, String password, String repeatPassword, Role role);
}

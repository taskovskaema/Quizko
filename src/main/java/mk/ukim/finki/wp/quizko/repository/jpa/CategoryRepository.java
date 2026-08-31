package mk.ukim.finki.wp.quizko.repository.jpa;

import mk.ukim.finki.wp.quizko.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findAllByNameContainsIgnoreCaseOrDescriptionLikeIgnoreCase(String name, String description);
}

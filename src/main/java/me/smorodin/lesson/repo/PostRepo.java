package me.smorodin.lesson.repo;

import me.smorodin.lesson.entity.Post;
import org.springframework.data.repository.CrudRepository;

public interface PostRepo extends CrudRepository<Post, Long> {
}

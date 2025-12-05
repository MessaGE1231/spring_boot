package me.smorodin.lesson.controller;

import me.smorodin.lesson.entity.Post;
import me.smorodin.lesson.pojo.PostBody;
import me.smorodin.lesson.repo.PostRepo;
import me.smorodin.lesson.repo.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PostController {
    private final UserRepository userRepository;
    private final PostRepo postRepo;

    public PostController(UserRepository userRepository, PostRepo postRepo) {
        this.userRepository = userRepository;
        this.postRepo = postRepo;
    }

    @PostMapping("post/create")
    public ResponseEntity<Post> createPost(@RequestBody PostBody postBody) {
        Post post = new Post();
        post.setName(postBody.getName());
        postRepo.save(post);
        return ResponseEntity.ok(post);
    }

}

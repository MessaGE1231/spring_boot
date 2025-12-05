package me.smorodin.lesson.controller;

import me.smorodin.lesson.entity.User;
import me.smorodin.lesson.pojo.UserBody;
import me.smorodin.lesson.repo.PostRepo;
import me.smorodin.lesson.repo.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    private final UserRepository repository;
    private final PostRepo postRepo;

    public UserController(UserRepository repository, PostRepo postRepo) {
        this.repository = repository;
        this.postRepo = postRepo;
    }
    @CrossOrigin
    @GetMapping("fetch")
    public ResponseEntity<Iterable<User>> getUsers() {
        return ResponseEntity.ok(repository.findAll());
    }

    @CrossOrigin
    @PostMapping("add")
    public ResponseEntity<User> add(@RequestBody UserBody userBody) {
        User user = new User();
        user.setName(userBody.getName());
        user.setNum(userBody.getNum());
        user.setAdress(userBody.getAdress());

        repository.save(user);
        return ResponseEntity.ok(user);
    }



//    @PostMapping("user/addpost/{id}/{post}")
//    public ResponseEntity<String> add(@PathVariable("id") Long id, @PathVariable("post") Long postId) {
//        Optional<User> userOptional = repository.findById(id);
//        if (userOptional.isEmpty()) {
//            return ResponseEntity.badRequest().body("No user found");
//        }
//        User user = userOptional.get();
//        Optional<Post> postOptional = postRepo.findById(postId);
//        if (postOptional.isEmpty()) {
//            return ResponseEntity.badRequest().body("No post found");
//        }
//        Post post = postOptional.get();
//
//        user.getPosts().add(post);
//        repository.save(user);
//        return ResponseEntity.ok("Post added.");
//    }
}

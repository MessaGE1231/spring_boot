package me.smorodin.lesson.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity(name = "user_data")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private int numberPhone;
    private String adress;

    @ManyToMany(cascade = CascadeType.ALL)
    private List<Post> posts = new ArrayList<>();

    public List<Post> getPosts() {
        return posts;
    }

    public void setPosts(List<Post> posts) {
        this.posts = posts;
    }


    public int getNum() {
        return numberPhone;
    }


    public String getAdress() {return adress;}

    public void setAdress(String adress) {this.adress = adress;}


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setNum(int num) {
        this.numberPhone = num;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}

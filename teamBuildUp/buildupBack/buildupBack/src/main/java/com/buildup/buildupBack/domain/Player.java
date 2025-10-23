package com.buildup.buildupBack.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.util.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "player_id")
    private Long id;

    private String password;
    private Integer age;
    
    @Enumerated(EnumType.STRING)
    private Gender gender;
    
    private Integer goal;
    private Integer assist;

    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PlayerOf> teams = new ArrayList<>();
    
    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL)
    private List<Record> records = new ArrayList<>();
    
    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL)
    private List<Video> videos = new ArrayList<>();

    private Player(Long id, String password, Integer age, Gender gender) {
        this.id = id;
        this.password = password;
        this.age = age;
        this.gender = gender;
        this.goal = 0;
        this.assist = 0;
    }

    public static Player createPlayer(Long id, String password, Integer age, Gender gender) {
        return new Player(id, password, age, gender);
    }

    public void joinTeam(PlayerOf playerOf) {
        teams.add(playerOf);
        playerOf.setPlayer(this);
    }

    public void leaveTeam(PlayerOf playerOf) {
        teams.remove(playerOf);
    }
    
    public void addGoal() {
        this.goal += 1;
    }
    
    public void addAssist() {
        this.assist += 1;
    }
    
    public void addVideo(Video video) {
        videos.add(video);
    }
}
package com.buildup.buildupBack.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    private String name;
    private LocalDateTime date;
    
    @Enumerated(EnumType.STRING)
    private MatchResult result;
    
    private String score;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id")
    private Team team;
    
    @OneToMany(mappedBy = "match", cascade = CascadeType.ALL)
    private List<Record> records = new ArrayList<>();
    
    @OneToMany(mappedBy = "match", cascade = CascadeType.ALL)
    private List<Video> videos = new ArrayList<>();

    private Match(String name, LocalDateTime date, Team team) {
        this.name = name;
        this.date = date;
        this.team = team;
        team.addMatch(this);
    }

    public static Match createMatch(String name, LocalDateTime date, Team team) {
        return new Match(name, date, team);
    }

    public void setResult(MatchResult result, String score) {
        this.result = result;
        this.score = score;
        
        if (result == MatchResult.WIN) {
            team.increaseWin();
        } else if (result == MatchResult.LOSE) {
            team.increaseLose();
        }
    }
    
    public void addRecord(Record record) {
        records.add(record);
    }
    
    public void addVideo(Video video) {
        videos.add(video);
    }
}

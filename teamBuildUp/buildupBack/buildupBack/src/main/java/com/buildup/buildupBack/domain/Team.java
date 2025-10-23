package com.buildup.buildupBack.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.util.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "team_id")
    private Long id;

    private String name;
    
    @Enumerated(EnumType.STRING)
    private Region region;
    
    private Integer win;
    private Integer lose;
    private String logo;

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PlayerOf> players = new ArrayList<>();

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL)
    private List<Match> matches = new ArrayList<>();

    private Team(String name, Region region) {
        this.name = name;
        this.region = region;
        this.win = 0;
        this.lose = 0;
    }

    public static Team createTeam(String name, Region region) {
        return new Team(name, region);
    }

    public static Team updateTeam(Team team, String name, Region region, String logo) {
        if(name != null) team.name = name;
        if(region != null) team.region = region;
        if(logo != null) team.logo = logo;
        return team;
    }

    public void addPlayer(PlayerOf playerOf) {
        players.add(playerOf);  
        playerOf.setTeam(this);
    }

    public void removePlayer(PlayerOf playerOf) {
        players.remove(playerOf);
    }
    
    public void addMatch(Match match) {
        matches.add(match);
    }
    
    public void increaseWin() {
        this.win += 1;
    }
    
    public void increaseLose() {
        this.lose += 1;
    }
}

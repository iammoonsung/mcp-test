package com.buildup.buildupBack.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Getter @Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PlayerOf {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "player_of_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id")
    private Team team;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id")
    private Player player;
    
    private LocalDate joinDate;

    public static PlayerOf createPlayerOf(Team team, Player player) {
        PlayerOf playerOf = new PlayerOf();
        playerOf.setTeam(team);
        playerOf.setPlayer(player);
        playerOf.setJoinDate(LocalDate.now());
        
        team.addPlayer(playerOf);
        player.joinTeam(playerOf);
        
        return playerOf;
    }
}

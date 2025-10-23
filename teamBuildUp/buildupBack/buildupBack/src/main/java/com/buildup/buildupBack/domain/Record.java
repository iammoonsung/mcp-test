package com.buildup.buildupBack.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Record {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "record_id")
    private Long id;
    
    @Enumerated(EnumType.STRING)
    private RecordType type;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "match_id")
    private Match match;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id")
    private Player player;

    private Record(RecordType type, Match match, Player player) {
        this.type = type;
        this.match = match;
        this.player = player;
        
        match.addRecord(this);
        
        if (type == RecordType.GOAL) {
            player.addGoal();
        } else if (type == RecordType.ASSIST) {
            player.addAssist();
        }
    }

    public static Record createRecord(RecordType type, Match match, Player player) {
        return new Record(type, match, player);
    }
}
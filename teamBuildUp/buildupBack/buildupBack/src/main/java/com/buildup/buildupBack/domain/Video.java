package com.buildup.buildupBack.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "video_id")
    private Long id;
    
    @Enumerated(EnumType.STRING)
    private VideoType type;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "match_id")
    private Match match;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id")
    private Player player;
    
    private LocalDateTime date;

    private Video(VideoType type, Match match, Player player) {
        this.type = type;
        this.match = match;
        this.player = player;
        this.date = LocalDateTime.now();
        
        match.addVideo(this);
        
        if (player != null) {
            player.addVideo(this);
        }
    }

    public static Video createMatchVideo(Match match) {
        return new Video(VideoType.MATCH, match, null);
    }
    
    public static Video createAiVideo(Match match, Player player) {
        return new Video(VideoType.AI, match, player);
    }
}

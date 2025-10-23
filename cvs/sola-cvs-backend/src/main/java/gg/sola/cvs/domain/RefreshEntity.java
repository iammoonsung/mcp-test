package gg.sola.cvs.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Getter;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.index.Indexed;

@Getter
@RedisHash(value = "refreshToken", timeToLive = 60*60*24*3)
public class RefreshEntity {

    @Id
    private Long id;

    @Indexed
    private String refresh;

    private String username;
    private String expiration;

    //public RefreshEntity(){}// proxy객체로 인해 public/protected 메소드가 존재해야함

//    private RefreshEntity(String username, String refresh, String expiration){
//        this.username = username;
//        this.refresh = refresh;
//        this.expiration = expiration;
//    }

    //for test
    @Builder
    public RefreshEntity(String username, String refresh, String expiration){
        this.username = username;
        this.refresh = refresh;
        this.expiration = expiration;
    }
}

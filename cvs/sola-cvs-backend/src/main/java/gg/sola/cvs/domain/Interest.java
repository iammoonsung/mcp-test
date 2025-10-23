package gg.sola.cvs.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
public class Interest {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "interest_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tag_id")
    private Tag tag;

    public Interest(){}// proxy객체로 인해 public/protected 메소드가 존재해야함

    private Interest(Member member, Tag tag){
        this.member = member;
        this.tag = tag;
    }
    public static Interest createInterest(Member member, Tag tag) {
        return new Interest(member, tag);
    }

    //private char noticeYN;
}

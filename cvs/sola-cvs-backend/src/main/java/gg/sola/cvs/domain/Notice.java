package gg.sola.cvs.domain;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Getter
public class Notice {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "notice_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    private String noticeDTTM;
    private String noticeReleaseWeek;
    private char isChecked;

}

package gg.sola.cvs.domain;

import jakarta.persistence.*;
import lombok.Getter;

import java.util.List;

@Entity
@Getter
public class Member {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "member_id")
    private Long id;

    private String username;

    @OneToMany(mappedBy = "member", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Interest> interests;

    private String password;

    private int passwordErrorCount;

    private String phoneNumber;

    private String gender;

    private String role;

    public Member(){}// proxy객체로 인해 public/protected 메소드가 존재해야함

    private Member(String username, String password, String phoneNumber, String gender, String role){//static  패턴
        this.username = username;
        this.password = password;
        this.passwordErrorCount = 0;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
        this.role = role;
    }
    public static Member createMember(String name, String password, String phoneNumber, String gender, String role) {
        return new Member(name, password, phoneNumber, gender, role);
    }

    public void addInterest(Interest interest) { interests.add(interest); }

    public void removeInterest(Interest interest) {interests.remove(interest); }


//    @OneToMany(mappedBy = "member", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
//    private List<Interest> interests = new ArrayList<>();

//    public void addInterest(Interest interest) {
//        interests.add(interest);
//    }
}

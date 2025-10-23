package gg.sola.cvs.dto.response;

import gg.sola.cvs.domain.Interest;
import gg.sola.cvs.domain.Member;
import gg.sola.cvs.domain.ProductTag;
import gg.sola.cvs.domain.Tag;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;

@Data
public class FindMemberResponse {
    private Long id;
    private String username;
    private Map<String, List<String>> interestTagInfos;
    private String phoneNumber;
    private String gender;
    private String role;

    @Builder
    public FindMemberResponse(Member member) {
        this.id = member.getId();
        this.username = member.getUsername();

        Map<String, List<String>> interestTagInfos = new HashMap<String, List<String>>();
        for(Interest interest : member.getInterests()){
            System.out.println("interest id == " + interest.getId() + "tag id == " + interest.getTag().getId());
            Tag tag = interest.getTag();
            interestTagInfos.computeIfAbsent(tag.getTagField(), k -> new ArrayList<>()).add(tag.getTagValue());
        }
        this.interestTagInfos = interestTagInfos;

        this.phoneNumber = member.getPhoneNumber();
        this.gender = member.getGender();
        this.role = member.getRole();
    }
}
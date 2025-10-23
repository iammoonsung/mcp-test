package gg.sola.cvs.dto.response;

import gg.sola.cvs.domain.Member;
import gg.sola.cvs.domain.Product;
import gg.sola.cvs.domain.ProductTag;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
public class FindInterestMemberResponse {
    private Long memberId;
    private String username;

    @Builder
    public FindInterestMemberResponse(Member member) {

        this.memberId = member.getId();
        this.username = member.getUsername();
    }
}

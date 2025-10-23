package gg.sola.cvs.dto.response;

import gg.sola.cvs.domain.Interest;
import gg.sola.cvs.domain.Member;
import gg.sola.cvs.domain.Tag;
import lombok.Builder;
import lombok.Data;

@Data
public class FindInterestOfMemberResponse {
    private Long interestId;
    private String tagField;
    private String tagValue;

    @Builder
    public FindInterestOfMemberResponse(Interest interest) {

        this.interestId = interest.getId();

        Tag tag = interest.getTag();
        this.tagField = tag.getTagField();
        this.tagValue = tag.getTagValue();
    }
}

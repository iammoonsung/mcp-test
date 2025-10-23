package gg.sola.cvs.dto.response;

import gg.sola.cvs.domain.Tag;
import lombok.Builder;

public class GetTagOfProductResponse {private Long tagId;
    private String tagField;
    private String tagValue;

    @Builder
    public GetTagOfProductResponse(Tag tag) {
        this.tagId = tag.getId();
        this.tagField = tag.getTagField();
        this.tagValue = tag.getTagValue();
    }
}

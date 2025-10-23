package gg.sola.cvs.dto.response;

import gg.sola.cvs.domain.Product;
import gg.sola.cvs.domain.ProductTag;
import gg.sola.cvs.domain.Tag;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
public class FindTagResponse {
    private Long tagId;
    private String tagField;
    private String tagValue;

    @Builder
    public FindTagResponse(Tag tag) {
        this.tagId = tag.getId();
        this.tagField = tag.getTagField();
        this.tagValue = tag.getTagValue();
    }
}

package gg.sola.cvs.dto.request;

import gg.sola.cvs.dto.FindType;
import lombok.Builder;
import lombok.Data;

@Data
public class FindTagRequest {
    private FindType findType;
    private Long tagId;
    private String tagField;
    private String tagValue;

    @Builder
    public FindTagRequest(FindType findType, Long tagId, String tagField, String tagValue) {
        this.findType = findType;
        this.tagId = tagId;
        this.tagField = tagField;
        this.tagValue = tagValue;
    }
}

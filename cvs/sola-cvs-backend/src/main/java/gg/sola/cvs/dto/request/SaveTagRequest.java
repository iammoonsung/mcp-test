package gg.sola.cvs.dto.request;

import gg.sola.cvs.domain.Tag;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SaveTagRequest {

    private String tagField;
    private String tagValue;

    @Builder
    public SaveTagRequest(String tagField, String tagValue) {
        this.tagField = tagField;
        this.tagValue = tagValue;
    }
    public Tag makeTagEntity() {
        return Tag.createTag(
                this.tagField,
                this.tagValue
        );
    }
}

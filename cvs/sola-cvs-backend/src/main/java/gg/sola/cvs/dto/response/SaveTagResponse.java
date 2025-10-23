package gg.sola.cvs.dto.response;

import gg.sola.cvs.domain.Tag;
import lombok.Builder;
import lombok.Data;

@Data
public class SaveTagResponse {
    private Long tagId;

//    public SaveTagResponse(Long tagId) {
//        this.tagId = tagId;
//    }

    @Builder
    public SaveTagResponse(Long tagId) {
        this.tagId = tagId;
    }
}

package gg.sola.cvs.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
public class UpdateTagResponse {
    private Long tagId;

//    public SaveTagResponse(Long tagId) {
//        this.tagId = tagId;
//    }

    @Builder
    public UpdateTagResponse(Long tagId) {
        this.tagId = tagId;
    }
}

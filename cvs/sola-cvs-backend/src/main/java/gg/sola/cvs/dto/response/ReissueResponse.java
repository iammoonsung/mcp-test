package gg.sola.cvs.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
public class ReissueResponse {
    String newAccess;
    String newRefresh;
    String errorMessage;

    @Builder
    public ReissueResponse(String newAccess, String newRefresh, String errorMessage) {
        this.newAccess = newAccess;
        this.newRefresh = newRefresh;
        this.errorMessage = errorMessage;
    }
}

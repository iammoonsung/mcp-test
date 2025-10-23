package gg.sola.cvs.dto.response;

import lombok.Data;

@Data
public class IsInterestResponse {
    boolean isInterest;

    public IsInterestResponse(boolean isInterest) {
        this.isInterest = isInterest;
    }
}

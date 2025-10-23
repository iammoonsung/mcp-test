package gg.sola.cvs.dto.response;

import lombok.Data;

@Data
public class SaveInterestResponse {
    Long interestId;

    public SaveInterestResponse(Long interestId) {
        this.interestId = interestId;
    }
}

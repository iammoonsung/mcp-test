package gg.sola.cvs.dto.response;

import lombok.Data;

@Data
public class CreateMemberResponse {
    Long memberId;

    public CreateMemberResponse(Long memberId) {
        this.memberId = memberId;
    }
}

package gg.sola.cvs.dto.request;

import gg.sola.cvs.domain.Product;
import lombok.Data;

@Data
public class FindInterestMemberRequest {
    private Long id;
    private String tagField;
    private String tagValue;
}

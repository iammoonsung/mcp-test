package gg.sola.cvs.dto.request;

import gg.sola.cvs.domain.Product;
import gg.sola.cvs.dto.FindType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class FindProductRequest {
    //TODO validation은 어디서?
    private FindType findType;
    private Long productId;
    private String startWeek;
    private String endWeek;
    private Long tagId;

    @Builder
    public FindProductRequest(FindType findType, Long productId, Long tagId, String startWeek, String endWeek) {
        this.findType = findType;
        this.productId = productId;
        this.tagId = tagId;
        this.startWeek = startWeek;
        this.endWeek = endWeek;
    }
}


package gg.sola.cvs.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
public class UpdateProductResponse {
    Long productId;


    @Builder
    public UpdateProductResponse(Long productId) {
        this.productId = productId;
    }
}
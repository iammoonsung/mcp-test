package gg.sola.cvs.dto.request;

import gg.sola.cvs.domain.Product;
import gg.sola.cvs.dto.response.SaveProductResponse;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class SaveProductRequest {
    private String name;
    private String releaseWeek;
    private LocalDate releaseDttm;
    private String url;
    private String picture;
    private int price;
    private String detail;
    private String propertyDetail;
    private String category1;
    private String category2;
    private String category3;
    private String storeBrand;

    @Builder
    public SaveProductRequest(String name, String releaseWeek, LocalDate releaseDttm, String url, String picture, int price, String detail, String propertyDetail, String category1, String category2, String category3, String storeBrand) {
        this.name = name;
        this.releaseWeek = releaseWeek;
        this.releaseDttm = releaseDttm;
        this.url = url;
        this.picture = picture;
        this.price = price;
        this.detail = detail;
        this.propertyDetail = propertyDetail;
        this.category1 = category1;
        this.category2 = category2;
        this.category3 = category3;
        this.storeBrand = storeBrand;
    }

    public Product makeProductEntity() {
        return Product.createProduct (
                this.name,
                this.releaseWeek,
                this.releaseDttm,
                this.url,
                this.picture,
                this.price,
                this.detail,
                this.propertyDetail
        );
    }

}

package gg.sola.cvs.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor (access = AccessLevel.PROTECTED)
public class ProductTag {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_tag_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    @JsonIgnore
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tag_id")
    @JsonIgnore
    private Tag tag;

    private ProductTag(Product product, Tag tag){
        this.tag = tag;
    }
    //==생성 메서드==//
    public static ProductTag createProductTag(Tag tag) {
        ProductTag productTag = new ProductTag();
        productTag.setTag(tag);

        return productTag;
    }


    //==비즈니스 로직==//


    //==조회 로직==//

    /**
     * 주문상품 전체 가격 조회
     */
}

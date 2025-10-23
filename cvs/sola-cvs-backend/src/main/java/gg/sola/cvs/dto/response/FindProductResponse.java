package gg.sola.cvs.dto.response;

import gg.sola.cvs.domain.Product;
import gg.sola.cvs.domain.ProductTag;
import gg.sola.cvs.domain.Tag;
import lombok.Builder;
import lombok.Data;

import java.util.*;

@Data
public class FindProductResponse {
    private Long productId;
    private Map<String, List<String>> tagInfos;
    private String name;
    private String releaseWeek;
    private String picture;
    private int price;

    @Builder
    public FindProductResponse(Product product) {
        this.productId = product.getId();
        Map<String, List<String>> tagInfos = new HashMap<String, List<String>>();
        for(ProductTag productTag : product.getProductTags()){
            System.out.println("productTag id == " + productTag.getId() + "tag id == " + productTag.getTag().getId());
            Tag tag = productTag.getTag();
            tagInfos.computeIfAbsent(tag.getTagField(), k -> new ArrayList<>()).add(tag.getTagValue());
        }
        this.tagInfos = tagInfos;
        this.name = product.getName();
        this.releaseWeek = product.getReleaseWeek();
        this.picture = product.getPicture();
        this.price = product.getPrice();
    }
}

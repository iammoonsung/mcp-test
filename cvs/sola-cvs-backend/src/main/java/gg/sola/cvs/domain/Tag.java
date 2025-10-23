package gg.sola.cvs.domain;

import jakarta.persistence.*;
import lombok.Generated;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
public class Tag {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tag_id")
    private Long id;

//    @OneToMany(fetch = FetchType.LAZY)
//    private List<ProductTag> productTags = new ArrayList<>();

    private String tagField;
    private String tagValue;

    private void setTagField(String tagField) {
        this.tagField = tagField;
    }

    private void setTagValue(String tagValue) {
        this.tagValue = tagValue;
    }

    public Tag(){}// proxy객체로 인해 public/protected 메소드가 존재해야함

    private Tag(String tagField, String tagValue){
        this.tagField = tagField;
        this.tagValue = tagValue;
    }
    public static Tag createTag(String tagField, String tagValue) {
        return new Tag(tagField, tagValue);
    }

    public void updateTagField(String tagField) {
        this.setTagField(tagField);
    }
    public void updateTagValue(String tagValue) {
        this.setTagValue(tagValue);
    }
//    public void addProductTag(ProductTag productTag) {
//        productTags.add(productTag);
//    }
}

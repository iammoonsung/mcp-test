package gg.sola.cvs.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long id;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<ProductTag> productTags = new ArrayList<>();

    private String name;

    private String releaseWeek;

    private LocalDate releaseDate;

    private String url;
    private String picture;
    private Integer price;
    private String detail;
    private String propertyDetail;


    private void setName(String name) {
        this.name = name;
    }

    private void setReleaseWeek(String releaseWeek) {
        this.releaseWeek = releaseWeek;
    }

    private void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    private void setUrl(String url) {
        this.url = url;
    }

    private void setPicture(String picture) {
        this.picture = picture;
    }

    private void setPrice(Integer price) {
        this.price = price;
    }

    private void setDetail(String detail) {
        this.detail = detail;
    }

    private void setPropertyDetail(String propertyDetail) {
        this.propertyDetail = propertyDetail;
    }


    //for test
    private Product(String name, Integer price, String releaseWeek){
        this.name = name;
        this.price = price;
        this.releaseWeek = releaseWeek;
    }
    private Product(String name, String releaseWeek, LocalDate releaseDate, String url, String picture, Integer price, String detail, String propertyDetail){
        this.name = name;
        this.releaseWeek = releaseWeek;
        this.releaseDate = releaseDate;
        this.url = url;
        this.picture = picture;
        this.price = price;
        this.detail = detail;
        this.propertyDetail = propertyDetail;
    }

    //for test
    public static Product createProduct(String name, Integer price, String releaseWeek){
        return new Product(name, price, releaseWeek);
    }

    public static Product createProduct(String name, String releaseWeek, LocalDate releaseDate, String url, String picture, Integer price, String detail, String propertyDetail) {
        return new Product(name, releaseWeek, releaseDate, url, picture, price, detail, propertyDetail);
    }

    public void addProductTag(ProductTag productTag) {
        productTags.add(productTag);
        productTag.setProduct(this);
    }

    public void removeProductTag(ProductTag productTag) {
        productTags.remove(productTag);
    }

    public void update(String name, String releaseWeek, LocalDate releaseDate, String url, String picture, Integer price, String detail, String propertyDetail) {
        if(name != null) this.setName(name);
        if(releaseWeek != null) this.setReleaseWeek(releaseWeek);
        if(releaseDate != null) this.setReleaseDate(releaseDate);
        if(url != null) this.setUrl(url);
        if(picture != null) this.setPicture(picture);
        if(price != null) this.setPrice(price);
        if(detail != null) this.setDetail(detail);
        if(propertyDetail != null) this.setPropertyDetail(propertyDetail);
    }
}

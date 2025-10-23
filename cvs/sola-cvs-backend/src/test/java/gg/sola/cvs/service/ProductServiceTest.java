package gg.sola.cvs.service;

import gg.sola.cvs.domain.Product;
import gg.sola.cvs.domain.Tag;
import gg.sola.cvs.dto.request.FindProductRequest;
import gg.sola.cvs.dto.request.SaveProductRequest;
import gg.sola.cvs.dto.response.FindProductResponse;
import gg.sola.cvs.dto.response.SaveProductResponse;
import jakarta.persistence.EntityManager;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

import static gg.sola.cvs.domain.Product.createProduct;
import static gg.sola.cvs.domain.Tag.createTag;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class ProductServiceTest {

    @Autowired EntityManager em;

    @Autowired ProductService productService;
    @Autowired TagService tagService;

    @Autowired
    ProductJpaRepository productJpaRepository;

    @Test
    public void 신상품한개등록() throws Exception {
        //given
        Tag tag1 = createTag("category1", "식품");
        Tag tag2 = createTag("storeBrand", "gs");


        List<Tag> tagList = new ArrayList<>();
        tagList.add(tag1);
        tagList.add(tag2);

        tagService.saveManyTags(tagList);

        SaveProductRequest saveProductRequest = SaveProductRequest.builder()
                .name("테스트상품1")
                .price(10000)
                .releaseWeek("2024101")
                .category1("식품")
                .storeBrand("gs")
                .build();



        //when
        SaveProductResponse saveProductResponse = productService.saveProduct(saveProductRequest);

        //then
        Product getProduct = productJpaRepository.findOne(saveProductResponse.getProductId());

        assertEquals(saveProductRequest.getName(), getProduct.getName(), "상품이 정상적으로 저장되었다.");
    }

    /*
    @Test
    public void 신상품여러개등록조회() throws Exception {
    }
     */
    @Test
    public void 출시주간으로상품조회() throws Exception {
        //given
        //[TODO] releaseWeek 구조 재설정

        SaveProductRequest saveProductRequest1 = SaveProductRequest.builder()
                .name("테스트상품1")
                .price(10000)
                .releaseWeek("2024023")
                .build();

        SaveProductRequest saveProductRequest2 = SaveProductRequest.builder()
                .name("테스트상품2")
                .price(10000)
                .releaseWeek("2024031")
                .build();

        SaveProductRequest saveProductRequest3 = SaveProductRequest.builder()
                .name("테스트상품3")
                .price(10000)
                .releaseWeek("2024021")
                .build();

        //when
        List<SaveProductRequest> SaveProductRequestList = new ArrayList<>();
        SaveProductRequestList.add(saveProductRequest1);
        SaveProductRequestList.add(saveProductRequest2);
        SaveProductRequestList.add(saveProductRequest3);

        List<SaveProductResponse> saveProductResponseList = productService.saveManyProduct(SaveProductRequestList);

        //then  TODO 마무리 지어야함
        List<FindProductResponse> findList = productService.findProductsByReleaseWeek("2024021","2024024");
        List<String> productNameList = new ArrayList<>();
        findList.forEach(
                dto -> productNameList.add(dto.getName())
        );
        assertThat(productNameList).contains("테스트상품1");
        assertThat(productNameList).contains("테스트상품3");
    }

    @Test
    public void 태그로상품조회() throws Exception {
        //given
        Tag tag1 = createTag("storeBrand", "gs");
        Tag tag2 = createTag("storeBrand", "cu");

        Long tagId1 = tagService.saveOneTag(tag1);
        Long tagId2 = tagService.saveOneTag(tag2);

        SaveProductRequest saveProductRequest1 = SaveProductRequest.builder()
                .name("테스트상품1")
                .price(10000)
                .releaseWeek("2024023")
                .storeBrand("gs")
                .build();

        SaveProductRequest saveProductRequest2 = SaveProductRequest.builder()
                .name("테스트상품2")
                .price(20000)
                .releaseWeek("2024031")
                .storeBrand("cu")
                .build();

        SaveProductRequest saveProductRequest3 = SaveProductRequest.builder()
                .name("테스트상품3")
                .price(30000)
                .releaseWeek("2024021")
                .storeBrand("gs")
                .build();


        productService.saveProduct(saveProductRequest1);
        productService.saveProduct(saveProductRequest2);
        productService.saveProduct(saveProductRequest3);

        saveProductRequest1.get


        FindProductRequest findProductRequest1 = FindProductRequest.builder()
                .tagId(tagId1)
                .build();

        FindProductRequest findProductRequest2 = FindProductRequest.builder()
                .tagId(tagId2)
                .build();



        //when
        List<FindProductResponse> FindProductResponseList1 = productService.findProductsByTag(findProductRequest1);
        for( FindProductResponse findProductResponse1 : FindProductResponseList1){
            System.out.println(findProductResponse1.getName()+"은"+tag1.getTagValue()+"에 출시되었다");
        }

        List<FindProductResponse> FindProductResponseList2 = productService.findProductsByTag(findProductRequest2);
        for( FindProductResponse findProductResponse2 : FindProductResponseList2){
            System.out.println(findProductResponse2.getName()+"은"+tag2.getTagValue()+"에 출시되었다");
        }

        //then
        assertThat(FindProductResponseList1).containsExactlyInAnyOrder(saveProductRequest1.makeProductEntity(),saveProductRequest3.makeProductEntity());
        assertThat(FindProductResponseList2).containsExactly(saveProductRequest2.makeProductEntity());
    }

    @Test
    public void 한상품의_여러_편의점_입고_조회() throws Exception {
        //given
        Product product1 = createProduct("테스트상품1", 10000, "2024023");

        Tag tag1 = createTag("브랜드", "gs");
        Tag tag2 = createTag("브랜드", "cu");
        Tag tag3 = createTag("브랜드", "7/11");

        List<Tag> tagList = new ArrayList<>();
        tagList.add(tag1);
        tagList.add(tag2);
        tagList.add(tag3);

        tagService.saveManyTags(tagList);

        SaveProductRequest saveProductRequest1 = SaveProductRequest.builder()
                .name("테스트상품1")
                .price(10000)
                .releaseWeek("2024023")
                .storeBrand("gs")
                .build();

        SaveProductRequest saveProductRequest2 = SaveProductRequest.builder()
                .name("테스트상품1")
                .price(10000)
                .releaseWeek("2024023")
                .storeBrand("7/11")
                .build();

        productService.saveProduct(saveProductRequest1);
        productService.saveProduct(saveProductRequest2);

        //when
        List<Tag> TagsOfProduct1 = productService.getTagOfProduct(product1);

        //then [TODO] 같은 상품이 다른 편의점에 존재하는지 판단하는 알고리즘 필요, 현재는 fail이 맞음
        assertThat(TagsOfProduct1).containsOnly(tag1, tag3);
    }


//    private ProductTag createProductTag(Product product, Tag tag){
//        ProductTag productTag = new ProductTag();
//        productTag.setProduct(product);
//        productTag.setTag(tag);
//
//        return productTag;
//    }
}

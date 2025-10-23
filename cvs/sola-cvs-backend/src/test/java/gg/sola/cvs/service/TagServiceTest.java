package gg.sola.cvs.service;

import gg.sola.cvs.domain.ProductTag;
import gg.sola.cvs.domain.Tag;
import gg.sola.cvs.dto.request.SaveProductRequest;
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
public class TagServiceTest {

    @Autowired
    EntityManager em;

    @Autowired ProductService productService;
    @Autowired TagService tagService;

    @Autowired
    TagJpaRepository tagJpaRepository;

    @Test
    public void 새태그등록() throws Exception {
        //given
        Tag tag = createTag("태그필드1", "태그필드1밸류1");

        //when
        Long tagId = tagService.saveOneTag(tag);

        //then
        Tag getTag = tagJpaRepository.findTagById(tagId);

        assertEquals(tag, getTag, "태그가 정상적으로 저장되었다.");
    }

    @Test
    public void id로태그조회() throws Exception {
        //given
        Tag tag = createTag("태그필드1", "태그필드1밸류1");
        tagJpaRepository.saveOneTag(tag);

        //when
        Tag getTag = tagService.findTagById(tag.getId());

        //then
        assertEquals(tag, getTag);
    }

    @Test
    public void 태그필드와밸류로태그조회() throws Exception {
        //given
        Tag tag = createTag("태그필드1", "태그필드1밸류1");
        tagJpaRepository.saveOneTag(tag);

        //when
        Tag getTag = tagService.findTagByFieldAndValue("태그필드1","태그필드1밸류1");

        //then
        assertEquals(tag, getTag);
    }

    @Test
    public void 상품의태그조회() throws Exception {
        //given
        Tag tag1 = createTag("storeBrand", "7/11");
        Tag tag2 = createTag("storeBrand", "cu");
        Tag tag3 = createTag("category1", "식품");

        List<Tag> tagList = new ArrayList<>();
        tagList.add(tag1);
        tagList.add(tag2);
        tagList.add(tag3);
        //TODO 영속성 컨텍스트 db commit 시점

        SaveProductRequest saveProductRequest1 = SaveProductRequest.builder()
                .name("테스트상품1")
                .price(10000)
                .releaseWeek("2024023")
                .storeBrand("gs")
                .category1("식품")
                .build();


        System.out.println("#########start!!!############");
        tagService.saveManyTags(tagList);
        System.out.println("#####################");
        productService.saveProduct(saveProductRequest1);

        //when
        List<ProductTag> ProductTagsOfProduct1 = saveProductRequest1.makeProductEntity().getProductTags();
        System.out.println("product1 의 태그 조회");
        List<Tag> product1TagList = new ArrayList<>();
        for(ProductTag pt : ProductTagsOfProduct1){
            System.out.println(pt.getTag().getTagValue());
            product1TagList.add(pt.getTag());
        }
        //then
        assertThat(product1TagList).containsExactlyInAnyOrder(tag1,tag3);
    }
}

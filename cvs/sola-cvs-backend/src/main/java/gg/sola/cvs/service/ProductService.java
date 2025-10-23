package gg.sola.cvs.service;

import gg.sola.cvs.domain.Product;
import gg.sola.cvs.domain.ProductTag;
import gg.sola.cvs.domain.Tag;
import gg.sola.cvs.dto.request.*;
import gg.sola.cvs.dto.response.*;
import gg.sola.cvs.repository.ProductRepository;
import gg.sola.cvs.repository.ProductTagRepository;
import gg.sola.cvs.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.MultiValueMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;


@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final TagRepository tagRepository;
    private final ProductTagRepository productTagRepository;

//  product에서 추출한 tag를 추가하는 과정의 중복 code를 줄여주기 위한 메서드들
//    private void addTagsToProductFromRequest(Product product, SaveProductRequest request) {
//        addTagIfNotNull(product, request.getCategory1(), "category1");
//        addTagIfNotNull(product, request.getCategory2(), "category2");
//        addTagIfNotNull(product, request.getCategory3(), "category3");
//        addTagIfNotNull(product, request.getStoreBrand(), "storeBrand");
//    }
//
//    private void addTagIfNotNull(Product product, String value, String category) {
//        if (value != null) {
//            Tag tag = tagRepository.findTagByFieldAndValue(category, value);
//            ProductTag productTag = ProductTag.createProductTag(product, tag);
//            product.addProductTag(productTag);
//        }
//    }
    @Transactional
    public SaveProductResponse saveProduct(SaveProductRequest saveProductRequest) {

        //TODO product 중복 체크
        //productTags 생성, product 에 저장
        List<Tag> tags = new ArrayList<>();
        tags.add(tagRepository.findTagByTagFieldAndTagValue("category1", saveProductRequest.getCategory1()));
        tags.add(tagRepository.findTagByTagFieldAndTagValue("category2", saveProductRequest.getCategory2()));
        tags.add(tagRepository.findTagByTagFieldAndTagValue("category3", saveProductRequest.getCategory3()));
        tags.add(tagRepository.findTagByTagFieldAndTagValue("storeBrand", saveProductRequest.getStoreBrand()));

        Product product = saveProductRequest.makeProductEntity();

        for(Tag tag : tags){
            ProductTag productTag = ProductTag.createProductTag(tag);
            product.addProductTag(productTag);
            //tag.addProductTag(productTag);

        }


        //상품 저장
        productRepository.save(product);
        return new SaveProductResponse(product.getId());
    }

    @Transactional
    public List<SaveProductResponse> saveManyProducts(List<SaveProductRequest> saveProductRequestList) {
        List<SaveProductResponse> saveProductResponseList = new ArrayList<>();
        saveProductRequestList.forEach(
                saveProductRequest -> saveProductResponseList.add(
                        SaveProductResponse
                                .builder()
                                .productId(productRepository.save(saveProductRequest.makeProductEntity()).getId())
                                .build()
            )
        );
        return saveProductResponseList;
    }


    @Transactional
    public UpdateProductResponse updateProduct(Long productId, UpdateProductRequest updateProductRequest) {
        Product product = productRepository.findById(productId).orElseThrow(NoSuchElementException::new);


        product.update(
                updateProductRequest.getName(),
                updateProductRequest.getReleaseWeek(),
                updateProductRequest.getReleaseDate(),
                updateProductRequest.getUrl(),
                updateProductRequest.getPicture(),
                updateProductRequest.getPrice(),
                updateProductRequest.getDetail(),
                updateProductRequest.getPropertyDetail()
        );

        Long updatedProductId = productRepository.save(product).getId();
        return UpdateProductResponse.builder().productId(updatedProductId).build();
    }

    @Transactional
    public UpdateProductResponse updateProductTag(Long productId, UpdateProductTagRequest updateProductTagRequest) {
        Product product = productRepository.findById(productId).orElseThrow(NoSuchElementException::new);

        if(updateProductTagRequest.getAddTagList() != null) {
            for (Map.Entry<String, List<String>> entry : updateProductTagRequest.getAddTagList().entrySet()) {
                entry.getValue().forEach(tagValue -> {
                    Tag tag = tagRepository.findTagByTagFieldAndTagValue(entry.getKey(), tagValue);
                    productTagRepository.findProductTagByProductAndTag(product, tag).orElseThrow(NoSuchElementException::new);
                    ProductTag productTag = ProductTag.createProductTag(tag);
                    product.addProductTag(productTag);
                });

            }
        }

        if(updateProductTagRequest.getRemoveTagList() != null) {
            for (Map.Entry<String, List<String>> entry : updateProductTagRequest.getRemoveTagList().entrySet()) {
                entry.getValue().forEach(tagValue -> {
                    Tag tag = tagRepository.findTagByTagFieldAndTagValue(entry.getKey(), tagValue);
                    ProductTag productTag = productTagRepository.findProductTagByProductAndTag(product, tag).orElseThrow(NoSuchElementException::new);
                    product.removeProductTag(productTag);
                    productTagRepository.delete(productTag);
                });

            }
        }

        Long updatedProductId = productRepository.save(product).getId();

        return UpdateProductResponse.builder().productId(updatedProductId).build();
    }

    @Transactional
    public void deleteProduct(Long productId) {
        productRepository.delete(
                productRepository.findById(productId).orElseThrow(NoSuchElementException::new)
        );
    }

    public FindProductResponse findOne(Long productId) {
        Product product = productRepository.findById(productId).orElseThrow(NoSuchElementException:: new);
        return FindProductResponse.builder().product(product).build();
    }

    public List<FindProductResponse> findProducts() {
        System.out.println("findProducts 진입");
        List<Product> productList = productRepository.findAll();
        for(Product p: productList) {
            p.getProductTags().forEach(productTag ->
                    System.out.println(productTag.getTag().getTagValue()));
        }

        return productList.stream()
                .map(product -> FindProductResponse.builder()
                        .product(product)
                        .build())
                .collect(Collectors.toList());
    }

    public List<FindProductResponse> findProductsByReleaseWeek(String startWeek, String endWeek){
        System.out.println("findProductsByReleaseWeek 진입");
        List<Product> productList = productRepository.findByReleaseWeekBetween(startWeek, endWeek);
        List<FindProductResponse> findProductResponsesList = new ArrayList<>();
        productList.forEach(
                product -> findProductResponsesList.add(FindProductResponse.builder().product(product).build())
        );
        return findProductResponsesList;
    }

    public List<FindProductResponse> findProductsByTag(Long tagId) {
        System.out.println("findProductsByTag 진입");
//        if(findProductRequest.getFindType() != FindType.TAG_ID) {
//            throw new Exception();
//        }
        Tag tag = tagRepository.findById(tagId).orElseThrow(NoSuchElementException::new);
        List<Product> productList = productRepository.findByTag(tag);
        List<FindProductResponse> findProductResponseList = new ArrayList<>();
        productList.forEach(
                product -> findProductResponseList.add(
                            FindProductResponse.builder()
                            .product(product)
                            .build()
                        )
        );
        return findProductResponseList;
    }


    //기출시한 상품이 어떠한 변화를 가지고 재출시되었을때
    //크롤링한 값을 어떤식으로 받을지 정한 후 수정해야함
//    @Transactional
//    public void updateProduct(Product product, List<Tag> tagList){
//
//        //기존 Product의 tag를 가져온다
//        List<Tag> originalTagList = productRepository.findProductTags(product);
//
//
//        //기존 originaltagList와 새 tagList를 비교해서 기존 List에 없는 tag들을 추출한다.
//        List<Tag> newTagList = tagList.stream().filter(n -> originalTagList.stream()
//                .noneMatch(Predicate.isEqual(n))).toList();
//
//        newTagList.forEach(tag -> ProductTag.createProductTag(product, tag));
//    }


    public List<GetTagOfProductResponse> getTagOfProduct(GetTagOfProductRequest getTagOfProductRequest) {
        Product product = productRepository.findById(getTagOfProductRequest.getProductId()).orElseThrow(NoSuchElementException::new);
        return product.getProductTags().stream()
                .map(ProductTag::getTag)
                .map(tag -> GetTagOfProductResponse.builder()
                        .tag(tag)
                        .build())
                .collect(Collectors.toList());
    }

    public List<FindProductResponse> searchProduct(String keyword) {
        List<Product> productList = productRepository.findByNameContaining(keyword);
        List<FindProductResponse> findProductResponseList = new ArrayList<>();
        productList.forEach(
                product -> findProductResponseList.add(
                        FindProductResponse.builder()
                                .product(product)
                                .build()
                )
        );
        return findProductResponseList;
    }
}

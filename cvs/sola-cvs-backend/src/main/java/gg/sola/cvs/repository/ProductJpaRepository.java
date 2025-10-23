package gg.sola.cvs.repository;

import gg.sola.cvs.domain.Product;
import gg.sola.cvs.domain.Tag;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ProductJpaRepository {

    private final EntityManager em;

    public void saveOne(Product product) {
        if(product.getId() == null){
            em.persist(product);
        } else {
            em.merge(product);
        }
    }


    public Product findOne(Long id) {
        return em.find(Product.class, id);
    }

    public List<Product> findAll() {
        return em.createQuery("select p from Product p", Product.class)
                .getResultList();
    }

    public List<Product> findByReleaseWeek(String startWeek, String endWeek) {
        return em.createQuery("select p from Product p where p.releaseWeek >= :startWeek and p.releaseWeek <= :endWeek", Product.class)
                .setParameter("startWeek", startWeek)
                .setParameter("endWeek", endWeek)
                .getResultList();
    }

    public List<Product> findByOneTag(Tag tag){
        return em.createQuery("select pt.product from ProductTag pt where pt.tag = :tag", Product.class)
                .setParameter("tag", tag)
                .getResultList();
    }

    public List<Tag> findProductTags(Product product){
        return em.createQuery("select pt.tag from ProductTag pt where pt.product = :product", Tag.class)
                .setParameter("product", product)
                .getResultList();
    }

//    public void saveOneTag(Tag tag) {
//        em.persist(tag);
//    }


    //public List<Product> findByManyTag(){}

}

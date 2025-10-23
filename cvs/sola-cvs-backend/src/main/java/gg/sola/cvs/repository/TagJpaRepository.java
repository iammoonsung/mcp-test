package gg.sola.cvs.repository;

import gg.sola.cvs.domain.Product;
import gg.sola.cvs.domain.Tag;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class TagJpaRepository {

    private final EntityManager em;

    public void saveOneTag(Tag tag) {
        em.persist(tag);
    }

    public Tag findTagById(Long id) { return em.find(Tag.class, id); }

    public Tag findTagByFieldAndValue(String field, String value) {

        return em.createQuery("select t from Tag t where t.tagField = :field and t.tagValue = :value", Tag.class)
                .setParameter("field", field)
                .setParameter("value", value)
                .getSingleResult();
    }

    public List<Tag> findByOneProduct(Product product){
        return em.createQuery("select pt.tag from ProductTag pt where pt.product = :product", Tag.class)
                .setParameter("product", product)
                .getResultList();
    }


    public List<Tag> findAll() {
        return em.createQuery("select t from Tag t", Tag.class)
                .getResultList();
    }
}

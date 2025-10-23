package gg.sola.cvs.repository;

import gg.sola.cvs.domain.Product;
import gg.sola.cvs.domain.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TagRepository extends JpaRepository<Tag, Long> {

    public Tag findTagByTagFieldAndTagValue(String tagField, String tagValue);

    @Query("select pt.tag from ProductTag pt where pt.product = :product")
    public List<Tag> findByProduct(@Param("product") Product product);

}

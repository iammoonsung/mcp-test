package gg.sola.cvs.repository;

import gg.sola.cvs.domain.Product;
import gg.sola.cvs.domain.ProductTag;
import gg.sola.cvs.domain.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Map;

public interface ProductRepository extends JpaRepository<Product, Long> {

    public List<Product> findByReleaseWeekBetween (String startWeek, String endWeek);

    public List<Product> findByNameContaining(String keyword);

    @Query("select pt.product from ProductTag pt where pt.tag = :tag")
    public List<Product> findByTag(@Param("tag") Tag tag);
}

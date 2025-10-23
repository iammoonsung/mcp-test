package gg.sola.cvs.repository;

import gg.sola.cvs.domain.Product;
import gg.sola.cvs.domain.ProductTag;
import gg.sola.cvs.domain.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductTagRepository extends JpaRepository<ProductTag, Long> {

    public Optional<ProductTag> findProductTagByProductAndTag(Product product, Tag tag);
}

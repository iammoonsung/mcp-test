package gg.sola.cvs.repository;

import gg.sola.cvs.domain.RefreshEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RefreshRepository extends CrudRepository<RefreshEntity, String> {


    public Boolean existsByRefresh(String token);
//
//    public Boolean
//
    @Transactional
    public void deleteByRefresh(String token);

    public RefreshEntity findByRefresh(String refresh);
}

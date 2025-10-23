package gg.sola.cvs.repository;

import gg.sola.cvs.domain.Member;
import gg.sola.cvs.domain.Product;
import gg.sola.cvs.domain.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {

    public List<Member> findByUsername(String username);

    @Query("select i.member from Interest i where i.tag = :tag")
    public List<Member> findInterestMemberOnTag(@Param("tag") Tag tag);


}

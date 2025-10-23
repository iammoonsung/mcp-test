package gg.sola.cvs.repository;

import gg.sola.cvs.domain.Interest;
import gg.sola.cvs.domain.Member;
import gg.sola.cvs.domain.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface InterestRepository extends JpaRepository<Interest, Long> {

    Optional<Interest> findByMemberAndTag(Member member, Tag tag);

    @Query("select i from Interest i where i.member = :member")
    List<Interest> findInterestOfMember(@Param("member") Member member);

}

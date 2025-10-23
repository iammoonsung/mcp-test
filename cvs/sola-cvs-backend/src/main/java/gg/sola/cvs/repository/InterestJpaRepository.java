package gg.sola.cvs.repository;

import gg.sola.cvs.domain.Interest;
import gg.sola.cvs.domain.Member;
import gg.sola.cvs.domain.Tag;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class InterestJpaRepository {

    private final EntityManager em;

    public void saveInterest(Interest interest){
        em.persist(interest);
    }

    public Interest findInterestById(Long id) { return em.find(Interest.class, id); }

    public Optional<Interest> findInterestByMemberAndTag(Member member, Tag tag){
        List<Interest> interests = em.createQuery("select i from Interest i where i.member = :member and i.tag = :tag", Interest.class)
                .setParameter("member", member)
                .setParameter("tag", tag)
                .getResultList();

        return interests.stream().findAny();
    }

    public void deleteInterest(Interest interest) {
        em.remove(interest);
    }

    public List<Interest> findInterestOfMember(Member member) {
        return em.createQuery("select i from Interest i where i.member = :member", Interest.class)
                .setParameter("member",member)
                .getResultList();
    }
}

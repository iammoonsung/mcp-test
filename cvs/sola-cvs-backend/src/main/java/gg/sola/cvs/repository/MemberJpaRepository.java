package gg.sola.cvs.repository;

import gg.sola.cvs.domain.Member;
import gg.sola.cvs.domain.Tag;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class MemberJpaRepository {

    private final EntityManager em;

    public void save (Member member) {
        if(member.getId() == null){
            em.persist(member);
        } else {
            em.merge(member);
        }
    }

    public Member findOne(Long id) {
        return em.find(Member.class, id);
    }

    public List<Member> findAll() {
        return em.createQuery("select m from Member m",Member.class)
                .getResultList();
    }

    public List<Member> findByName(String username){
        return em.createQuery("select m from Member m where m.username = :username", Member.class)
                .setParameter("username", username)
                .getResultList();
    }

    public List<Member> findInterestMemberOnTag(Tag tag) {
        return em.createQuery("select i.member from Interest i where i.tag = :tag", Member.class)
                .setParameter("tag", tag)
                .getResultList();
    }

    public List<Member> findMembers() {
        return em.createQuery("select m from Member m", Member.class)
                .getResultList();
    }
}

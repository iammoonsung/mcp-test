package gg.sola.cvs.service;

import gg.sola.cvs.domain.Member;
import gg.sola.cvs.domain.Tag;
import jakarta.persistence.EntityManager;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static gg.sola.cvs.domain.Member.createMember;
import static gg.sola.cvs.domain.Tag.createTag;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class MemberServiceTest {

    @Autowired MemberService memberService;
    @Autowired TagService tagService;
    @Autowired
    MemberJpaRepository memberJpaRepository;
    @Autowired InterestService interestService;
    @Autowired EntityManager em;

    @Test
    public void 회원가입() throws Exception {
        //given
        Member member = createMember("kim", "1234", "01011111111", "M");

        //when
        Long saveId = memberService.join(member);

        //then
        em.flush();
        Assert.assertEquals(member, memberJpaRepository.findOne(saveId));
    }

    @Test
    public void 중복_회원_예외() throws Exception {
        //given
        Member member1 = createMember("kim1", "1234", "01011111111", "M");

        Member member2 = createMember("kim1", "1234", "01011111111", "M");

        //when
        memberService.join(member1);
        assertThrows(IllegalStateException.class,() ->  memberService.join(member2)); //예외가 발생해야 한다!!

        //then
        //fail("예외가 발생해야 한다.");
    }



    @Test
    public void 해당태그관심등록한멤버조회() throws Exception {
        //given
        Member member1 = createMember("Choi", "1234", "01011111111", "M");
        Member member2 = createMember("Lee", "1234", "01011111111", "M");
        Tag tag1 = createTag("브랜드", "gs");
        Tag tag2 = createTag("브랜드", "cu");

        tagService.saveOneTag(tag1);
        tagService.saveOneTag(tag2);
        System.out.println("#############11111###############");
        for(Member m : memberJpaRepository.findAll()){
            System.out.println(m.getUsername());
        }
        System.out.println("##############22222##############");
        memberService.join(member1);
        System.out.println("##############33333##############");
        for(Member m : memberJpaRepository.findAll()){
            System.out.println(m.getUsername());
        }
        System.out.println("##############44444##############");
        memberService.join(member2);

        interestService.saveInterest(member1, tag1);
        interestService.saveInterest(member2, tag2);

        //when
        List<Member> tag1InterestMembers = memberService.findInterestMemberOnTag(tag1);
        List<Member> tag2InterestMembers = memberService.findInterestMemberOnTag(tag2);

        //then
        assertEquals(tag1InterestMembers.getFirst().getUsername(),"Choi");
        assertEquals(tag2InterestMembers.getFirst().getUsername(),"Lee");

    }
}

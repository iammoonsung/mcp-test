package gg.sola.cvs.service;

import gg.sola.cvs.domain.Interest;
import gg.sola.cvs.domain.Member;
import gg.sola.cvs.domain.Tag;
import jakarta.persistence.EntityManager;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static gg.sola.cvs.domain.Member.createMember;
import static gg.sola.cvs.domain.Tag.createTag;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class InterestServiceTest {

    @Autowired MemberService memberService;
    @Autowired TagService tagService;
    @Autowired
    MemberJpaRepository memberJpaRepository;
    @Autowired EntityManager em;
    @Autowired InterestService interestService;
    @Autowired
    InterestJpaRepository interestJpaRepository;

    @Test
    public void 관심등록() throws Exception {
        //given
        Member member = createMember("Kim", "1234", "01011111111", "M");
        Tag tag = createTag("브랜드", "gs");

        tagService.saveOneTag(tag);
        memberService.join(member);

        //when
        interestService.saveInterest(member, tag);

        //then
        List<Interest> interestList = interestJpaRepository.findInterestOfMember(member);
        assertEquals(interestList.getFirst().getTag(),tag);

    }

    @Test
    public void 관심해제() throws Exception {
        //given
        Member member = createMember("Kim", "1234", "01011111111", "M");
        Tag tag1 = createTag("브랜드", "gs");
        Tag tag2 = createTag("브랜드", "cu");

        tagService.saveOneTag(tag1);
        tagService.saveOneTag(tag2);
        memberService.join(member);

        Long interestId1 = interestService.saveInterest(member, tag1);
        Long interestId2 = interestService.saveInterest(member, tag2);

        //when
        interestService.deleteInterest(member, tag1);
        List<Interest> interestList = interestJpaRepository.findInterestOfMember(member);

        //then
        assertThat(interestList).contains(interestJpaRepository.findInterestById(interestId2));
        assertThat(interestList).doesNotContain(interestJpaRepository.findInterestById(interestId1));
    }

    @Test
    public void 관심조회() throws Exception {
        //given
        Member member = createMember("Kim", "1234", "01011111111", "M");
        Tag tag1 = createTag("브랜드", "gs");
        Tag tag2 = createTag("브랜드", "cu");
        Tag tag3 = createTag("브랜드", "7/11");

        tagService.saveOneTag(tag1);
        tagService.saveOneTag(tag2);
        tagService.saveOneTag(tag3);
        memberService.join(member);

        Long interestId1 = interestService.saveInterest(member, tag1);
        Long interestId2 = interestService.saveInterest(member, tag2);

        //when
        List<Interest> interestsOfMember1 = interestService.findInterestOfMember(member);

        //then
        assertThat(interestsOfMember1).containsOnly(interestJpaRepository.findInterestById(interestId2), interestJpaRepository.findInterestById(interestId1));

    }

    @Test
    public void 관심여부조회() throws Exception {
        //given
        Member member = createMember("Kim", "1234", "01011111111", "M");
        Tag tag1 = createTag("브랜드", "gs");
        Tag tag2 = createTag("브랜드", "cu");

        tagService.saveOneTag(tag1);
        tagService.saveOneTag(tag2);
        memberService.join(member);

        //when
        Long interestId1 = interestService.saveInterest(member, tag1);


        //then
        assertTrue(interestService.isInterest(member,tag1));
        assertFalse(interestService.isInterest(member,tag2));
    }

}

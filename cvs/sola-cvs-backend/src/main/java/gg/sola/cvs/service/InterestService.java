package gg.sola.cvs.service;

import com.sun.jdi.request.DuplicateRequestException;
import gg.sola.cvs.domain.Interest;
import gg.sola.cvs.domain.Member;
import gg.sola.cvs.domain.Tag;
import gg.sola.cvs.dto.request.DeleteInterestRequest;
import gg.sola.cvs.dto.request.IsInterestRequest;
import gg.sola.cvs.dto.request.SaveInterestRequest;
import gg.sola.cvs.dto.response.FindInterestOfMemberResponse;
import gg.sola.cvs.dto.response.SaveInterestResponse;
import gg.sola.cvs.repository.InterestRepository;
import gg.sola.cvs.repository.MemberRepository;
import gg.sola.cvs.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class InterestService {


    private final InterestRepository interestRepository;
    private final MemberRepository memberRepository;
    private final TagRepository tagRepository;

    @Transactional
    public SaveInterestResponse saveInterest (SaveInterestRequest saveInterestRequest) {//TODO 중복체크 필요
        Member member = memberRepository.findById(saveInterestRequest.getMemberId()).orElseThrow(NoSuchElementException::new);
        Tag tag = tagRepository.findById(saveInterestRequest.getTagId()).orElseThrow(NoSuchElementException::new);
        interestRepository.findByMemberAndTag(member, tag).ifPresent(interest -> {
            throw new IllegalStateException("이미 등록된 관심입니다.");
        });
        Interest interest = Interest.createInterest(member,tag);
        member.addInterest(interest);
        memberRepository.save(member);
        return new SaveInterestResponse(interest.getId());
    }

    @Transactional
    public List<FindInterestOfMemberResponse> findInterestOfMember (Long memberId) {
        Member member = memberRepository.findById(memberId).orElseThrow(NoSuchElementException::new);
        List<FindInterestOfMemberResponse> findInterestOfMemberResponseList = new ArrayList<>();
        member.getInterests().forEach(
                interest -> findInterestOfMemberResponseList.add(new FindInterestOfMemberResponse(interest))
        );
        return findInterestOfMemberResponseList;
    }
    @Transactional
    public boolean isInterest (IsInterestRequest isInterestRequest) {
        Member member = memberRepository.findById(isInterestRequest.getMemberId()).orElseThrow(NoSuchElementException::new);
        Tag tag = tagRepository.findById(isInterestRequest.getTagId()).orElseThrow(NoSuchElementException::new);
        for (Interest interest : member.getInterests()) {
            if (interest.getTag() == tag) {
                return true;
            }
        }
        return false;
    }
    @Transactional
    public void deleteInterest (Long memberId, Long tagId){
        Member member = memberRepository.findById(memberId).orElseThrow(NoSuchElementException::new);
        Tag tag = tagRepository.findById(tagId).orElseThrow(NoSuchElementException::new);
        Interest interest = interestRepository.findByMemberAndTag(member, tag)
                .orElseThrow(NoSuchElementException::new);
        //interest가 존재하지 않는 경우 throws exception


        //member.removeInterest(interest); //orphan removal 을 통해 interest를 제거하면 pk 가 null 인 interest들은 member에서 삭제된다.
        interestRepository.delete(interest);
    }
}

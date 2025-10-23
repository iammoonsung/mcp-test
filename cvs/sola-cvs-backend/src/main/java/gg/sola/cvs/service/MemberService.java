package gg.sola.cvs.service;

import gg.sola.cvs.domain.Member;
import gg.sola.cvs.domain.Product;
import gg.sola.cvs.domain.Tag;
import gg.sola.cvs.dto.request.CreateMemberRequest;
import gg.sola.cvs.dto.response.*;
import gg.sola.cvs.repository.MemberRepository;
import gg.sola.cvs.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class MemberService implements UserDetailsService {

    private final MemberRepository memberRepository;
    private final TagRepository tagRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

   /**
    * 회원 가입
    */
   @Transactional
    public CreateMemberResponse join(CreateMemberRequest createMemberRequest) {
       validateDuplicateMember(createMemberRequest.getUsername());
       Member member = Member.createMember(
               createMemberRequest.getUsername(),
               bCryptPasswordEncoder.encode(createMemberRequest.getPassword()),
               createMemberRequest.getPhoneNumber(),
               createMemberRequest.getGender(),
               createMemberRequest.getRole()
       );
       memberRepository.save(member);
       return new CreateMemberResponse(member.getId());
   }

    public FindMemberResponse findMember(Long memberId) {
        Member member = memberRepository.findById(memberId).orElseThrow(NoSuchElementException::new);
        return FindMemberResponse.builder().member(member).build();
    }

    private void validateDuplicateMember(String username) {
       //EXCEPTION
        List<Member> findMembers = memberRepository.findByUsername(username);
        if (!findMembers.isEmpty()){
            throw new IllegalStateException("이미 존재하는 회원입니다.");
        }
    }

    public List<FindInterestMemberResponse> findInterestMemberOnTag (Long tagId) {
        Tag tag = tagRepository.findById(tagId).orElseThrow(NoSuchElementException::new);
        List<FindInterestMemberResponse> findInterestMemberResponseList = new ArrayList<>();
        memberRepository.findInterestMemberOnTag(tag).forEach(
                member -> findInterestMemberResponseList.add(
                        FindInterestMemberResponse.builder()
                                .member(member)
                                .build()
                )
        );
        return findInterestMemberResponseList;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        List<Member> members = memberRepository.findByUsername(username);
        if (!members.isEmpty()) {
            Member member = members.getFirst();
            return CustomUserDetails.builder()
                    .username(member.getUsername())
                    .password(member.getPassword())
                    .role(member.getRole())
                    .build();
        }
        return null;
    }

    public List<FindMemberResponse> findMembers() {
       List<FindMemberResponse> findMembersResponse = new ArrayList<>();
       memberRepository.findAll().forEach(
               member -> findMembersResponse.add(
                       FindMemberResponse.builder()
                               .member(member)
                               .build()
               )
       );
       return findMembersResponse;
    }


}

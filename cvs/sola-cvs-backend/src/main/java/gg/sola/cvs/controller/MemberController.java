package gg.sola.cvs.controller;

import gg.sola.cvs.dto.request.CreateMemberRequest;
import gg.sola.cvs.dto.request.FindInterestMemberRequest;
import gg.sola.cvs.dto.request.FindProductRequest;
import gg.sola.cvs.dto.request.SaveProductRequest;
import gg.sola.cvs.dto.response.*;
import gg.sola.cvs.service.MemberService;
import gg.sola.cvs.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/member/new")
    //@Operation - swagger 추후에 연동한 후 주석 제거
    public ResponseEntity<CreateMemberResponse> createMember(@RequestBody CreateMemberRequest createMemberRequest) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", StandardCharsets.UTF_8));

        return ResponseEntity.ok()
                .headers(headers)
                .body(memberService.join(createMemberRequest));
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<FindMemberResponse> findMember(@PathVariable("memberId") Long memberId) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", StandardCharsets.UTF_8));

        return ResponseEntity.ok()
                .headers(headers)
                .body(memberService.findMember(memberId));
    }

    @GetMapping("/members/{tagId}")
    public ResponseEntity<List<FindInterestMemberResponse>> findInterestMemberOnTag(@PathVariable("tagId") Long tagId) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", StandardCharsets.UTF_8));

        List<FindProductResponse> FindInterestMemberResponse = new ArrayList<>();

        return ResponseEntity.ok()
                .headers(headers)
                .body(memberService.findInterestMemberOnTag(tagId));
    }

    @GetMapping("/members")
    public ResponseEntity<List<FindMemberResponse>> findMembers() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", StandardCharsets.UTF_8));

        return ResponseEntity.ok()
                .headers(headers)
                .body(memberService.findMembers());

    }

}

package gg.sola.cvs.controller;

import gg.sola.cvs.dto.request.DeleteInterestRequest;
import gg.sola.cvs.dto.request.IsInterestRequest;
import gg.sola.cvs.dto.request.SaveInterestRequest;
import gg.sola.cvs.dto.response.*;
import gg.sola.cvs.service.InterestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.Charset;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class InterestController {

    private final InterestService interestService;

    //관심 저장
    @PostMapping("/interest/new")
    //@Operation - swagger 추후에 연동한 후 주석 제거
    public ResponseEntity<SaveInterestResponse> saveInterest(@RequestBody SaveInterestRequest saveInterestRequest) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));

        return ResponseEntity.ok()
                .headers(headers)
                .body(interestService.saveInterest(saveInterestRequest));
    }

    @GetMapping("/interest/{memberId}")
    //@Operation - swagger 추후에 연동한 후 주석 제거
    public ResponseEntity<List<FindInterestOfMemberResponse>> getInterest(@PathVariable("memberId") Long memberId) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));

        return ResponseEntity.ok()
                .headers(headers)
                .body(interestService.findInterestOfMember(memberId));
    }

    @PostMapping("/interest/YN")
    public ResponseEntity<Boolean> isInterest(@RequestBody IsInterestRequest isInterestRequest) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));

        return ResponseEntity.ok()
                .headers(headers)
                .body(interestService.isInterest(isInterestRequest));
    }

    @DeleteMapping("/interest/{memberId}/{tagId}")
    public ResponseEntity<Void> deleteInterest(@PathVariable("memberId") Long memberId, @PathVariable("tagId") Long tagId) {
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));

        interestService.deleteInterest(memberId, tagId);

        return ResponseEntity.noContent().build();
    }

}

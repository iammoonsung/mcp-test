package gg.sola.cvs.controller;

import gg.sola.cvs.common.CommonUtil;
import gg.sola.cvs.dto.request.ReissueRequest;
import gg.sola.cvs.dto.response.ReissueResponse;
import gg.sola.cvs.jwt.JWTUtil;
import gg.sola.cvs.service.ReissueService;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ReissueController {

    private final CommonUtil commonUtil;
    private final ReissueService reissueService;


    @PostMapping("/reissue")
    public ResponseEntity<?> reissue(HttpServletRequest request, HttpServletResponse response) {
        //get ReissueResponse from servlet request
        System.out.println("reissue 진입");
        ReissueResponse reissueResponse = reissueService.reissue(ReissueRequest.builder().cookies(request.getCookies()).build());

        if (reissueResponse.getErrorMessage() != null) {
            return new ResponseEntity<>(reissueResponse.getErrorMessage(), HttpStatus.BAD_REQUEST);
        }

        //response
        response.setHeader("access", reissueResponse.getNewAccess());
        response.addCookie(commonUtil.createCookie("refresh", reissueResponse.getNewRefresh()));

        return new ResponseEntity<>(HttpStatus.OK);
    }

}

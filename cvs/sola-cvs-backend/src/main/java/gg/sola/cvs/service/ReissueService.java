package gg.sola.cvs.service;

import gg.sola.cvs.domain.RefreshEntity;
import gg.sola.cvs.dto.request.ReissueRequest;
import gg.sola.cvs.dto.response.ReissueResponse;
import gg.sola.cvs.jwt.JWTUtil;
import gg.sola.cvs.repository.RefreshRepository;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.http.Cookie;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ReissueService {

    private final JWTUtil jwtUtil;
    private final RefreshRepository refreshRepository;

    public ReissueResponse reissue(ReissueRequest reissueRequest) {


        //get refresh token from cookies
        String refresh = null;
        for (Cookie cookie : reissueRequest.getCookies()) {
            if (cookie.getName().equals("refresh")) {
                refresh = cookie.getValue();
            }
        }
        if (refresh == null) {

            //response status code
            return ReissueResponse.builder().errorMessage("refresh token null").build();
        }

        //expired check
        try {
            jwtUtil.isExpired(refresh);
        } catch (ExpiredJwtException e) {

            //response status code
            return ReissueResponse.builder().errorMessage("refresh token expired").build();
        }

        //토큰이 refresh인지 확인 (발급시 페이로드에 명시)
        String category = jwtUtil.getCategory(refresh);

        if (!category.equals("refresh")) {

            //response status code
            return ReissueResponse.builder().errorMessage("invalid refresh token").build();
        }

        //DB에 저장되어 있는지 확인
        Boolean isExist = refreshRepository.existsByRefresh(refresh);
        if (!isExist) {

            //response body
            return ReissueResponse.builder().errorMessage("invalid refresh token").build();
        }

        String username = jwtUtil.getUsername(refresh);
        String role = jwtUtil.getRole(refresh);

        //make new JWT
        String newAccess = jwtUtil.createJwt("access", username, role, 60000L);
        String newRefresh = jwtUtil.createJwt("refresh", username, role, 86400000L);

        //Refresh 토큰 저장 DB에 기존의 Refresh 토큰 삭제 후 새 Refresh 토큰 저장
        refreshRepository.deleteByRefresh(refresh);
        addRefreshEntity(username, newRefresh, 86400000L);

        return ReissueResponse.builder().newAccess(newAccess).newRefresh(newRefresh).build();

    }

    private void addRefreshEntity(String username, String refresh, Long expiredMs) {
        //addRefreshEntity가 들어있는 refreshRepositoryImpl 만든 후 그거 사용

        Date date = new Date(System.currentTimeMillis() + expiredMs);

        RefreshEntity refreshEntity = RefreshEntity.builder()
                .username(username)
                .refresh(refresh)
                .expiration(date.toString())
                .build();

        refreshRepository.save(refreshEntity);
    }
}

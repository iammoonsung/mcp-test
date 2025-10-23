package gg.sola.cvs.dto.request;

import gg.sola.cvs.dto.FindType;
import jakarta.servlet.http.Cookie;
import lombok.Builder;
import lombok.Data;

@Data
public class ReissueRequest {
    Cookie[] cookies;

    @Builder
    public ReissueRequest(Cookie[] cookies) {
        this.cookies = cookies;
    }
}

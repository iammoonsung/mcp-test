package gg.sola.cvs.dto.request;

import lombok.Data;

@Data
public class CreateMemberRequest {
    private String username;
    private String password;
    private String phoneNumber;
    private String gender;
    private String role;
}

package gg.sola.cvs.dto.request;

import lombok.Data;

@Data
public class UpdateTagRequest {
    String tagField;
    String tagValue;
}

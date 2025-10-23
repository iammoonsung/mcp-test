package gg.sola.cvs.dto.request;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Data
public class UpdateProductTagRequest {

    private Map<String, List<String>> addTagList;
    private Map<String, List<String>> removeTagList;

}

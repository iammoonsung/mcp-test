package gg.sola.cvs.dto.request;

import gg.sola.cvs.domain.ProductTag;
import gg.sola.cvs.domain.Tag;
import lombok.Data;
import org.springframework.util.MultiValueMap;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
public class UpdateProductRequest {

    private String name;
    private String releaseWeek;
    private LocalDate releaseDate;
    private String url;
    private String picture;
    private Integer price;
    private String detail;
    private String propertyDetail;
}

package gg.sola.cvs.controller;

import gg.sola.cvs.dto.request.FindProductRequest;
import gg.sola.cvs.dto.request.SaveProductRequest;
import gg.sola.cvs.dto.request.SaveTagRequest;
import gg.sola.cvs.dto.request.UpdateTagRequest;
import gg.sola.cvs.dto.response.*;
import gg.sola.cvs.service.ProductService;
import gg.sola.cvs.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class TagController {

    private final ProductService productService;
    private final TagService tagService;

    //태그 저장(단건)
    @PostMapping("/tag/new")
    //@Operation - swagger 추후에 연동한 후 주석 제거
    public ResponseEntity<SaveTagResponse> saveTag(@RequestBody SaveTagRequest saveTagRequest) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));

        return ResponseEntity.ok()
                .headers(headers)
                .body(tagService.saveOneTag(saveTagRequest));
    }

    //태그 저장(다건)
    @PostMapping("/tags/new")
    //@Operation - swagger 추후에 연동한 후 주석 제거
    public ResponseEntity<List<SaveTagResponse>> saveTag(@RequestBody List<SaveTagRequest> saveTagRequestList) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));

        return ResponseEntity.ok()
                .headers(headers)
                .body(tagService.saveManyTags(saveTagRequestList));
    }

    @PatchMapping("/tag/{tagId}")
    //@Operation - swagger 추후에 연동한 후 주석 제거
    public ResponseEntity<UpdateTagResponse> updateTag(@PathVariable("tagId") Long tagId, @RequestBody UpdateTagRequest updateTagRequest) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));

        return ResponseEntity.ok()
                .headers(headers)
                .body(tagService.updateTag(tagId, updateTagRequest));
    }

    //태그 조회(단건)
    @GetMapping("/tag/{tagId}")
    //@Operation - swagger 추후에 연동한 후 주석 제거
    public ResponseEntity<FindTagResponse> findOneTag(@PathVariable("tagId") Long tagId) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));

        return ResponseEntity.ok()
                .headers(headers)
                .body(tagService.findTagById(tagId));
    }

    //태그 조회(다건)
    @GetMapping("/tags")
    //@Operation - swagger 추후에 연동한 후 주석 제거
    public ResponseEntity<List<FindTagResponse>> findTags() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(new MediaType("application", "json", Charset.forName("UTF-8")));

        return ResponseEntity.ok()
                .headers(headers)
                .body(tagService.findAllTags());
    }

    @DeleteMapping("/tag/{tagId}")
    public void deleteTag(@PathVariable("tagId") Long tagId) {
        tagService.deleteTag(tagId);
        return;
    }
}
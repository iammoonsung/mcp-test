package gg.sola.cvs.service;

import gg.sola.cvs.domain.Tag;
import gg.sola.cvs.dto.request.DeleteTagRequest;
import gg.sola.cvs.dto.request.FindTagRequest;
import gg.sola.cvs.dto.request.SaveTagRequest;
import gg.sola.cvs.dto.request.UpdateTagRequest;
import gg.sola.cvs.dto.response.FindTagResponse;
import gg.sola.cvs.dto.response.SaveTagResponse;
import gg.sola.cvs.dto.response.UpdateTagResponse;
import gg.sola.cvs.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class TagService {

    private final TagRepository tagRepository;

    @Transactional
    public SaveTagResponse saveOneTag(SaveTagRequest saveTagRequest) {
        Tag tag = saveTagRequest.makeTagEntity();
        Long tagId = tagRepository.save(tag).getId();
        return SaveTagResponse.builder().tagId(tagId).build();
    }

    @Transactional
    public List<SaveTagResponse> saveManyTags(List<SaveTagRequest> saveTagRequestList) {
        List<SaveTagResponse> saveTagResponseList = new ArrayList<>();
        saveTagRequestList.forEach(
                saveTagRequest -> saveTagResponseList.add(
                        SaveTagResponse
                                .builder()
                                .tagId(tagRepository.save(saveTagRequest.makeTagEntity()).getId())
                                .build()
                )
        );
        return saveTagResponseList;
    }

    @Transactional
    public UpdateTagResponse updateTag(Long tagId, UpdateTagRequest updateTagRequest) {
        Tag tag = tagRepository.findById(tagId).orElseThrow(NoSuchElementException::new);

        if(updateTagRequest.getTagField() != null) {
            tag.updateTagField(updateTagRequest.getTagField());
        }
        if(updateTagRequest.getTagValue() != null) {
            tag.updateTagValue(updateTagRequest.getTagValue());
        }
        Long updatedTagId = tagRepository.save(tag).getId();
        return UpdateTagResponse.builder().tagId(updatedTagId).build();
    }

    @Transactional
    public void deleteTag(Long tagId) {
        tagRepository.delete(
                tagRepository.findById(tagId).orElseThrow(NoSuchElementException::new)
        );
    }

    public FindTagResponse findTagById(Long tagId) {
        Tag tag = tagRepository.findById(tagId).orElseThrow(NoSuchElementException::new);
        return FindTagResponse.builder().tag(tag).build();
    }

    public FindTagResponse findTagByFieldAndValue(FindTagRequest findTagRequest) {
        Tag tag = tagRepository.findTagByTagFieldAndTagValue(findTagRequest.getTagField(), findTagRequest.getTagValue());
        return FindTagResponse.builder().tag(tag).build();
    }


    public List<FindTagResponse> findAllTags() {
        return tagRepository.findAll().stream()
                .map(tag -> FindTagResponse.builder()
                        .tag(tag)
                        .build())
                .collect(Collectors.toList());
    }

}

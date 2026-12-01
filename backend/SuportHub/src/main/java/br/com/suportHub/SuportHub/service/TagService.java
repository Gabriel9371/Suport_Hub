package br.com.suportHub.SuportHub.service;

import br.com.suportHub.SuportHub.dto.request.CreateTagRequest;
import br.com.suportHub.SuportHub.dto.request.UpdateTagRequest;
import br.com.suportHub.SuportHub.dto.response.TagResponse;
import br.com.suportHub.SuportHub.exception.DuplicateResourceException;
import br.com.suportHub.SuportHub.exception.ResourceNotFoundException;
import br.com.suportHub.SuportHub.mapper.TagMapper;
import br.com.suportHub.SuportHub.model.Tag;
import br.com.suportHub.SuportHub.repository.TagRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Service
public class TagService {

    private final TagRepository tagRepository;
    private final TagMapper tagMapper;

    public TagService(TagRepository tagRepository, TagMapper tagMapper) {
        this.tagRepository = tagRepository;
        this.tagMapper = tagMapper;
    }

    @Transactional
    public TagResponse create(CreateTagRequest request) {

        String normalizedName = request.name().trim();

        if (tagRepository.existsByNameIgnoreCase(normalizedName)) {
            throw new DuplicateResourceException(
                    "Já existe uma tag com esse nome.");
        }

        Tag tag = tagMapper.toEntity(normalizedName);

        Tag savedTag = tagRepository.save(tag);

        return tagMapper.toResponse(savedTag);
    }

    @Transactional(readOnly = true)
    public List<TagResponse> findAll() {
        List<Tag> tags = tagRepository.findAll();
        return tagMapper.toResponseList(tags);
    }

    @Transactional(readOnly = true)
    public TagResponse findById(Long id) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tag não encontrada."));

        return tagMapper.toResponse(tag);
    }

    @Transactional
    public TagResponse update(Long id, UpdateTagRequest request) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tag não encontrada."));

        String normalizedName = request.name().trim();

        if (tagRepository.existsByNameIgnoreCaseAndIdNot(normalizedName, id)) {
            throw new DuplicateResourceException(
                    "Já existe outra tag com esse nome.");
        }

        tagMapper.updateEntity(tag, normalizedName);

        Tag updatedTag = tagRepository.save(tag);

        return tagMapper.toResponse(updatedTag);
    }

    @Transactional
    public void delete(Long id) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tag não encontrada."));

        tagRepository.delete(tag);
    }
}

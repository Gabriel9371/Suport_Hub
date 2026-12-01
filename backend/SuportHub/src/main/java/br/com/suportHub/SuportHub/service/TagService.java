package br.com.suportHub.SuportHub.service;

import br.com.suportHub.SuportHub.dto.request.CreateTagRequest;
import br.com.suportHub.SuportHub.dto.response.TagResponse;
import br.com.suportHub.SuportHub.exception.DuplicateResourceException;
import br.com.suportHub.SuportHub.mapper.TagMapper;
import br.com.suportHub.SuportHub.model.Tag;
import br.com.suportHub.SuportHub.repository.TagRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
                    "Já existe uma tag com esse nome."
            );
        }

        Tag tag = tagMapper.toEntity(request);
        tag.setName(normalizedName);

        Tag savedTag = tagRepository.save(tag);

        return tagMapper.toResponse(savedTag);
    }
}

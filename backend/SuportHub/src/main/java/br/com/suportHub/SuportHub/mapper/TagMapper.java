package br.com.suportHub.SuportHub.mapper;

import br.com.suportHub.SuportHub.dto.response.TagResponse;
import br.com.suportHub.SuportHub.model.Tag;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class TagMapper {

    public Tag toEntity(String name) {
        Tag tag = new Tag();
        tag.setName(name);

        return tag;
    }

    public TagResponse toResponse(Tag tag) {
        return new TagResponse(
                tag.getId(),
                tag.getName());
    }

    public List<TagResponse> toResponseList(List<Tag> tags) {
        return tags.stream()
                .map(this::toResponse)
                .toList();
    }

    public void updateEntity(Tag tag, String name) {
        tag.setName(name);
    }
}

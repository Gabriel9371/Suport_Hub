
package br.com.suportHub.SuportHub.mapper;

import br.com.suportHub.SuportHub.dto.request.CreateTagRequest;
import br.com.suportHub.SuportHub.dto.response.TagResponse;
import br.com.suportHub.SuportHub.model.Tag;
import org.springframework.stereotype.Component;

@Component
public class TagMapper {

    public Tag toEntity(CreateTagRequest request) {
        Tag tag = new Tag();
        tag.setName(request.name());

        return tag;
    }

    public TagResponse toResponse(Tag tag) {
        return new TagResponse(
                tag.getId(),
                tag.getName()
        );
    }
}

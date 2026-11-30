CREATE TABLE tags (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(80) NOT NULL,

    PRIMARY KEY (id),

    CONSTRAINT uk_tags_name UNIQUE (name)
) ENGINE=InnoDB;

CREATE TABLE resource_tags (
    resource_id BIGINT NOT NULL,
    tag_id BIGINT NOT NULL,

    PRIMARY KEY (resource_id, tag_id),

    CONSTRAINT fk_resource_tags_resource
        FOREIGN KEY (resource_id)
        REFERENCES resources(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_resource_tags_tag
        FOREIGN KEY (tag_id)
        REFERENCES tags(id)
        ON DELETE CASCADE,

    INDEX idx_resource_tags_tag (tag_id)
) ENGINE=InnoDB;
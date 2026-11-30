
CREATE TABLE categories (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    parent_id BIGINT,

    PRIMARY KEY (id),

    CONSTRAINT fk_categories_parent
        FOREIGN KEY (parent_id)
        REFERENCES categories(id),

    INDEX idx_categories_parent (parent_id)
) ENGINE=InnoDB;

ALTER TABLE resources
    ADD COLUMN category_id BIGINT NULL;

ALTER TABLE resources
    ADD CONSTRAINT fk_resources_category
        FOREIGN KEY (category_id)
        REFERENCES categories(id);

CREATE INDEX idx_resources_category
    ON resources(category_id);

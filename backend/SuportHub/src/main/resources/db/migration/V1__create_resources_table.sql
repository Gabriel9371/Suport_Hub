
CREATE TABLE resources (
    id BIGINT NOT NULL AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    description VARCHAR(500),
    content TEXT,
    type VARCHAR(30) NOT NULL,
    file_path VARCHAR(255),
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,

    PRIMARY KEY (id)
) ENGINE=InnoDB;

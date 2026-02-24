CREATE TABLE food_item (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           nome VARCHAR(100) NOT NULL,
                           categoria VARCHAR(50),
                           quantidade INT,
                           validade DATE
);
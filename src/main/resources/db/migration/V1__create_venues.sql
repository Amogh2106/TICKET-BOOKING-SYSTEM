CREATE TABLE venues (
        id      BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
        name    VARCHAR(200) NOT NULL,
        city    VARCHAR(100) NOT NULL,
        address VARCHAR(300)
);
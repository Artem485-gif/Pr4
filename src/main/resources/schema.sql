CREATE TABLE IF NOT EXISTS clothes (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    type VARCHAR(30) NOT NULL,
    name VARCHAR(100) NOT NULL,
    size VARCHAR(30),
    clothing_type VARCHAR(50),
    price NUMERIC(10, 2) NOT NULL,
    brand VARCHAR(100),
    quantity INTEGER NOT NULL DEFAULT 0,
    waist_size INTEGER,
    length INTEGER,
    sleeve_type VARCHAR(50),
    collar_size INTEGER,
    season VARCHAR(50),
    has_hood BOOLEAN,
    shoe_size NUMERIC(4, 1),
    material VARCHAR(100)
);

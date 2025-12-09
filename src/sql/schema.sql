CREATE TABLE product (
    id INT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    price NUMERIC(10,2) NOT NULL,
    creation_datetime TIMESTAMP DEFAULT now()
);

CREATE TABLE product_category (
    id INT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    product_id INT NOT NULL,
    CONSTRAINT fk_product FOREIGN KEY (product_id) REFERENCES product(id)
);
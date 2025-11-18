CREATE TABLE IF NOT EXISTS products
(
    product_id varchar(100) primary key,
    title varchar(200),
    description varchar(200),
    price varchar(100),
    discount varchar(50),
    discounted_price varchar(101)
);
CREATE TABLE car (
id SERIAL PRIMARY KEY,
brand VARCHAR(50),
model VARCHAR(50),
price INT
);

CREATE TABLE person (
id SERIAL PRIMARY KEY,
name VARCHAR(50),
age INT,
has_license BOOLEAN,
car_id INT,

CONSTRAINT fk_car FOREIGN KEY (car_id) REFERENCES car(id)
);
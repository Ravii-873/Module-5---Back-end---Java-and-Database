-- EMPLOYEES TABLE
CREATE TABLE employees (
    emp_id SERIAL PRIMARY KEY,
    emp_name VARCHAR(80),
    job_title VARCHAR(30),
    salary DECIMAL,
    hire_date DATE
);


-- CUSTOMERS AND ORDERS TABLE
CREATE TABLE customers (
    cust_id INT UNIQUE,
    cust_name VARCHAR(80)
);

CREATE TABLE orders (
    order_id SERIAL PRIMARY KEY,
    cust_id INT,
    FOREIGN KEY (cust_id) REFERENCES customers(cust_id),
    total_amount DECIMAL,
    order_date DATE
);
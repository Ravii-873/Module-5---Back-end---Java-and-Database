-- EMPLOYEES SEEDS
INSERT INTO employees (emp_name, job_title, salary, hire_date)
VALUES
    ('Alice', 'Manager', 60000, '2020-01-15'),
    ('Bob', 'Developer', 50000, '2019-05-20'),
    ('Charlie', 'Sales', 45000, '2021-03-10'),
    ('Diana', 'Manager', 62000, '2022-02-28'),
    ('Eve', 'Marketing', 48000, '2020-11-12');


-- CUSTOMERS AND ORDERS SEEDS
INSERT INTO customers (cust_id, cust_name)
VALUES
    (101, 'Andrew'),
    (102, 'Bryan'),
    (103, 'Claire');

INSERT INTO orders (cust_id, total_amount, order_date)
VALUES
    (101, 250, '2023-01-05'),
    (102, 300, '2023-02-10'),
    (101, 150, '2023-01-20'),
    (103, 200, '2023-03-15'),
    (102, 350, '2023-02-28');
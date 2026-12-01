-- EMPLOYEES QUERIES

-- 1. Select all employees
SELECT * FROM employees;

-- 2. Select all employees whose salary is greater than 55000
SELECT * FROM employees WHERE salary > 55000;

-- 3. Select all employees who were hired after 2020
SELECT * FROM employees WHERE hire_date >= '2021-01-01';

-- 4. Select all employees whose name begins with 'A'
SELECT * FROM employees WHERE LEFT(emp_name, 1) = 'A';


-- CUSTOMERS AND ORDERS QUERIES

-- 1. Calculate the total number of orders
SELECT COUNT(*) AS num_orders FROM orders;

-- 2. Calculate the total number of orders for each customer
SELECT 
    customers.cust_name, 
    COUNT(order_id) AS num_orders
FROM orders
RIGHT JOIN customers 
    ON orders.cust_id = customers.cust_id
GROUP BY 
    customers.cust_name, 
    customers.cust_id
ORDER BY 
    customers.cust_id ASC;

-- 3. List the average and total order values
SELECT 
    ROUND(AVG(orders.total_amount), 2) AS avg_value,
    ROUND(SUM(orders.total_amount), 2) AS total_value
FROM orders;
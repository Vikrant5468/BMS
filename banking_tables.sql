BEGIN
    EXECUTE IMMEDIATE 'DROP TABLE Accounts';
    EXECUTE IMMEDIATE 'DROP TABLE Customers';
EXCEPTION
    WHEN OTHERS THEN NULL;
END;
/
CREATE TABLE Customers (
    customer_id NUMBER PRIMARY KEY,
    name VARCHAR2(50),
    email VARCHAR2(50),
    phone VARCHAR2(15)
);
CREATE TABLE Accounts (
    account_id NUMBER PRIMARY KEY,
    customer_id NUMBER,
    balance NUMBER(10,2),
    FOREIGN KEY (customer_id) REFERENCES Customers(customer_id)
);
INSERT INTO Customers VALUES (101, 'Rahul Sharma', 'rahul@gmail.com', '9876543210');
INSERT INTO Customers VALUES (102, 'Ansh Saraf', 'ansh@gmail.com', '9988776655');
INSERT INTO Customers VALUES (103, 'Priya Verma', 'priya@gmail.com', '9877012345');
INSERT INTO Accounts VALUES (201, 101, 5000.00);
INSERT INTO Accounts VALUES (202, 102, 8000.00);
INSERT INTO Accounts VALUES (203, 103, 12000.00);
COMMIT;
SELECT * FROM Customers;
SELECT * FROM Accounts;
SELECT c.name, a.account_id, a.balance
FROM Customers c
JOIN Accounts a ON c.customer_id = a.customer_id;

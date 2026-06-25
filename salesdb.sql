-- Script de criação do banco de dados
-- Aluno: Jonathan Rodrigues Feitosa - CB3030822
-- Matéria: CBTSWE1 – ADS 571

CREATE DATABASE IF NOT EXISTS salesdb;

USE salesdb;

CREATE TABLE salesman (
  SALESMAN_ID INT(5)        PRIMARY KEY AUTO_INCREMENT,
  NAME        VARCHAR(30)   NOT NULL,
  CITY        VARCHAR(15),
  COMMISSION  DECIMAL(5,2)
);

CREATE TABLE customer (
  CUSTOMER_ID INT(5)        PRIMARY KEY AUTO_INCREMENT,
  CUST_NAME   VARCHAR(30)   NOT NULL,
  CITY        VARCHAR(15),
  GRADE       NUMERIC(3),
  SALESMAN_ID INT(5),
  FOREIGN KEY (SALESMAN_ID) REFERENCES salesman(SALESMAN_ID)
);

CREATE TABLE orders (
  ORD_NO      INT(5)        PRIMARY KEY AUTO_INCREMENT,
  PURCH_AMT   DECIMAL(8,2),
  ORD_DATE    DATE,
  CUSTOMER_ID INT(5),
  SALESMAN_ID INT(5),
  FOREIGN KEY (CUSTOMER_ID) REFERENCES customer(CUSTOMER_ID),
  FOREIGN KEY (SALESMAN_ID) REFERENCES salesman(SALESMAN_ID)
);

-- Dados iniciais
INSERT INTO salesman VALUES (1, 'João Silva', 'Santos', 0.15);
INSERT INTO salesman VALUES (2, 'Maria Souza', 'Cubatão', 0.12);

INSERT INTO customer VALUES (1, 'Carlos Lima', 'São Paulo', 2, 1);
INSERT INTO customer VALUES (2, 'Ana Costa', 'Santos', 1, 2);

INSERT INTO orders VALUES (1, 1500.00, '2025-01-10', 1, 1);
INSERT INTO orders VALUES (2, 800.50, '2025-01-15', 2, 2);
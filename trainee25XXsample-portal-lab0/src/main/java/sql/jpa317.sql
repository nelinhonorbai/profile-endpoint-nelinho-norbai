/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 * Author:  djo
 * Created: Nov 5, 2024
 */

--1
CREATE USER 'trainee24xxshifu'@'127.0.0.1' IDENTIFIED BY 'da';
CREATE USER 'trainee24xxshifu'@'10.0.8.7' IDENTIFIED BY 'da';
CREATE USER 'trainee24xxshifu'@'172.20.0.1' IDENTIFIED BY 'da';
CREATE USER 'trainee24xxshifu'@'192.168.122.1' IDENTIFIED BY 'da';
--2
GRANT ALL ON trainee24xxshifu_db_grupo_x.* TO 'trainee24xxshifu'@'192.168.122.1';
GRANT ALL ON trainee24xxshifu_db_grupo_x.* TO 'trainee24xxshifu'@'10.0.8.11';
GRANT ALL ON trainee24xxshifu_db_grupo_x.* TO 'trainee24xxshifu'@'127.0.0.1';
GRANT ALL ON trainee24xxshifu_db_grupo_x.* TO 'trainee24xxshifu'@'172.20.0.1';
FLUSH PRIVILEGES;
SHOW GRANTS FOR 'trainee24xxshifu'@'127.0.0.1';
SHOW GRANTS FOR 'trainee24xxshifu'@'192.168.122.1';

--3
EXIT
mysql -utrainee24xxshifu -h192.168.122.1 -pda -P3305
mysql -utrainee24xxshifu -h127.0.0.1 -pda -P3306
mysql -utrainee24xxshifu -hmysqlshared-db-service -pda -P3306
mysql -utrainee24xxshifu -h172.20.0.2 -pda -P3305
CREATE DATABASE trainee24xxshifu_db_grupo_x;

--4
CREATE TABLE trainee24xxshifu_db_grupo_x.user_authenticator
(
    id INT,
    name VARCHAR(50),
    account VARCHAR(50),
    credential VARCHAR(50),
    active CHAR(1),
    profile_code VARCHAR(50)
);

--5 ADICIONAR AS CONSTRAINTS
ALTER TABLE trainee24xxshifu_db_grupo_x.user_authenticator
    ADD PRIMARY KEY PK01 (id);

--6
CREATE TABLE trainee24xxshifu_db_grupo_x.profile
(
    id INT,
    code VARCHAR(50),
    description VARCHAR(50),
    active CHAR(1)
);

--6 add profile constraint
ALTER TABLE trainee24xxshifu_db_grupo_x.profile
    ADD PRIMARY KEY PK02 (code);

ALTER TABLE trainee24xxshifu_db_grupo_x.user_authenticator
    ADD FOREIGN KEY FK01 (profile_code)
    REFERENCES trainee24xxshifu_db_grupo_x.profile (code)
    ON UPDATE CASCADE;
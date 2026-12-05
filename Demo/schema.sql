CREATE DATABASE IF NOT EXISTS laboratory_test_db;
USE laboratory_test_db;

CREATE TABLE IF NOT EXISTS laboratory_tests (
    test_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    test_name VARCHAR(100) NOT NULL,
    test_code VARCHAR(50) UNIQUE NOT NULL,
    test_category VARCHAR(50) NOT NULL,
    sample_type VARCHAR(50) NOT NULL,
    test_price DOUBLE NOT NULL,
    report_delivery_hours INT NOT NULL,
    preparation_instructions VARCHAR(255),
    is_available BOOLEAN NOT NULL
);

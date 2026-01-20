-- création des tables :
CREATE TABLE roles (
    id_roles BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE 
);

CREATE TABLE users (
    id_user BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role_id BIGINT NOT NULL,
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (role_id) REFERENCES roles(id_roles)
);

CREATE TABLE transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    amount DECIMAL(15,2) NOT NULL,
    type ENUM('CREDIT','DEBIT') NOT NULL,
    category ENUM('SALAIRE','ACHAT','VENTE','AUTRE') NOT NULL,
    date DATE NOT NULL,
    status ENUM('EN_ATTENTE','VALIDEE','FINALISEE') DEFAULT 'EN_ATTENTE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id_user)
);

-- données :
INSERT INTO roles (name) VALUES
('ADMIN'),
('MANAGER'),
('COMPTABLE');


INSERT INTO users (name, email, password, role_id, active) VALUES
('Alice Martin', 'alice@example.com', 'pass123', 1, TRUE),
('Bruno Lefevre', 'bruno@example.com', 'pass123', 2, TRUE),
('Claire Dubois', 'claire@example.com', 'pass123', 3, TRUE),
('David Morel', 'david@example.com', 'pass123', 3, TRUE),
('Emma Laurent', 'emma@example.com', 'pass123', 2, TRUE);


INSERT INTO transactions (user_id, amount, type, category, date, status) VALUES
(3, 2500.00, 'CREDIT', 'SALAIRE', '2025-01-05', 'EN_ATTENTE'),
(3, 120.50, 'DEBIT', 'ACHAT', '2025-01-06', 'EN_ATTENTE'),
(4, 300.00, 'DEBIT', 'ACHAT', '2025-01-07', 'VALIDEE'),
(2, 1500.00, 'CREDIT', 'VENTE', '2025-01-08', 'FINALISEE'),
(5, 75.90, 'DEBIT', 'ACHAT', '2025-01-09', 'EN_ATTENTE'),
(3, 500.00, 'CREDIT', 'VENTE', '2025-01-10', 'VALIDEE'),
(1, 200.00, 'DEBIT', 'AUTRE', '2025-01-11', 'FINALISEE'),
(4, 3200.00, 'CREDIT', 'SALAIRE', '2025-01-12', 'EN_ATTENTE'),
(5, 89.99, 'DEBIT', 'ACHAT', '2025-01-13', 'VALIDEE'),
(2, 180.00, 'DEBIT', 'AUTRE', '2025-01-14', 'EN_ATTENTE');

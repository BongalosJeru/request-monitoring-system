-- Reconstructed from the Java queries for a fresh, empty MySQL database.
-- Select request_monitoring_db before importing. No records are included.
CREATE TABLE users (
    username VARCHAR(100) PRIMARY KEY,
    password CHAR(64) NOT NULL,
    name VARCHAR(200) NOT NULL,
    role VARCHAR(40) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE service_requests (
    request_id INT AUTO_INCREMENT PRIMARY KEY,
    requester_name VARCHAR(200) NOT NULL,
    service_type VARCHAR(150) NOT NULL,
    description TEXT,
    date_needed DATE NOT NULL,
    requested_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(50) NOT NULL DEFAULT 'Pending',
    notes TEXT,
    review_date TIMESTAMP NULL DEFAULT NULL,
    is_active TINYINT NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE request_notes (
    note_id INT AUTO_INCREMENT PRIMARY KEY,
    request_id INT NOT NULL,
    note_text TEXT NOT NULL,
    noted_by VARCHAR(200) NOT NULL,
    noted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (request_id) REFERENCES service_requests(request_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

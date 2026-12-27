-- Run as database administrator in private hardware_demo database.
-- Never use a real production DB with this demonstration.
CREATE TABLE IF NOT EXISTS users (
 id CHAR(36) PRIMARY KEY, email VARCHAR(254) UNIQUE NOT NULL,
 userName VARCHAR(30) NOT NULL, passWord VARCHAR(255) NOT NULL
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS ausers (
 id CHAR(36) PRIMARY KEY, email VARCHAR(254) UNIQUE NOT NULL,
 userName VARCHAR(30) NOT NULL, passWord VARCHAR(255) NOT NULL
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS issues (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, userid CHAR(36) NOT NULL,
 issue VARCHAR(255) NOT NULL, description TEXT NOT NULL,
 createdAt DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
 status ENUM('pending','completed') NOT NULL DEFAULT 'pending',
 FOREIGN KEY(userid) REFERENCES users(id)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS messages (
 id CHAR(36) PRIMARY KEY, userid CHAR(36) NOT NULL,
 message TEXT NOT NULL, FOREIGN KEY(userid) REFERENCES users(id)
) ENGINE=InnoDB;
INSERT IGNORE INTO users(id,email,userName,passWord) VALUES
 ('00000000-0000-4000-8000-000000000001','demo.user@example.invalid','Demo User','pbkdf2$210000$dR+mkrTNGE63lLdG96NsNA==$lBiNRKJgwVqc49/QGBOoizn9X9Jvg7hSrW5OoqcCwHY=');
INSERT IGNORE INTO ausers(id,email,userName,passWord) VALUES
 ('00000000-0000-4000-8000-000000000002','demo.admin@example.invalid','Demo Engineer','pbkdf2$210000$YqXNn2K/JJWEbkD51byL+g==$yCvWErf6bq5WPvKgCKxF+oEL8MeL9Co6M2rzcyGHvaM=');
INSERT INTO issues(userid,issue,description,status)
 SELECT '00000000-0000-4000-8000-000000000001','Hardware Repair','Example: screen replacement','pending'
 WHERE NOT EXISTS(SELECT 1 FROM issues WHERE description='Example: screen replacement');
INSERT INTO issues(userid,issue,description,status)
 SELECT '00000000-0000-4000-8000-000000000001','Network Setup','Example: network configured','completed'
 WHERE NOT EXISTS(SELECT 1 FROM issues WHERE description='Example: network configured');

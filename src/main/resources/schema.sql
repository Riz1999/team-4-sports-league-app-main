SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS USERS;
DROP TABLE IF EXISTS ROLES;
DROP TABLE IF EXISTS USERS_ROLES;
DROP TABLE IF EXISTS FIXTURES;
DROP TABLE IF EXISTS USER_STATS;
DROP TABLE IF EXISTS CONTACT_US;
DROP TABLE IF EXISTS FEEDBACK;
DROP TABLE IF EXISTS GALLERY;
DROP TABLE IF EXISTS game_rules;

drop view if exists user_authorities;
drop view if exists user_sport_stat;

CREATE TABLE IF NOT EXISTS USERS (
                                     user_id INT PRIMARY KEY AUTO_INCREMENT,
                                     full_name VARCHAR(255),
                                     email VARCHAR(255) UNIQUE NOT NULL,
                                     password VARCHAR(255) NOT NULL,
                                     enabled BOOLEAN NOT NULL
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS ROLES (
                                     role_id INT PRIMARY KEY AUTO_INCREMENT,
                                     name VARCHAR(45) NOT NULL
) ENGINE=InnoDB;
-- Create USERS_ROLES table
CREATE TABLE IF NOT EXISTS USERS_ROLES (
                                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                           email VARCHAR(50) NOT NULL,
                                           role_id INT NOT NULL
) ENGINE=InnoDB;


CREATE VIEW if not exists user_authorities as
select u.email as email, CONCAT("ROLE_", r.name) as authority
from USERS u
         inner join USERS_ROLES ur on u.email = ur.email
         inner join ROLES r on ur.role_id = r.role_id;

CREATE TABLE IF NOT EXISTS FIXTURES (
                                        game_result_id INT PRIMARY KEY AUTO_INCREMENT,
                                        user1_id INT NOT NULL,
                                        user2_id INT NOT NULL,
                                        sport_name VARCHAR(255) NOT NULL,
                                        player1_score INT DEFAULT 0,
                                        player2_score INT DEFAULT 0,
                                        is_finished BOOLEAN NOT NULL DEFAULT FALSE
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS USER_STATS (
                                          user_stat_id INT PRIMARY KEY AUTO_INCREMENT,
                                          user_id INT NOT NULL,
                                          sport_name VARCHAR (255) NOT NULL,
                                          win_count INT DEFAULT 0,
                                          loss_count INT DEFAULT 0
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS CONTACT_US(
                                         id INT PRIMARY KEY AUTO_INCREMENT,
                                         name VARCHAR(255) NOT NULL,
                                         email VARCHAR(255) NOT NULL,
                                         tel_number VARCHAR(255) NOT NULL ,
                                         created_at timestamp default current_timestamp,
                                            status VARCHAR(50)  DEFAULT 'Pending'

) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS feedback (
                                         id INT PRIMARY KEY AUTO_INCREMENT,
                                         name VARCHAR(20) NOT NULL,
                                         email VARCHAR(50) NOT NULL,
                                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                         feedback_text VARCHAR(100) NOT NULL,
                                            approved BOOLEAN DEFAULT FALSE
) ENGINE = InnoDB;

CREATE TABLE GALLERY (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         filename VARCHAR(255),
                         image_data BLOB,
                         uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                         base64image TEXT   -- or VARCHAR(255)
);

-- Alter the GALLERY table to modify the image_data column
ALTER TABLE GALLERY MODIFY COLUMN image_data MEDIUMBLOB;
ALTER TABLE GALLERY MODIFY base64image LONGTEXT;

CREATE TABLE IF NOT EXISTS game_rules (
                            id INT PRIMARY KEY AUTO_INCREMENT,
                            game_name VARCHAR(2000) NOT NULL,
                            rules TEXT NOT NULL
) ENGINE = InnoDB;

CREATE VIEW IF NOT EXISTS user_sport_stat AS
SELECT
    u.user_id AS user_id,
    u.full_name AS full_name,
    u.email AS email,
    us.sport_name AS sport_name,
    (us.win_count + us.loss_count) AS played_games_count,
    us.win_count AS wins,
    us.loss_count AS losses
FROM
    USERS u
        JOIN
    USER_STATS us ON u.user_id = us.user_id;

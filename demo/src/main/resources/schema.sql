-- SQL schema definitions matching provided ERD

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    user_type VARCHAR(50) NOT NULL,
    balance DOUBLE DEFAULT 100.0
);

CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    admin BOOLEAN DEFAULT FALSE,
    teacher BOOLEAN DEFAULT FALSE,
    student BOOLEAN DEFAULT FALSE
);

CREATE TABLE user_roles (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_user_roles_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_user_roles_role FOREIGN KEY (role_id) REFERENCES roles(id)
);

CREATE TABLE students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    surname VARCHAR(50) NOT NULL,
    phone VARCHAR(12) NOT NULL UNIQUE,
    birthday DATE,
    user_id BIGINT NOT NULL,
    CONSTRAINT fk_students_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE teachers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    surname VARCHAR(50) NOT NULL,
    title VARCHAR(100),
    description TEXT,
    profile_picture_url VARCHAR(255),
    average_rating DOUBLE DEFAULT 0.0,
    total_reviews INT DEFAULT 0,
    student_count INT DEFAULT 0,
    user_id BIGINT NOT NULL,
    CONSTRAINT fk_teachers_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE playlists (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    description TEXT NOT NULL,
    picture_url VARCHAR(255),
    average_rating DOUBLE DEFAULT 0.0,
    total_reviews INT DEFAULT 0,
    price DOUBLE NOT NULL,
    teacher_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,
    CONSTRAINT fk_playlists_teacher FOREIGN KEY (teacher_id) REFERENCES teachers(id),
    CONSTRAINT fk_playlists_category FOREIGN KEY (category_id) REFERENCES categories(id)
);

CREATE TABLE lessons (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    description TEXT NOT NULL,
    video_link VARCHAR(255),
    total_reviews INT DEFAULT 0,
    average_rating DOUBLE DEFAULT 0.0,
    playlist_id BIGINT NOT NULL,
    CONSTRAINT fk_lessons_playlist FOREIGN KEY (playlist_id) REFERENCES playlists(id)
);

CREATE TABLE reviews (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    lesson_id BIGINT NOT NULL,
    comment TEXT,
    rating DOUBLE,
    user_id BIGINT NOT NULL,
    CONSTRAINT fk_reviews_lesson FOREIGN KEY (lesson_id) REFERENCES lessons(id),
    CONSTRAINT fk_reviews_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE favorities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    lesson_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    CONSTRAINT fk_favorities_lesson FOREIGN KEY (lesson_id) REFERENCES lessons(id),
    CONSTRAINT fk_favorities_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE payment_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    playlist_id BIGINT NOT NULL,
    CONSTRAINT fk_payment_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_payment_playlist FOREIGN KEY (playlist_id) REFERENCES playlists(id)
);

CREATE TABLE subscriptions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    start_date TIMESTAMP NOT NULL,
    end_date TIMESTAMP NOT NULL,
    CONSTRAINT fk_subscriptions_user FOREIGN KEY (user_id) REFERENCES users(id)
);

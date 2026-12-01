# Uacademy API — Online Learning Platform Backend

![Uacademy](docs/banner.png)

**Uacademy** is a Spring Boot 3.5 (Java 21) backend service for an online course and video-lesson platform. It supports JWT authentication with OTP verification, student and teacher profiles, categorized playlists, lessons, favorites, reviews, subscriptions, and payments.

---

## Key capabilities

| Feature | Endpoints / Controllers |
| :--- | :--- |
| **Auth & OTP** | Registration, login, and OTP verification (`AuthenticationController`) with JWT security (`SecurityConfig`). |
| **Catalog & Content** | Course categories, playlists, and lessons (`CategoryController`, `PlaylistController`, `LessonController`). |
| **User Engagement** | Favorites, course reviews, and student/teacher profiles (`FavoriteController`, `ReviewController`, `ProfileController`). |
| **Monetization** | Subscriptions and payment endpoints (`SubscriptionController`, `PaymentController`). |
| **OpenAPI & Seed Data** | Pre-configured `DataInitializer`, H2 in-memory console (`/h2-console`), MySQL driver support, and Swagger UI. |

---

## Tech stack

- **Backend:** Java 21, Spring Boot 3.5.11, Spring Web, Spring Data JPA, Spring Security (JWT), Spring Boot Actuator
- **Database:** H2 (default in-memory with `schema.sql`) & MySQL Connector/J
- **API Docs:** SpringDoc OpenAPI (`/swagger-ui.html`, `/v3/api-docs`)

---

## Getting started

```sh
cd demo
./mvnw clean package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

Once running on port `8080`:

- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON:** `http://localhost:8080/v3/api-docs`
- **H2 Console:** `http://localhost:8080/h2-console`

> **Tip:** Avoid special characters in the local folder path when running Maven.

---

## License

This project is licensed under the [MIT License](LICENSE).

# Uacademy Demo Service

This Spring Boot application implements the Uacademy backend API with entities such as Users, Playlists, Lessons, Reviews, Categories, etc. It uses JWT authentication and includes initialization scripts for H2 database.

## Swagger / OpenAPI
Once the application is running (default port 8080), the API documentation is available at:

- Swagger UI: `http://localhost:8080/swagger-ui.html` or `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

You can explore and test all endpoints directly via the web UI.

## Running
Use the provided Maven wrapper to build and run:

```bash
./mvnw clean package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

> ⚠️ Note: avoid special characters in the file path to prevent Maven errors (see workspace path issue).

## Database
By default the app uses an in-memory H2 database with schema initialized from `src/main/resources/schema.sql`. You can connect via the H2 console at `/h2-console`.

## Frontend
A React single‑page app lives in the `frontend/` folder. It offers:

* User login (JWT)
* Category list
* Playlist catalog with details and lesson list
* Profile page showing basic user info

Additional pages/components can be added later (reviews, subscriptions, payments, etc.).

### Quickstart
```bash
cd frontend
npm install        # or `yarn install`
npm start
```

By default the frontend expects the API at `http://localhost:8080/api`. You can change `API_BASE` in `src/App.js` if you run backend on another host/port.

Once running it will open at `http://localhost:3000` and you can interact via the navigation bar.

The UI uses Bootstrap for styling and axios for HTTP calls. Authentication state is kept in a React context; JWT tokens and basic user info are stored in `localStorage`.

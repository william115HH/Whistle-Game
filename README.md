# Whistle Reaction Game

A full-stack reaction-time game built with Java, Spring Boot, HTML, CSS, and JavaScript. Wait for a randomized whistle, react as quickly as possible, and compete for a place on the persistent top-10 personal-best leaderboard.

**[Play Whistle-Game Live](https://whistle-game-tg52.onrender.com/gameInterface.html)**

**[GitHub Repository](https://github.com/william115HH/Whistle-Game)**

> The application runs on Render's free web service and may take approximately one minute to wake up after inactivity.

## Features

- **Reaction-Time Gameplay:** Measures player responses in milliseconds using JavaScript's `performance.now()`.
- **Randomized Whistle:** Plays an audio cue after a randomized waiting period.
- **False-Start Detection:** Rejects reactions made before the whistle.
- **Desktop and Mobile Controls:** Supports Spacebar input and touchscreen interaction.
- **Personal-Best Tracking:** Notifies players when they achieve a new personal record.
- **Top-10 Leaderboard:** Displays each player's fastest recorded reaction.
- **Persistent Storage:** Uses Neon PostgreSQL to preserve scores across application restarts.
- **Input Validation:** Rejects invalid usernames and reaction times through the backend.
- **Error Handling:** Handles failed API requests and audio playback errors.
- **Responsive Interface:** Adapts to desktop and mobile screen sizes.
- **Automated Testing:** Includes 13 JUnit tests.

**Privacy:** Use a nickname. Leaderboard names are publicly visible.

## Tech Stack

| Component | Technologies |
|---|---|
| Backend | Java, Spring Boot 3.2.4 |
| Frontend | HTML5, CSS3, JavaScript |
| Production Database | PostgreSQL (Neon) |
| Local Database | H2 (In-Memory) |
| Database Integration | Spring Data JPA, Hibernate |
| API | RESTful HTTP Endpoints |
| Testing | JUnit 5, Mockito, Spring Boot MockMvc |
| Build Tool | Maven |
| Containerization | Docker |
| Cloud Hosting | Render |

## Screenshots

### Desktop

![Whistle-Game Desktop](docs/screenshots/desktop.png)

### Mobile

![Whistle-Game Mobile](docs/screenshots/mobile.png)

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 21 recommended
- Git
- A modern web browser

The Maven wrapper is included, so a separate Maven installation is not required.

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/william115HH/Whistle-Game.git
```

**2. Navigate to the project directory**

```bash
cd Whistle-Game
```

**3. Start the Spring Boot application**

On macOS or Linux:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

**4. Open the game**

Navigate to:

http://localhost:8080/gameInterface.html

### How to Play

1. Enter a username or nickname.
2. Click **Start**.
3. Wait for the whistle.
4. Press **Spacebar** or tap the reaction button as quickly as possible.
5. View your reaction time and personal-best feedback.
6. Compete for a position on the top-10 leaderboard.

Pressing or tapping before the whistle results in a false start.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/reactions/submit` | Validates and saves a reaction time |
| GET | `/api/reactions/leaderboard` | Returns the top 10 personal-best scores |
| GET | `/api/reactions/personal-best` | Returns a player's fastest recorded reaction |
| GET | `/hello` | Tests backend connectivity |

### Example API Request

Submit a reaction time:

```bash
curl -X POST "http://localhost:8080/api/reactions/submit?userID=William&reactionTime=250"
```

The backend validates submitted usernames and reaction times before saving them.

Valid reaction times range from 1 to 10,000 milliseconds, and usernames are limited to 20 characters after trimming.

## Testing

The project includes **13 automated JUnit tests** covering:

- Backend application startup
- Valid reaction submissions
- Negative reaction-time rejection
- Zero reaction-time rejection
- Minimum reaction-time validation
- Empty username rejection
- Username length restrictions
- Excessive reaction-time rejection
- Repository save interactions
- Leaderboard API responses
- Personal-best retrieval
- Unknown-player handling

Run the test suite using:

```bash
./mvnw test
```

Controller tests use mocked repositories to verify API behavior without requiring a live database.

GitHub Actions automatically builds and tests the application when changes are pushed or pull requests are opened  

## Project Architecture

The application separates frontend interaction, backend request handling, and data persistence.

### Frontend

- Handles gameplay, audio playback, timing, and player interaction.
- Communicates with the backend using JavaScript's Fetch API.
- Displays reaction results, personal-best notifications, and leaderboard rankings.
- Supports responsive layouts for desktop and mobile devices.

### Backend

- Exposes REST endpoints through Spring Boot controllers.
- Validates reaction submissions.
- Uses Spring Data JPA repositories to store and retrieve results.
- Calculates personal-best scores using database queries.

### Database

Whistle-Game uses two database configurations.

**Local Development: H2**

- Runs as an in-memory database.
- Requires no external database credentials.
- Scores reset when the local application stops.

**Production: Neon PostgreSQL**

- Stores player reaction times persistently.
- Preserves leaderboard records across Render restarts and redeployments.
- Uses encrypted database connections.
- Connects to Spring Boot through environment variables.

## Deployment

Whistle-Game is publicly deployed using **Docker, Render, and Neon PostgreSQL**.

### Live Application

**[Play Whistle-Game](https://whistle-game-tg52.onrender.com/gameInterface.html)**

### Deployment Architecture

The deployed application follows this structure:

1. Players access the frontend through Render.
2. Spring Boot serves the frontend and handles REST API requests.
3. Spring Data JPA communicates with Neon PostgreSQL.
4. Reaction times are stored persistently.
5. The leaderboard retrieves each player's fastest recorded reaction.

### Docker

The application uses a multi-stage Dockerfile.

The build stage compiles and packages the Spring Boot application using Maven.

The runtime stage uses Java 21 to execute the packaged application.

### Environment Variables

Production database credentials are configured securely through Render environment variables.

| Variable | Purpose |
|---|---|
| `DATABASE_URL` | PostgreSQL JDBC connection URL |
| `DATABASE_USERNAME` | Neon database username |
| `DATABASE_PASSWORD` | Neon database password |
| `PORT` | Port assigned by Render |

Database credentials are not committed to GitHub.

### Hosting Considerations

The application currently uses Render's free web service.

Because free services can sleep after inactivity, the first request may take approximately one minute to load.

Neon PostgreSQL provides persistent database storage, so leaderboard records remain available even when Render restarts the application.

## Known Limitations

- Reaction times are measured in the browser, so audio and input latency may affect accuracy.
- Players submit reaction times through the API, meaning leaderboard scores are not completely cheat-proof.
- Usernames are not associated with authenticated accounts.
- Free hosting may introduce startup delays.

## Future Improvements

- Implement stronger anti-cheat protections and API rate limiting.
- Add more comprehensive database integration tests.
- Improve audio timing accuracy.
- Introduce unique player accounts.
- Add database migrations and production monitoring.

## Author

**William Hannah**

Computer Science Student | University of Mary Washington

[GitHub Profile](https://github.com/william115HH)
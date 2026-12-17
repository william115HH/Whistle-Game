# Whistle Reaction Game

A full-stack reaction-time game built with **Java, Spring Boot, JavaScript, HTML, and CSS**. Players test their reflexes by responding to a whistle after a randomized delay, compete on a leaderboard, and track their personal-best reaction times.

## Features

- **Reaction-Time Gameplay:** Measures player responses in milliseconds using JavaScript's `performance.now()`.
- **Randomized Whistle:** Plays an audio cue after a randomized waiting period.
- **False-Start Detection:** Rejects reactions made before the whistle.
- **Cross-Platform Controls:** Supports Spacebar input on desktop and touch controls on mobile.
- **Personal-Best Tracking:** Notifies players when they achieve a new personal record.
- **Top-10 Leaderboard:** Displays each player's fastest recorded reaction.
- **Input Validation:** Rejects invalid usernames and reaction times through the backend.
- **Error Handling:** Handles failed API requests and audio playback errors.
- **Responsive Interface:** Adapts to desktop and mobile screen sizes.

## Tech Stack

| Component | Technologies |
|---|---|
| Backend | Java, Spring Boot 3.2.4 |
| Frontend | HTML5, CSS3, JavaScript |
| Database | H2, Spring Data JPA, Hibernate |
| API | RESTful HTTP endpoints |
| Testing | JUnit 5, Mockito, Spring Boot MockMvc |
| Build Tool | Maven |

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 17 or later
- Git
- A modern web browser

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

1. Enter a username.
2. Click **Start**.
3. Wait for the whistle.
4. Press **Spacebar** or tap the reaction button as quickly as possible.
5. View your reaction time and personal-best feedback.
6. Compete for a position on the top-10 leaderboard.

Pressing or tapping before the whistle results in a false start.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/reactions/submit` | Saves a valid reaction time |
| GET | `/api/reactions/leaderboard` | Returns the top 10 personal-best scores |
| GET | `/api/reactions/personal-best` | Returns a player's fastest recorded reaction |
| GET | `/api/reactions/all` | Retrieves all recorded reactions |

### Example API Request

Submit a reaction time:

```bash
curl -X POST "http://localhost:8080/api/reactions/submit?userID=William&reactionTime=250"
```

The backend validates submitted usernames and reaction times before saving them.

## Testing

The project includes **11 automated JUnit tests** covering:

- Backend application startup
- Valid and invalid reaction submissions
- Username and reaction-time validation
- Repository save interactions
- Leaderboard API responses
- Personal-best retrieval
- Unknown-player handling

Run the test suite using:

```bash
./mvnw test
```

## Screenshots

### Desktop

![Whistle Reaction Game Desktop](docs/screenshots/desktop.png)

### Mobile

![Whistle Reaction Game Desktop](docs/screenshots/mobile.png)


## Project Architecture

The application separates frontend interaction, backend request handling, and data persistence.

**Frontend**
- Handles gameplay, audio playback, timing, and player interaction.
- Communicates with the backend using the JavaScript Fetch API.
- Displays reaction results and leaderboard rankings.

**Backend**
- Exposes REST endpoints through Spring Boot controllers.
- Validates reaction submissions.
- Uses Spring Data JPA repositories to store and retrieve results.

**Database**
- Uses an in-memory H2 database during development.
- Aggregates reaction records to calculate each player's fastest score.

**Note:** Because the database is currently in-memory, scores reset when the Spring Boot application restarts.

## Future Improvements

- Deploy the application for public access.
- Replace the in-memory database with persistent storage.
- Add additional automated integration tests.
- Improve audio timing accuracy.
- Introduce unique player accounts for more reliable score tracking.

## Author

**William Hannah**

Computer Science Student | University of Mary Washington
[GitHub](https://github.com/william115HH)
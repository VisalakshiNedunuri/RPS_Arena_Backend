# 🎮 RPS Arena – Backend

A Spring Boot REST API for a Rock Paper Scissors game, featuring random computer moves, winner determination, input validation, and JSON responses.

## 🚀 Features

- Generates random computer choices.
- Accepts player choices: Rock, Paper, or Scissors.
- Determines the winner of each round.
- Validates user input.
- Returns game results through REST APIs.
- Uses JSON for request and response data.

## 🛠️ Tech Stack

- **Language:** Java
- **Framework:** Spring Boot
- **API:** REST API
- **Build Tool:** Maven
- **Testing Tool:** Postman

## 📂 Project Structure

```text
rps-arena-backend/
├── src/main/java/com/games/rpsarena/
│   ├── controller/
│   │   └── GameController.java
│   ├── service/
│   │   └── GameService.java
│   ├── dto/
│   │   ├── GameRequest.java
│   │   └── GameResponse.java
│   └── RpsArenaApplication.java
└── pom.xml
```

## 🔗 REST API

**Play Game**

- **Method:** `POST`
- **Endpoint:** `/api/game/play`
- **Local URL:** `http://localhost:8080/api/game/play`
- **Content-Type:** `application/json`

### Request Body

```json
{
  "userChoice": "ROCK"
}
```

Accepted choices: `ROCK`, `PAPER`, `SCISSORS`

### Sample Response

```json
{
  "userChoice": "ROCK",
  "computerChoice": "SCISSORS",
  "result": "USER_WON",
  "message": "Congratulations! You won!"
}
```

The computer's choice and game result vary because the computer selects its move randomly.

## ▶️ How to Run

1. Clone or download this repository.
2. Import the project into Eclipse as an existing Maven project.
3. Run `RpsArenaApplication.java` as a Spring Boot application.
4. Open Postman and create a `POST` request to `http://localhost:8080/api/game/play`.
5. Select **Body → raw → JSON**, enter a valid request body, and click **Send**.

## 🧩 Project Architecture

- **Controller:** Handles incoming API requests.
- **Service:** Implements game logic and winner determination.
- **DTOs:** Transfer request and response data.

## 🔮 Future Enhancements

- React.js frontend integration.
- Interactive scoreboard and round tracking.
- Match history and leaderboard.

---

**RPS Arena** — *Choose Your Move. Challenge the Computer. Own the Arena.*

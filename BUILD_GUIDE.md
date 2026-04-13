# 🏆 IPL AUCTION SYSTEM — COMPLETE BUILD GUIDE

---

## 📁 FINAL FOLDER STRUCTURE

```
ipl-auction/
├── backend/                          ← Spring Boot Project
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/ipl/auction/
│       │   ├── AuctionApplication.java
│       │   ├── controller/
│       │   │   ├── PlayerController.java
│       │   │   ├── TeamController.java
│       │   │   └── AuctionController.java
│       │   ├── service/
│       │   │   ├── PlayerService.java
│       │   │   ├── TeamService.java
│       │   │   └── AuctionService.java
│       │   ├── repository/
│       │   │   ├── PlayerRepository.java
│       │   │   ├── TeamRepository.java
│       │   │   └── TeamPlayerRepository.java
│       │   ├── model/
│       │   │   ├── Player.java
│       │   │   ├── Team.java
│       │   │   └── TeamPlayer.java
│       │   ├── dto/
│       │   │   ├── PlayerRequest.java
│       │   │   ├── TeamRequest.java
│       │   │   ├── BidRequest.java
│       │   │   └── TeamAnalyticsResponse.java
│       │   ├── exception/
│       │   │   ├── ResourceNotFoundException.java
│       │   │   ├── AuctionException.java
│       │   │   └── GlobalExceptionHandler.java
│       │   └── config/
│       │       ├── CorsConfig.java
│       │       └── DataSeeder.java
│       └── resources/
│           └── application.properties
│
└── frontend/                         ← Static HTML Frontend
    ├── index.html       (Players page)
    ├── teams.html       (Teams page)
    ├── auction.html     (Auction Room)
    ├── analytics.html   (Stats & Analytics)
    ├── css/
    │   └── style.css
    └── js/
        └── api.js
```

---

## ⚙️ PREREQUISITES

| Tool        | Version  | Download                          |
|-------------|----------|-----------------------------------|
| Java JDK    | 17+      | https://adoptium.net              |
| Maven       | 3.8+     | https://maven.apache.org          |
| Any Browser | Latest   | Chrome / Firefox                  |
| VS Code     | Optional | https://code.visualstudio.com     |

---

## 🚀 STEP-BY-STEP SETUP

---

### STEP 1 — Create the Spring Boot Project

**Option A — Using Spring Initializr (Recommended)**

1. Go to: https://start.spring.io
2. Fill in:
   - Project: **Maven**
   - Language: **Java**
   - Spring Boot: **3.2.0**
   - Group: `com.ipl`
   - Artifact: `auction`
   - Packaging: **Jar**
   - Java: **17**
3. Add dependencies:
   - ✅ Spring Web
   - ✅ Spring Data JPA
   - ✅ H2 Database
   - ✅ Validation
   - ✅ Lombok
4. Click **Generate** → Download ZIP → Extract it

**Option B — Manual**
- Create folder: `ipl-auction/backend/`
- Copy `pom.xml` into it

---

### STEP 2 — Copy Backend Files

Copy files into `src/main/java/com/ipl/auction/` following the structure above.

| File | Destination |
|------|-------------|
| AuctionApplication.java | `com/ipl/auction/` |
| Player.java | `com/ipl/auction/model/` |
| Team.java | `com/ipl/auction/model/` |
| TeamPlayer.java | `com/ipl/auction/model/` |
| PlayerRequest.java | `com/ipl/auction/dto/` |
| TeamRequest.java | `com/ipl/auction/dto/` |
| BidRequest.java | `com/ipl/auction/dto/` |
| TeamAnalyticsResponse.java | `com/ipl/auction/dto/` |
| PlayerRepository.java | `com/ipl/auction/repository/` |
| TeamRepository.java | `com/ipl/auction/repository/` |
| TeamPlayerRepository.java | `com/ipl/auction/repository/` |
| PlayerService.java | `com/ipl/auction/service/` |
| TeamService.java | `com/ipl/auction/service/` |
| AuctionService.java | `com/ipl/auction/service/` |
| PlayerController.java | `com/ipl/auction/controller/` |
| TeamController.java | `com/ipl/auction/controller/` |
| AuctionController.java | `com/ipl/auction/controller/` |
| GlobalExceptionHandler.java | `com/ipl/auction/exception/` |
| ResourceNotFoundException.java | `com/ipl/auction/exception/` |
| AuctionException.java | `com/ipl/auction/exception/` |
| CorsConfig.java | `com/ipl/auction/config/` |
| DataSeeder.java | `com/ipl/auction/config/` |
| application.properties | `src/main/resources/` |

---

### STEP 3 — Run the Backend

Open terminal in `ipl-auction/backend/` folder and run:

```bash
# Build + Run
mvn spring-boot:run
```

You should see:
```
✅ Sample data loaded! Visit http://localhost:8080/h2-console to view DB.
```

Backend is running at: **http://localhost:8080**

---

### STEP 4 — Setup Frontend

1. Create folder: `ipl-auction/frontend/`
2. Create subfolders: `css/` and `js/`
3. Copy all HTML files, `css/style.css`, and `js/api.js`

---

### STEP 5 — Run the Frontend

**Option A — Just open in browser:**
```
Double-click: ipl-auction/frontend/index.html
```

**Option B — Use VS Code Live Server (recommended):**
1. Install extension: **Live Server** by Ritwick Dey
2. Right-click `index.html` → **Open with Live Server**
3. Opens at: http://127.0.0.1:5500

---

## 🔌 API REFERENCE

### Players
| Method | URL | Description |
|--------|-----|-------------|
| GET | `/api/players` | Get all players |
| GET | `/api/players?status=AVAILABLE` | Get available players |
| GET | `/api/players?role=BATSMAN` | Filter by role |
| GET | `/api/players/{id}` | Get player by ID |
| POST | `/api/players` | Create player |
| PUT | `/api/players/{id}` | Update player |
| DELETE | `/api/players/{id}` | Delete player |

### Teams
| Method | URL | Description |
|--------|-----|-------------|
| GET | `/api/teams` | Get all teams |
| GET | `/api/teams/{id}` | Get team by ID |
| POST | `/api/teams` | Create team |
| PUT | `/api/teams/{id}` | Update team |
| DELETE | `/api/teams/{id}` | Delete team |

### Auction
| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/auction/bid` | Place a bid |
| GET | `/api/auction/squad/{teamId}` | Get team squad |
| GET | `/api/auction/analytics/top-batsmen?limit=5` | Top batsmen |
| GET | `/api/auction/analytics/top-bowlers?limit=5` | Top bowlers |
| GET | `/api/auction/analytics/teams` | Team analytics |

---

## 🧪 POSTMAN TEST EXAMPLES

### Create a Player
```json
POST http://localhost:8080/api/players
Content-Type: application/json

{
  "name": "Virat Kohli",
  "role": "BATSMAN",
  "basePrice": 20.0,
  "runs": 8000,
  "wickets": 0
}
```

### Create a Team
```json
POST http://localhost:8080/api/teams
Content-Type: application/json

{
  "name": "Mumbai Indians",
  "budget": 85.0
}
```

### Place a Bid
```json
POST http://localhost:8080/api/auction/bid
Content-Type: application/json

{
  "playerId": 1,
  "teamId": 1,
  "bidAmount": 22.5
}
```

---

## 🔍 H2 DATABASE CONSOLE

While backend is running, visit:
```
http://localhost:8080/h2-console
```

Settings:
- JDBC URL: `jdbc:h2:mem:ipldb`
- Username: `sa`
- Password: (leave blank)

Useful SQL:
```sql
SELECT * FROM PLAYERS;
SELECT * FROM TEAMS;
SELECT * FROM TEAM_PLAYERS;
```

---

## 🧠 KEY CONCEPTS EXPLAINED

### 1. Optimistic Locking (Concurrency)
```java
@Version
private Integer version;
```
- Every Player has a `version` number in DB
- When 2 teams bid simultaneously, only 1 wins
- Loser gets `ObjectOptimisticLockingFailureException`
- Handled in `GlobalExceptionHandler` → returns HTTP 409

### 2. @Transactional
```java
@Transactional
public TeamPlayer placeBid(BidRequest request) { ... }
```
- All DB operations in `placeBid` succeed together OR all rollback
- If budget deduction succeeds but TeamPlayer save fails → player stays AVAILABLE

### 3. DTO Pattern
- Request DTOs: `PlayerRequest`, `BidRequest`, `TeamRequest`
- Response DTOs: `TeamAnalyticsResponse`
- Never expose raw JPA entities directly to frontend

### 4. Global Exception Handler
```java
@RestControllerAdvice
public class GlobalExceptionHandler { ... }
```
- All exceptions handled in one place
- Returns clean JSON with status, message, timestamp
- No try-catch needed in controllers

---

## ✅ CHECKLIST BEFORE DEMO / INTERVIEW

- [ ] Backend starts without errors on port 8080
- [ ] H2 console accessible with sample data
- [ ] Can add/edit/delete players via frontend
- [ ] Can add teams via frontend
- [ ] Can place a bid (auction room)
- [ ] Bid validation works (insufficient budget, player sold)
- [ ] Analytics page shows top players & teams
- [ ] Postman tests pass for all endpoints
- [ ] Can explain @Version and @Transactional

---

## 🎯 INTERVIEW TALKING POINTS

**Q: How does your system handle two teams bidding simultaneously?**
> "I use Optimistic Locking with @Version on the Player entity. When two threads try to update the same player, Hibernate checks the version number. The second update fails with ObjectOptimisticLockingFailureException, which I handle in GlobalExceptionHandler returning HTTP 409 Conflict."

**Q: What if the bid succeeds but TeamPlayer save fails?**
> "The entire `placeBid` method is annotated with @Transactional. If any step fails, all database changes are rolled back atomically — the player remains AVAILABLE and the team's budget is not deducted."

**Q: Why use DTOs instead of entities directly?**
> "Entities have JPA annotations and lazy loading — exposing them directly causes serialization issues like LazyInitializationException. DTOs give clean, controlled data shapes for request/response."

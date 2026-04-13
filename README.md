

# 🏏 IPL Auction System

A full-stack Smart IPL Auction System built with Spring Boot & Vanilla JS.

## Features
- Player CRUD with role & stats management
- Team management with budget tracking
- Live Auction Room with bid validation
- Concurrency control using Optimistic Locking (@Version)
- Transaction management (@Transactional)
- Analytics — Top batsmen, bowlers & team performance

## Tech Stack
| Layer | Technology |
|-------|-----------|
| Backend | Java 17, Spring Boot 3.2 |
| Database | H2 (in-memory) + Spring Data JPA |
| Frontend | HTML5, CSS3, Vanilla JavaScript |
| Concepts | REST API, MVC, DTO Pattern, Optimistic Locking |

## Run Locally
```bash
cd backend
mvn spring-boot:run
# Backend starts at http://localhost:8080
# Open frontend/index.html in browser
```

## API Reference
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/players | All players |
| POST | /api/players | Create player |
| POST | /api/auction/bid | Place a bid |
| GET | /api/auction/analytics/teams | Team analytics |

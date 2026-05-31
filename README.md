# Bus Ticket Booker

REST API for checking seat availability and booking tickets on a fixed bus route.

## Route

```
A ──── B ──── C ──── D
```

The route has exactly 4 stops. Journeys can be in either direction between any two stops.

## Getting Started

**Requirements:** Java 17, Maven 3.x

```bash
# Run the app (embedded Tomcat 10 on port 8080)
mvn cargo:run

# Build the WAR
mvn package

# Run all tests
mvn test

# Run a single test class
mvn test -Dtest=ClassName
```

## API

All requests and responses use `Content-Type: application/json`.

### Check Availability

`POST /availability`

```json
{
  "origin": "A",
  "destination": "D",
  "passengerCount": 2,
  "tripType": "FORWARD"
}
```

`tripType` is `FORWARD` or `RETURN`.

**Response**

```json
{
  "available": true,
  "seatNumbers": ["1A", "1B"],
  "pricePerTicket": 150,
  "totalPrice": 300,
  "quoteId": "b3f2a1..."
}
```

When unavailable, `available` is `false`, `seatNumbers` is empty, and `totalPrice` is `0`.

### Reserve Seats

`POST /reserve`

```json
{
  "origin": "A",
  "destination": "D",
  "passengerCount": 2,
  "tripType": "FORWARD",
  "paymentAmount": 300
}
```

`paymentAmount` must exactly match the server-calculated total price, otherwise a `422` is returned.

**Response**

```json
{
  "reservationNumber": "RES-...",
  "seatNumbers": ["1A", "1B"],
  "totalPrice": 300,
  "journeyInfo": {
    "tripType": "FORWARD",
    "origin": "A",
    "destination": "D",
    "departureTime": "08:00 AM",
    "arrivalTime": "12:00 PM"
  }
}
```

### Error Responses

```json
{
  "status": 400,
  "message": "..."
}
```

| Status | Condition |
|--------|-----------|
| `400`  | Invalid stop, same origin/destination, passenger count > 40 |
| `409`  | Not enough available seats |
| `422`  | `paymentAmount` does not match calculated price |

## Pricing

Flat **50 per segment** between adjacent stops.

| Journey | Price |
|---------|-------|
| A → B, B → C, C → D (and reverse) | 50 |
| A → C, B → D (and reverse) | 100 |
| A → D (and reverse) | 150 |

## Schedule

| Trip | Departure | Arrival |
|------|-----------|---------|
| FORWARD | 08:00 AM | 12:00 PM |
| RETURN | 05:00 PM | 09:00 PM |

## Seats

40 seats arranged in 10 rows × 4 columns: `1A` through `10D`. A seat occupied for A→B is available for C→D (segment-level conflict detection).

## Architecture

The application follows a layered architecture:

```
HTTP Request → ExceptionHandlingFilter → Servlet (handler/) → Service (service/) → Repository (repository/)
```

- **Servlets** (`handler/`) — HTTP request/response handlers with JSON serialization
- **Services** (`service/`) — business logic (availability checks, reservation booking)
- **Repository** (`repository/`) — data storage (in-memory `LinkedHashMap` with synchronized access)
- **Utilities** (`utils/`) — pricing, segment routing, journey times
- **Exceptions** — domain-specific exceptions mapped to HTTP status codes

## Data Storage

- **SeatRepository**: In-memory `LinkedHashMap` holding 40 seat objects

## Concurrency & Atomicity

- Seat reservations are atomic: `synchronized` block in `reserveSeats()` ensures only one thread can modify seat state at a time
- Server-side price recalculation prevents payment mismatch attacks
- The `quoteId` from `/availability` is accepted but not validated (could be enhanced for seat hold validation)

## Security Considerations

API key or JWT-based authentication can be used. Rate limiting can be applied, and only HTTPS requests should be allowed.

### Application of API Key Auth

Brief explanation of steps:

1. Create a Set (or Map for key→client name) initialized in AppContextListener
2. The server holds a set of valid keys (loaded from config or environment variables at startup)
3. Create an ApiKeyAuthFilter that intercepts all requests, read the API key in the header from the request and check whether it matches the one in the key store.

### Application of JWT

Brief explanation of steps:

1. Add java-jwt(Auth0) / jjwt(nimbus) dependency
2. Create an AuthService and do generateToken(userId) and validateToken(token)
3. Add a login servlet where user name and password is accepted via POST
4. Add JwtAuthFilter that intercepts all requests and validates the token before passing them to the servlet

## Possible Improvements

- In the Availability API specific seat numbers are displayed to customers, here we can do a temporary hold with a TTL.
- Instead of in Memory since when the server restarts the data gets wiped off we can use something like an H2 database or a simple file-backed store.
- We can add logging (SLF4J).
- When going forward we can move to something like ReentrantReadWriteLock instead of Object LOCK (current version uses a single coarse lock for both reads and writes, A ReadWriteLock would allow concurrent reads (peek) while still serializing writes (reserve), improving throughput)
- JourneyTimeUtil returns fixed strings "08:00 AM" / "12:00 PM" regardless of route, date, or actual schedule. Instead can be improved to return segment to segment time rather than time taken for full trip A-D/ D-A.
- We can add security measures as well. For example → API key or JWT-based authentication can be used. Rate limiting can be applied, and only HTTPS requests should be allowed. Etc
- Even though the client app sends a booking date, we are not using it right now. We can use it later in the reservation model to support separate seat availability for each day and to allow different schedules for each day.

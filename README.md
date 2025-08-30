# Library Management System (Spring Security Demo)

A simple Library Management System built with Spring Boot 3 and Spring Security to demonstrate in-memory authentication, role-based authorization, custom login/logout, access denied handling, and method-level security.

## How to Run
1. **Prerequisites**: Java 17+, Maven 3.9+
2. **Build & Run**:
   ```bash
   mvn spring-boot:run
   ```
3. Open: `http://localhost:8080/`

## Test Users
| Username   | Password    | Roles      |
|-----------:|:-----------:|------------|
| admin      | admin123    | ADMIN      |
| librarian  | lib123      | LIBRARIAN  |
| student    | student123  | STUDENT    |
| guest      | guest123    | GUEST      |

## Endpoints
### Public
- `GET /` home
- `GET /about`
- `GET /login`
- `GET /books/public`

### Student (and above)
- `GET /books`
- `GET /books/{id}`
- `POST /books/{id}/reserve`

### Librarian (and above)
- `POST /books`
- `PUT /books/{id}`
- `GET /reservations`
- `POST /reservations/{id}/approve?approve=true|false`

### Admin (and above)
- `DELETE /admin/books/{id}`
- `GET /admin/users`
- `GET /admin/reports`

## Security Notes
- Passwords are encoded with BCrypt via `PasswordEncoder`.
- Method-level security is enabled with `@EnableMethodSecurity(prePostEnabled = true)`:
  - `@PreAuthorize` used on multiple endpoints.
  - `@PostAuthorize` used on `GET /books/{id}`.
- `Authentication` principal is used in controllers to show the logged-in username (see Thymeleaf header).

## Testing
Run tests:
```bash
mvn test
```

## CSRF
CSRF is disabled for simplicity during testing. Enable and configure tokens for state-changing requests in production.

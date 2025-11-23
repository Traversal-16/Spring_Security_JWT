JWT IMPLEMENTATION – STEP-WISE

Create User entity

Create UserRepository with findByUsername()

Implement UserDetailsService

Create JWT utility class

Create JWT generation method

Create JWT validation method

Create JWT filter extending OncePerRequestFilter

In the filter:

extract token

extract username

validate token

load UserDetails

set authentication in SecurityContext

Register JWT filter in SecurityConfig

Disable session (STATELESS)

Disable CSRF

Allow /login and /register

Secure all other endpoints

Create login controller to generate JWT

Return JWT token in response

Client stores token (localStorage/headers)

Client sends token in Authorization: Bearer <token>

Server validates token on every request

Allow/deny access based on token

No session, no cookies used

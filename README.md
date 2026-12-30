# POWERPLAY — runnable development project

## Included
- Java 21 + Spring Boot REST backend
- JPA repositories and CRUD APIs for the current 17-table database model
- Supabase PostgreSQL connection through environment variables
- A small frontend served by Spring Boot at `http://localhost:8080`
- Franchises dashboard that loads `/api/franchises` from the backend

## Requirements
- JDK 21
- Maven (or the Maven Wrapper if you add/copy `mvnw.cmd` and `.mvn/` from your existing project)
- Internet access to reach Supabase
- Your existing POWERPLAY Supabase project and its 17 tables

## Run in VS Code (Windows)
1. Extract the ZIP.
2. Open the `POWERPLAY_BACKEND` folder in VS Code.
3. Open a PowerShell terminal in that folder.
4. Run:
   ```powershell
   .\RUN-POWERPLAY.ps1
   ```
5. Enter the Supabase database password when prompted. Do not paste it into chat or commit it.
6. Wait until the terminal says `Started PowerplayApplication`.
7. Open `http://localhost:8080`.

If PowerShell says `mvn` is not recognized, copy `mvnw.cmd` and the `.mvn` folder from your previously working backend project into this folder, then run the script again. Alternatively install Maven and add it to PATH.

## API checks
- `http://localhost:8080/api/franchises`
- `http://localhost:8080/api/players`
- `http://localhost:8080/api/tournaments`

## Important
This is the current development foundation, not the finished game. The generic CRUD endpoints are not yet protected by authentication/authorization and must not be deployed publicly as-is. Auction rules, match simulation, secure user registration/login, and production security are still to be implemented. The existing `users` table is not yet linked to Supabase Auth.

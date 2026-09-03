# Book Worm Simple Admin Extension

This extension adds one simple role-based admin dashboard without changing the customer flow.

## 1. Copy the backend files

Copy the supplied files from `book-worm-simple-backend` into the same paths in your backend project. Replace existing files when Windows asks.

New backend files:

- `src/main/java/org/ibm/bookworm/config/AdminSeeder.java`
- `src/main/java/org/ibm/bookworm/controller/AdminController.java`
- `src/main/resources/db/migration/V3__add_user_role.sql`

Updated backend files:

- `src/main/java/org/ibm/bookworm/config/SecurityConfig.java`
- `src/main/java/org/ibm/bookworm/controller/AuthController.java`
- `src/main/java/org/ibm/bookworm/entity/Book.java`
- `src/main/java/org/ibm/bookworm/entity/User.java`
- `src/main/java/org/ibm/bookworm/repository/OrderRepository.java`
- `src/main/java/org/ibm/bookworm/security/JwtFilter.java`
- `src/main/resources/application.yml`

## 2. Add admin settings to the backend `.env`

```env
ADMIN_NAME=Book Worm Admin
ADMIN_EMAIL=admin@bookworm.com
ADMIN_PASSWORD=Admin@123
```

This is a demo password. Use a different password if the project will be deployed publicly.

## 3. Copy the frontend files

Copy the supplied files from `book-worm-simple-frontend` into the same paths in your frontend project.

New frontend file:

- `src/pages/Admin.jsx`

Updated frontend files:

- `src/App.jsx`
- `src/components/Header.jsx`
- `src/pages/Auth.jsx`
- `src/styles.css`

## 4. Restart the backend

Load `.env` in PowerShell and start Spring Boot:

```powershell
Get-Content .env | ForEach-Object {
    if ($_ -match '^\s*([^#][^=]*)=(.*)$') {
        [Environment]::SetEnvironmentVariable($matches[1].Trim(), $matches[2].Trim(), "Process")
    }
}

.\mvnw.cmd clean spring-boot:run
```

Flyway will run `V3__add_user_role.sql`. The application will create or update the configured admin account on startup.

## 5. Restart the frontend

```powershell
npm.cmd run dev
```

## 6. Test the admin flow

Open `http://localhost:5173/login` and use:

```text
Email: admin@bookworm.com
Password: Admin@123
```

Successful admin login redirects to `/admin`. Test:

1. Add a book.
2. Edit its price and stock.
3. Confirm the changes appear in the customer catalogue.
4. Open the Orders tab.
5. Change an order from `PLACED` to `SHIPPED` and then `DELIVERED`.

Normal registration always creates a `MEMBER`; there is no public admin registration.

## Important

- If the backend reports a Flyway error, share the complete terminal error before changing or deleting any migration.
- A book already used in a cart or order cannot be deleted. Set its stock to `0` instead.
- Existing users receive the default `MEMBER` role when migration V3 runs.

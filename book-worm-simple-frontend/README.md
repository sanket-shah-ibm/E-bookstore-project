# Book Worm Frontend

A simple React frontend for the Book Worm Spring Boot backend. It uses plain JavaScript and CSS—there is no TypeScript or Angular.

## Requirements

- Node.js 20 or newer
- The Book Worm backend running on `http://localhost:8080`

## Run on Windows PowerShell

Open PowerShell in the `book-worm-simple-frontend` folder and run:

```powershell
Copy-Item .env.example .env
npm install
npm run dev
```

Then open <http://localhost:5173>.

If PowerShell blocks `npm.ps1`, run the commands through the Windows command shim:

```powershell
npm.cmd install
npm.cmd run dev
```

## Backend URL

The default `.env.example` contains:

```env
VITE_API_BASE_URL=http://localhost:8080/api
```

Change this value in `.env` only if your Spring Boot backend uses another host or port. Restart the frontend after changing `.env`.

## How to test

1. Start the Spring Boot backend first.
2. Start this frontend.
3. Register a user, or log in with an existing account.
4. Open a book, add it to the cart, and enter a delivery address.
5. Use the prefilled demo payment values:
   - Card: `4111 1111 1111 1111`
   - Expiry: `12/30`
   - CVV: `123`
6. Complete the demo payment and check **My Orders**.

No external payment provider is used and no real payment is made.

## Pages included

- Book catalogue with search, category, and format filters
- Book details and related books
- Registration and login using the backend JWT
- Shopping cart and quantity updates
- Delivery address form
- Demo card payment
- Purchase confirmation
- Order history and order cancellation

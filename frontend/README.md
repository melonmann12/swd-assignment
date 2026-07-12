# Baking Store - Frontend

This is the React + Vite + TypeScript frontend for the SWD392 Baking Ingredients and Equipment Online Shopping System assignment.

## Getting Started

### 1. Install Dependencies

Ensure you have Node.js installed, then run:

```bash
npm install
```

### 2. Configure VITE_API_BASE_URL

Create a local environment file by copying the template:

```bash
cp .env.example .env
```

Open `.env` and verify the variable points to your backend:

```env
VITE_API_BASE_URL=http://localhost:8080/api
```

### 3. Run Development Server

Start Vite's development server locally:

```bash
npm run dev
```

The application will be accessible at: [http://localhost:5173](http://localhost:5173)

### 4. Build Production Bundle

To build the static production assets:

```bash
npm run build
```

The compiled output will be generated inside the `dist/` directory, ready to be served by any static file host.

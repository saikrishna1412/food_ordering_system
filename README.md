# BiteBuddy - Online Food Ordering System (Full-Stack)

BiteBuddy is a responsive, feature-rich Online Food Ordering System. It is built with a **React.js** frontend, a **Spring Boot** REST API backend, and a **MySQL** database. It includes a dark-themed user interface, shopping cart functionality, simulated payment gateways, active order timelines, and an administrative CRUD dashboard.

---

## Technical Stack
- **Frontend:** React.js, Vite, Vanilla CSS System (responsive grids, flexbox, glassmorphic inputs)
- **Backend:** Java 17, Spring Boot 3, Spring Data JPA, JWT Token Interceptors, BCrypt Encryption
- **Database:** MySQL 8

---

## Project Structure
```text
food-ordering-system/
├── backend/                  # Spring Boot REST API
│   ├── src/main/java/        # Clean architecture layers (entity, repository, service, controller)
│   ├── src/main/resources/   # Server configurations and database links
│   └── pom.xml               # Maven configuration
├── frontend/                 # React SPA
│   ├── src/                  # React components, context providers, and page views
│   ├── App.css               # Central premium styling (slate-dark design system)
│   ├── index.html            # Entry HTML mounting page
│   ├── package.json          # Node dependencies
│   └── vite.config.js        # Vite configurations
└── db/
    └── schema.sql            # Core SQL schema creation script
```

---

## Quick Start Guide

### 1. Database Setup (MySQL)
1. Ensure your local MySQL server is running (default port `3306`).
2. Log into your MySQL CLI or tool (like phpMyAdmin or DBeaver) and run the database initialization script located at:
   [db/schema.sql](file:///C:/Users/DELL/.gemini/antigravity-ide/scratch/food-ordering-system/db/schema.sql)
   *Or you can simply create a database named `bitebuddy_db`. The Spring Boot backend uses `ddl-auto=update` and will automatically generate all tables and indices if they do not exist!*
3. By default, the backend connects using the username `root` and an **empty password**. If your local database uses a password, open the configuration file and update the credentials:
   [application.properties](file:///C:/Users/DELL/.gemini/antigravity-ide/scratch/food-ordering-system/backend/src/main/resources/application.properties#L6-L8)
   ```properties
   spring.datasource.username=YOUR_MYSQL_USERNAME
   spring.datasource.password=YOUR_MYSQL_PASSWORD
   ```

### 2. Run Backend (Spring Boot)
To run the Spring Boot API, compile and start the application. If you have Maven installed in your terminal, run:
```bash
cd backend
mvn clean spring-boot:run
```
*Note: If you are using an IDE like IntelliJ IDEA or VS Code, you can simply open the `backend` folder as a project and run `FoodOrderingSystemApplication.java`.*

The REST API will launch on **`http://localhost:8080`**.

### 3. Run Frontend (React.js)
1. Open a new terminal window and navigate to the frontend folder:
   ```bash
   cd frontend
   ```
2. Install the node packages:
   ```bash
   npm install
   ```
3. Launch the local Vite development server:
   ```bash
   npm run dev
   ```

Open your browser and navigate to **`http://localhost:5173`**.

---

## Default Accounts (Automated Seed Data)
Upon startup, if the database is empty, the Spring Boot seeder will populate the system with three mock restaurants (Burger Bistro, Bella Italia, Wok & Roll), menu items, and two default testing profiles:

| Account Type | Username | Password | Email | Role |
| :--- | :--- | :--- | :--- | :--- |
| **Customer** | `customer` | `customer123` | `customer@bitebuddy.com` | `CUSTOMER` |
| **Admin** | `admin` | `admin123` | `admin@bitebuddy.com` | `ADMIN` |

---

## Core Features & Walkthrough

1. **Browsing Menus**: Search and sort restaurants using categories like *Burgers*, *Italian*, or *Asian*.
2. **Shopping Cart & Conflict Alerts**: Add dishes to your cart. Adding an item from a different restaurant will trigger an alert asking if you'd like to clear your current basket.
3. **Mock Checkout**: Enter a delivery address and place an order. A progress loader simulates transaction processing.
4. **Order History & Status Timeline**: Track active orders through a custom timeline graphic (Placed &rarr; Cooking &rarr; On Way &rarr; Arrived).
5. **Administrative Controls**: 
   - Manage the status of active orders (dispatching or preparing).
   - Full CRUD actions on menu items (changing price, details, categories, and in-stock toggles).

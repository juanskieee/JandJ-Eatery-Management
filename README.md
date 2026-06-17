# J&J Eatery Management System

> A desktop-based application designed to streamline operations for an eatery or small restaurant, with distinct interfaces for customers and cashiers.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-007396?style=flat&logo=openjdk&logoColor=white)
![NetBeans](https://img.shields.io/badge/NetBeans_IDE-1B6AC6?style=flat&logo=apache-netbeans-ide&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat&logo=mysql&logoColor=white)
![Apache Ant](https://img.shields.io/badge/Apache_Ant-A81C7D?style=flat&logo=apache&logoColor=white)

---

## Overview

The J&J Eatery Management System digitizes the ordering process, enabling better tracking of menu items and simplified financial reporting. By separating the customer-facing interface from the cashier backend, the system ensures a smoother workflow during peak business hours.

---

## Key Features

- **Customer Interface** — Interactive menu display allowing customers to view Filipino dishes and place orders with visual imagery.
- **Cashier Interface** — Dedicated module for staff to process orders, manage transactions, and track daily sales.
- **Database Integration** — Structured database storing menu data, transaction logs, and customer orders.
- **Inventory Management** — Tracks the availability status of menu items in real time.
- **Visual Menu** — Supports dish imagery for a visually appealing customer experience.

---

## Technical Implementation

| Layer | Technology |
|---|---|
| Language | Java (Swing/AWT/JavaFX for UI) |
| IDE | NetBeans IDE |
| Build System | Apache Ant (`build.xml`) |
| Database | MySQL via JDBC (`DBConnection.java`) |

### Architecture

- `newmenu/` — Core application logic including `CustomerEnd` and `CashierEnd` GUI components.
- `src/Food/` — Resource directory for menu item images (Adobo, Sinigang, Sisig, etc.).

---

## Project Structure

```
/
├── src/
│   ├── newmenu/
│   │   ├── Newmenu.java         # Entry point / primary controller
│   │   ├── CashierEnd.java      # Order processing and transaction management
│   │   ├── CashierEnd.form      # NetBeans GUI form for cashier interface
│   │   ├── CustomerEnd.java     # Customer-facing menu and ordering logic
│   │   ├── CustomerEnd.form     # NetBeans GUI form for customer interface
│   │   └── DBConnection.java    # Database connectivity and SQL execution
│   └── Food/                    # Menu item image assets
└── nbproject/                   # NetBeans project metadata and configuration
```

---

## How to Run

1. **Prerequisites** — Install the Java Development Kit (JDK) and NetBeans IDE.
2. **Database Setup** — Start a MySQL server and update the connection strings in `DBConnection.java` to match your local environment.
3. **Open Project** — Open the project folder in NetBeans IDE.
4. **Build** — Use the included `build.xml` with Apache Ant to compile the source code.
5. **Execute** — Run `Newmenu.java` to launch the application.

---

## Credits

Developed by **Juan Carlos Garcia**.

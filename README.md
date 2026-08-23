# InventoryManagement

Software Design & Architecture (SDA) project: a **Java Swing inventory / POS** application with layered **Business_Logic** services (login, products, stock, suppliers, reports, users), MySQL persistence via a singleton `DBHandler`, and supporting design docs/PDFs. Includes earlier banking OOP samples and alternate UI prototypes.

**Team rolls referenced:** 22i-2327, 22i-2366, 22i-0721

---

## Overview

The main deliverable lives under:

`SDA/SDA_Project/22i-2327_22i-2366_22i-0721_Main_Project/UI/`

It follows a service-oriented Swing architecture:

- **UI panels** for login, dashboard, product CRUD/search, categories, stock in/out, low stock, suppliers, users, reports
- **Business_Logic** interfaces + `*Impl` classes (`LoginService`, `ProductService`, `StockService`, `SupplierService`, `UserService`, `ReportsService`)
- **db/DBHandler** - JDBC singleton to MySQL schema `INVENTORY_MANAGEMENT`

Additional trees:

- `SDA/Java_Swing_Screen/POSSystemUI.java` - POS UI prototype
- `SDA/SDA_Project/InventoryManagementSystem/...` - alternate package layout (`com.inventory.*`)
- `SDA/SDA_Project/Simple UI/` - simplified panel set
- `SDA/i222327_B/` - banking `AccountManagementSystem` exercise
- Design PDFs (`D1`-`D5`, class diagram, rubrics)

---

## Features

- Role-aware login (`LoginService.validateCredentials`)
- Product & category management with duplicate checks and ID gap handling
- Stock inflow/outflow + low-stock / reorder models
- Supplier and user administration panels
- Reports service + dashboard home
- MySQL connectivity (`jdbc:mysql://localhost:3306/INVENTORY_MANAGEMENT`)

---

## Repository structure

```text
InventoryManagement/
└── SDA/
    ├── Class Diagram.pdf | D1.pdf ... D5.pdf | Rubric.jpg | Main_Stitch_B.pdf
    ├── AccountManagementSystem.java
    ├── Java_Swing_Screen/POSSystemUI.java
    ├── i222327_B/src/banking/...
    └── SDA_Project/
        ├── 22i-2327_22i-2366_22i-0721_Main_Project/
        │   └── UI/
        │       ├── Main.java
        │       ├── db/DBHandler.java
        │       ├── Business_Logic/   # *Service, *Impl, models
        │       └── ui/               # *Panel, MainFrame, StyleConstants
        ├── InventoryManagementSystem/.../src/com/inventory/...
        └── Simple UI/UI/...
```

---

## Build / run

### Prerequisites

- JDK 11+ (or the JDK used by the IntelliJ modules)
- MySQL Server with database `INVENTORY_MANAGEMENT`
- MySQL Connector/J on the classpath

### Configure DB

Edit `UI/db/DBHandler.java` (defaults shown in source):

```text
URL:  jdbc:mysql://localhost:3306/INVENTORY_MANAGEMENT?...
USER / PASS: update from the hardcoded lab values before sharing
```

Create tables to match what `*ServiceImpl` classes expect (products, categories, users, stock movements, suppliers). Apply your team's SQL script if available outside this tree.

### Run (IntelliJ)

1. Open `.../22i-2327_22i-2366_22i-0721_Main_Project` (or the `.iml` module).
2. Set `UI.Main` as the application entry point.
3. Run - `Main` maximizes `MainFrame` on the EDT.

### Run (CLI sketch)

```bash
javac -cp ".;mysql-connector-j.jar" UI/Main.java UI/db/*.java UI/Business_Logic/*.java UI/ui/*.java
java -cp ".;mysql-connector-j.jar" UI.Main
```

(Adjust packages/paths to match your working directory.)

---

## Usage

1. Launch the app → **LoginPanel** authenticates via `LoginService`.
2. Use **ProductManagementPanel** / Add / Update / Delete / Search panels for catalog work.
3. Record stock changes in **StockInflowPanel** / **StockOutflowPanel**; monitor **LowStockPanel**.
4. Manage **SupplierPanel** and **UserManagementPanel** as permitted by role.
5. Open **ReportsPanel** / **DashboardPanel** for summaries.

---

## Extending

- Move DB credentials to environment variables or a config file (do not commit secrets).
- Extract a shared domain JAR used by both `Main_Project` and `InventoryManagementSystem` trees.
- Add integration tests against an ephemeral MySQL/Testcontainers instance.
- Flesh out POS checkout flow from `POSSystemUI` into the main service layer.

---

## License

SDA course project - keep credentials private; follow team and university IP rules.

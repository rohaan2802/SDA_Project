# Inventory Management System (SDA) — Java Swing POS and Banking Lab

Software Design & Architecture project: a **layered Java Swing inventory system** (login, products, stock, suppliers, users, reports) persisted in MySQL via a singleton JDBC `DBHandler`, plus a pharmacy **POS prototype**, an in-memory **PakTrust Bank** console, NetBeans/IntelliJ module trees, and SDA design PDFs.

**Author:** Mohammad Rohaan · **Roll:** 22I-2327 · **Team rolls:** 22i-2327, 22i-2366, 22i-0721 · **GitHub:** [rohaan2802](https://github.com/rohaan2802)

---

## Table of contents

1. [Problem and context](#problem-and-context)
2. [Features](#features)
3. [Architecture](#architecture)
4. [Algorithms and domain rules](#algorithms-and-domain-rules)
5. [File-by-file reference](#file-by-file-reference)
6. [I/O, JDBC, and schema usage](#io-jdbc-and-schema-usage)
7. [Tech stack](#tech-stack)
8. [Repository structure](#repository-structure)
9. [Build and run](#build-and-run)
10. [Usage](#usage)
11. [Constants](#constants)
12. [Results](#results)
13. [Limitations](#limitations)
14. [How to extend](#how-to-extend)
15. [Author](#author)

---

## Problem and context

The SDA course deliverable is a **desktop inventory / POS** application: staff authenticate, maintain a product catalog and categories, record stock in/out, watch low stock, manage suppliers and users, and print textual reports. Persistence is **MySQL** schema `INVENTORY_MANAGEMENT`.

This extract contains the **interfaces and core types** plus `Main`, `DBHandler`, and two large standalone UIs (`POSSystemUI`, `AccountManagementSystem`). The GitHub tree (`TREE.txt`) holds the full `*Impl` services, every `*Panel.java`, `Sql_File.sql`, and an older `com.inventory.*` NetBeans project.

Three parallel code lines exist:

| Line | Location (TREE) | Role |
|------|-----------------|------|
| **Main project** | `SDA/SDA_Project/22i-2327_22i-2366_22i-0721_Main_Project/UI/` | Service interfaces + Swing `inventory.ui.*` |
| **POS prototype** | `SDA/Java_Swing_Screen/POSSystemUI.java` | MedPharm checkout UI (no JDBC) |
| **Banking OOP** | `SDA/i222327_B/` and flattened `AccountManagementSystem.java` | Console savings/checking |

---

## Features

### Main inventory app (`UI.Main` → `inventory.ui.MainFrame`)

- System look-and-feel; frame **MAXIMIZED_BOTH**.
- Singleton JDBC: `jdbc:mysql://localhost:3306/INVENTORY_MANAGEMENT`.
- `LoginService.validateCredentials` / `isUserActive`.
- Product CRUD with **duplicate name check**, **ID gap reuse** (`findAvailableProductId`), **ID shift after delete**.
- Categories: names, name→id map, product counts, auto-increment reset.
- Search + prefix suggestions.
- Stock inflow/outflow, low-stock / reorder models (TREE: `StockService*`, `LowStockItem`, `ReorderRequest`).
- Suppliers, users, reports (`generateStockReport`, `generatePurchaseReport(start, end)`).

### MedPharm POS (`POSSystemUI`)

- Split pane: medicine entry + cart table | invoice preview.
- Sample rows (CEDROX, ASIX, TEROXIA, ADVIL, PANADOL).
- Totals: `Amount` column 5 summed; discount %; net; cash − net = balance.
- F4 print, Delete removes row; dark-mode toggle.
- Invoice text branded **Lloyd's Pharmacy / UMT Lahore / MedPharmaware**.
- Menu stubs: Medicine, Administration, Stocking, Daily Sale, Lock (message “not implemented”).
- `searchMedicine()` fills **random dummy** id/price (no database).

### PakTrust Bank (`AccountManagementSystem`)

- Admin: open/close accounts, interest rate, list accounts/deductions, **advance month** (reset checking free-tx counters).
- Customer: deposit, withdraw, transfer, statement, zakat, interest.
- Savings: zakat 2.5% if balance ≥ 20,000; interest `balance * interestRate / 100` (default rate **2.5%**).
- Checking: **2 free transactions/month**, then **fee 10**; overdraft up to **balance + 5000**.

---

## Architecture

```
                    UI.Main
                       │  SwingUtilities.invokeLater
                       ▼
              inventory.ui.MainFrame  (TREE)
                       │
     ┌─────────────────┼──────────────────┐
     ▼                 ▼                  ▼
 LoginPanel      Product*Panel      Stock*Panel …
     │                 │                  │
     ▼                 ▼                  ▼
 LoginService     ProductService     StockService …   (interfaces in this copy)
     │                 │                  │
     ▼                 ▼                  ▼
 LoginServiceImpl ProductServiceImpl …    (TREE only)
                       │
                       ▼
              UI.db.DBHandler.getInstance().getConnection()
                       │
                       ▼
              MySQL INVENTORY_MANAGEMENT
```

**`DBHandler`:** private ctor; `synchronized getInstance()`; **new `DriverManager.getConnection` per `getConnection()` call** (not a pooled long-lived connection). `Main` prints the connection once for a smoke test.

**POSSystemUI** is a single `JFrame` with no service layer — in-memory `DefaultTableModel` only.

**Bank:** `Bank` holds `Map<Integer,Customer>` and `Map<Integer,Account>`; `ConsoleUI` is the menu; `Account` is abstract; `SavingsAccount` / `CheckingAccount` override deposit/withdraw/transfer/zakat.

---

## Algorithms and domain rules

### Product IDs (`ProductService`)

- `findAvailableProductId()` — reuse holes after deletions (implementation in `ProductServiceImpl` on GitHub).
- `shiftProductIdsAfterDelete(deletedId)` — compact IDs so the UI dropdown stays contiguous.
- `isProductNameDuplicate(name)` before `saveProduct`.
- `resetCategoryAutoIncrement()` — realign MySQL AUTO_INCREMENT after category deletes (comment: “like original CategoryPanel”).

### POS totals (`calculateTotals`)

```
total = Σ tableModel[row][5]           // Amount column
discountAmount = total * (percent/100)
netTotal = total - discountAmount
balance = cash - netTotal              // if cash field non-empty
```

`addItemToTable`: `amount = qty * price`. Starting `billNumber = 2210`; incremented after a “print”.

### Banking

- Account numbers start at **`nextAccountNumber = 1001`**.
- Opening deposit logged as `Transaction("Opening Deposit", …)`.
- `CheckingAccount.applyTransactionFee`: increment `usedTransactions`; if `> 2`, subtract 10 and record deduction.
- `SavingsAccount.calculateZakat`: `zakat = balance * 2.5 / 100` when `balance >= 20000`.
- Transfers: source `makeWithdrawal`-style debit then `toAccount.receiveTransfer`.

---

## File-by-file reference

### This working copy

| File | Package / type | API / behavior |
|------|----------------|----------------|
| `Main.java` | `UI.Main` | `UIManager.getSystemLookAndFeelClassName()`; `new MainFrame()`; maximize; `DBHandler.getInstance().getConnection()` |
| `DBHandler.java` | `UI.db.DBHandler` | Singleton; URL/USER/PASS; `getConnection()` |
| `LoginService.java` | interface | `validateCredentials(user, pass) → role or null`; `isUserActive` |
| `Product.java` | POJO | `productId, productName, categoryId, price, stockQuantity` + getters/setters |
| `ProductService.java` | interface | Categories, `saveProduct`, duplicate check, ID gap, delete+shift, search, suggestions, `loadProductById`, `updateProduct` (price/name/category; **stock not in update signature**) |
| `ReportsService.java` | interface | `generateStockReport()`; `generatePurchaseReport(startDate, endDate)` — both return **String** (text report) |
| `POSSystemUI.java` | default package `JFrame` | MedPharm POS; `main` at bottom of file |
| `AccountManagementSystem.java` | default package | Entire bank: `Bank`, `ConsoleUI`, `Customer`, `Account`, `SavingsAccount`, `CheckingAccount`, `Transaction`, `Deduction` |

### GitHub TREE (complete main project)

**Business_Logic:** `LoginServiceImpl`, `ProductServiceImpl`, `StockService` / `Impl`, `SupplierService` / `Impl`, `UserService` / `Impl`, `ReportsServiceImpl`, models `User`, `Supplier`, `StockInflow`, `StockOutflow`, `LowStockItem`, `ReorderRequest`.

**UI panels:** `LoginPanel`, `HomePanel`, `DashboardPanel`, `MainFrame`, `ProductManagementPanel`, `AddProductPanel`, `UpdateProductPanel`, `DeleteProductPanel`, `ProductSearchPanel`, `CategoryPanel`, `StockManagementPanel`, `StockInflowPanel`, `StockOutflowPanel`, `LowStockPanel`, `SupplierPanel`, `UserManagementPanel`, `ReportsPanel`, `StyleConstants`, `ProductUpdateListener`.

**DB:** `lib/Sql_File.sql`, `mysql-connector-j-9.5.0.jar`.

**Alternate NetBeans app:** `com.inventory.model.{Branch,Product,Sale,User,Vendor}` and `com.inventory.ui.*` plus `Constants`, `DatabaseConnection`.

**Design docs:** `Class Diagram.pdf`, `D1.pdf`–`D5.pdf`, `Main_Stitch_B.pdf`, `TerraNex_Technologies_B.pdf`, use-case PNG, presentation PPTX.

---

## I/O, JDBC, and schema usage

### JDBC (`DBHandler.java`)

```
URL  = jdbc:mysql://localhost:3306/INVENTORY_MANAGEMENT?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
USER = root
PASS = root123
```

Change these before any public push. `Sql_File.sql` on GitHub defines tables consumed by `*Impl` (products, categories, users, stock movements, suppliers). This extract does not include the SQL file; infer columns from the Java types:

**`Product` row:** `productId INT`, `productName`, `categoryId`, `price DOUBLE`, `stockQuantity INT`.

**Login:** username + password → role string; active flag.

**Reports:** stock snapshot text; purchases between two date strings (`yyyy-MM-dd` style expected by the impl).

### POS tables (in-memory)

Main grid columns: `Stock No, Brand_name, Medicine_Type, Quantity, Price_Per Item, Amount, Stock, Exp_Date, Type`.

Invoice print is a `StringBuilder` shown in a `JOptionPane` (not a real printer API).

### Bank I/O

Console `Scanner`; timestamps `yyyy-MM-dd HH:mm:ss`. No files.

---

## Tech stack

Java (Swing, AWT), JDBC MySQL Connector/J 9.5.0, IntelliJ `.iml` / Eclipse banking module, NetBeans `build.xml` for the older inventory, JDK 11+ recommended.

---

## Repository structure

```
InventoryManagement/
├── Main.java
├── DBHandler.java
├── LoginService.java
├── Product.java
├── ProductService.java
├── ReportsService.java
├── POSSystemUI.java
├── AccountManagementSystem.java
└── SDA/                                    # GitHub TREE
    ├── Java_Swing_Screen/POSSystemUI.java
    ├── AccountManagementSystem.java
    ├── i222327_B/src/banking/*.java
    └── SDA_Project/
        ├── 22i-2327_22i-2366_22i-0721_Main_Project/UI/{Main,db,Business_Logic,ui}
        ├── InventoryManagementSystem/.../src/com/inventory/...
        └── Simple UI/UI/ui/*.java
```

---

## Build and run

### Prerequisites

- JDK 11+
- MySQL with database `INVENTORY_MANAGEMENT` and `lib/Sql_File.sql` applied
- `mysql-connector-j-9.5.0.jar` on the classpath

### IntelliJ (main project)

Open `…/22i-2327_22i-2366_22i-0721_Main_Project`, run `UI.Main`.

### CLI sketch (packages must match directory layout)

```bash
javac -cp ".;mysql-connector-j-9.5.0.jar" UI/Main.java UI/db/*.java UI/Business_Logic/*.java
java  -cp ".;mysql-connector-j-9.5.0.jar" UI.Main
```

### POS prototype (no DB)

```bash
javac POSSystemUI.java
java POSSystemUI
```

### Bank console

```bash
javac AccountManagementSystem.java
java AccountManagementSystem
```

---

## Usage

**Inventory:** login → dashboard/home → product add/update/delete/search → categories → stock in/out → low stock → suppliers → users → reports.

**POS:** enter customer name; Search (dummy fill) or type qty/price; Add; set discount % and cash; F4 to preview invoice; confirm to reset cart. `billNumber` becomes the next customer id field.

**Bank:** option 1 open customer (must open savings and/or checking + initial deposit); option 3 login by customer ID; option 8 advance month for checking fees.

---

## Constants

| Name | Value | Where |
|------|-------|--------|
| JDBC URL host/db | `localhost:3306/INVENTORY_MANAGEMENT` | `DBHandler` |
| JDBC user/pass | `root` / `root123` | `DBHandler` |
| POS size | 1400×900 | `POSSystemUI` |
| Split divider | 900 px | POS |
| `billNumber` start | 2210 | POS |
| Header color (light) | RGB(70,130,180) steel blue | POS |
| Bank name | `"PakTrust Bank"` | AMS `main` |
| Owner | `"Mr. Ahmad Khan"` | AMS |
| First account no. | 1001 | `Bank` |
| Savings interest | 2.5% | `SavingsAccount` |
| Zakat nisab | 20,000 | savings |
| Zakat rate | 2.5% | savings |
| Checking free tx | 2 / month | checking |
| Checking fee | 10 | checking |
| Overdraft | +5000 | checking |

---

## Results

No captured screenshots in this extract. Design PDFs (`D1`–`D5`, class diagram) and `Presentation SDA.pptx` on GitHub are the graded evidence. POS ships with five demo cart lines (e.g. CEDROX amount `105.36`).

---

## Limitations

- **Credentials hardcoded** (`root123`).
- This clone **lacks `*Impl` and SQL** — `Main` will not compile without `inventory.ui.MainFrame` and service implementations.
- POS search is **random data**; menus are stubs; no persistence.
- Bank `displayBankDetails` prints `bank.getClass()` (the class object), not `bankName`.
- Savings and checking can share the same numeric id in `openAccount` (both constructed with `accNo`).
- `ProductService.updateProduct` does not take stock (stock goes through `StockService` on GitHub).
- Two competing UIs (`Simple UI` vs `Main_Project`) can drift.

---

## How to extend

- Move JDBC secrets to env vars / `.env` (never commit).
- Connection pool (`HikariCP`) instead of a new connection per `getConnection()`.
- Wire POS checkout to `ProductService` stock outflow.
- Unify `com.inventory.*` and `Business_Logic` packages.
- JUnit + Testcontainers MySQL for `ProductServiceImpl`.

---

## Author

**Mohammad Rohaan**  
Student ID: **22I-2327**  
GitHub: **rohaan2802**  
Team: 22i-2327, 22i-2366, 22i-0721 · Software Design & Architecture.

Keep database passwords out of public forks. Academic project — follow the SDA rubric in `Rubric.jpg` / `D*.pdf`.

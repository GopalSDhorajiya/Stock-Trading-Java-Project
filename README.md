# Stock-Trading-Java-Project

A Core Java console-based stock trading simulation application with background price generation, file-based persistence, and thread-safe repository access.

---

## Project Architecture

The project follows a layered architecture with clear separation of concerns:

```text
src/
├── Main.java                       # Application entry point
├── TradingApplication.java         # Console UI and user interaction flow
├── Config/
│   └── AppConfig.java              # Composition Root (wires dependencies)
├── Entity/                         # Domain models, records, and enums
├── Repository/                     # Persistence interfaces
│   └── FileImpl/                   # File-based repository implementations
├── Services/                       # Business logic interfaces
│   └── Impl/                       # Service implementations
├── StockEngine/                    # Scheduled background price engine
│   └── Generator/                  # Price generator interface & implementation
├── Exception/                      # Custom exceptions and exception handler
└── Utils/                          # Utility helpers (ConsoleUtils)
```

---

## Java & OOP Concepts Used

### 1. Object-Oriented Programming (OOP) & SOLID
* **Abstraction & Dependency Inversion (DIP):**
  * Services depend on repository interfaces (`UserRepository`, `StockRepository`, `PortfolioRepository`, `TransactionRepository`) rather than concrete file implementations (`Repository/FileImpl/*`).
  * `StockManagementServiceImpl` depends on the `Generator` interface rather than instantiating `StockPriceGenerator` directly.
* **Dependency Injection (Constructor Injection):**
  * Dependencies are passed through constructors and wired centrally in `AppConfig`.
* **Encapsulation:**
  * Domain fields, repository locks, and service dependencies are kept private, with `User.toString()` omitting the password.
  * `StockRepositoryImpl.getAll()` returns an unmodifiable copy via `List.copyOf(stocks)`.
* **Polymorphism & Generics:**
  * `Generator<T>` generic interface implemented by `StockPriceGenerator implements Generator<Integer>`.

### 2. Modern Java Features
* **Java `record`:** `Stock` and `StockTransaction` are modeled as immutable records, automatically providing `equals()`, `hashCode()`, `toString()`, and accessor methods.
* **`enum`:** `StockTransactionType` (`BUY`, `SELL`) replaces raw boolean flags for type-safe transaction types.
* **`Optional<T>`:** Used in `UserServices.loginUser(...)` and `UserRepository.getById(...)` to avoid `null` returns.
* **`BigDecimal` & `UUID`:** `BigDecimal` is used for balances, stock prices, and transaction amounts; `UUID` is used for unique entity IDs.
* **Streams & Lambdas:** Used for filtering, mapping, and collecting records in `StockRepositoryImpl`, `PortfolioRepositoryImpl`, `TransactionRepositoryImpl`, and `TradingApplication`.
* **Date/Time API (`java.time`):** `LocalTime` and `DateTimeFormatter` timestamp each generated stock price entry.

### 3. Concurrency & Thread Safety
* **`ScheduledExecutorService`:** `StockEngine` uses `Executors.newScheduledThreadPool(3)` to schedule periodic stock price updates every second and provides `close()` (`shutdownNow()`) for shutdown.
* **`ReentrantReadWriteLock`:** Used in `StockRepositoryImpl`, `PortfolioRepositoryImpl`, and `TransactionRepositoryImpl` to allow concurrent reads while ensuring exclusive access for writes.
* **`ConcurrentHashMap`:** `StockRepositoryImpl` maintains a per-stock `ReadWriteLock` (`ConcurrentHashMap<UUID, ReadWriteLock>`) so writing to one stock's file does not block reading another stock's file.

### 4. File I/O & Exception Handling
* **Java NIO & I/O:** Uses `Files.readAllLines`, `Files.write`, `Path.of`, `BufferedReader`, `FileWriter` (with `try-with-resources`), and `RandomAccessFile` (to read the latest price from the end of a stock price file).
* **Custom Exceptions:** `InSufficientFundException` and `InSufficientStockException` extend `RuntimeException`, handled in `TradingApplication` via `GlobleException.handler(...)`.

---

## Domain Models (`Entity`)

* **`Stock` (record):** `id (UUID)`, `companyName`, `category`, `symbol`
* **`User` (class):** `id (UUID)`, `name`, `password`, `balance (BigDecimal)`
* **`Portfolio` (class):** `userId (UUID)`, `stockId (UUID)`, `quantity (int)`
* **`StockTransaction` (record):** `userId (UUID)`, `stockId (UUID)`, `price (BigDecimal)`, `stockQuantity (int)`, `type (StockTransactionType)`
* **`StockTransactionType` (enum):** `BUY`, `SELL`

---

## Class Diagrams

### v1
![classDaigramV1.png](classDaigramV1.png)

### v2
![classDaigramV2.png](classDaigramV2.png)

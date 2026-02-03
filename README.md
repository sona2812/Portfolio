Sure! Let me break down the entire Stock Portfolio Management System project in full detail. I’ll explain every aspect, from the problem it solves, high-level design, components, entities, services, controllers, to the integration with real-time stock data. I'll also describe the flow of the application and the rationale behind each design decision.

Project Overview

Your Stock Portfolio Management System allows users to manage their stock investments and portfolios. It tracks real-time stock prices, provides features to buy and sell stocks, and maintains a watchlist of stocks the user is interested in. The system also allows for managing transactions, keeping track of holdings in different portfolios, and seeing portfolio performance.

Primary Features:

User Management:

Register and log in to the application.

Manage portfolios and stock holdings.

Track transactions (buy/sell).

Portfolio Management:

Create and manage multiple portfolios.

Each portfolio can hold multiple stocks (holdings).

Stock Management:

Real-time stock price updates from Yahoo Finance API.

Store stock information such as ticker symbol, price, and name.

Watchlist:

Maintain a list of stocks that the user is interested in, without owning them.

Transaction Tracking:

Track buy and sell transactions to update stock holdings and portfolio balance.

Technologies Used

Java (Spring Boot): Framework for building the back-end services and REST APIs.

Spring Data JPA (Hibernate): Used for database access and object-relational mapping.

MySQL: Database for storing user data, portfolios, stocks, transactions, and watchlist.

Yahoo Finance API: For real-time stock price updates.

Spring Security: For authentication and authorization (user login).

Key Components of the System
Entities

Entities represent the objects that are stored in the database. You have several key entities in your system:

1.1. User

The User entity represents a registered user in the system. Each user has multiple portfolios and a watchlist.

Attributes:

id: Primary key for the user.

username: Unique username used to authenticate the user.

email: User's email.

password: Hashed password for login authentication.

Relationships:

A user can have many portfolios.

A user can have many stocks in their watchlist.

1.2. Portfolio

The Portfolio entity represents a collection of stocks owned by a user. A user can have multiple portfolios.

Attributes:

id: Unique identifier for the portfolio.

name: Name of the portfolio (e.g., "Retirement Fund", "Personal Portfolio").

user_id: Foreign key to the user who owns this portfolio.

Relationships:

A portfolio belongs to a user (many-to-one).

A portfolio contains multiple holdings (stocks).

1.3. Stock

The Stock entity represents a stock available in the market. It has real-time price data, fetched from Yahoo Finance.

Attributes:

id: Unique identifier for the stock.

ticker: The stock symbol (e.g., "AAPL" for Apple, "TSLA" for Tesla).

name: The full name of the company (e.g., "Apple Inc.").

price: Current price of the stock (real-time data fetched from Yahoo Finance).

Relationships:

A stock can be part of many holdings (many-to-many).

A stock can be part of a user's watchlist (many-to-many).

1.4. Holding

The Holding entity represents a specific quantity of a stock that a user holds in their portfolio. This entity tracks how many shares of a stock a user owns.

Attributes:

id: Unique identifier for the holding.

quantity: Number of shares owned.

portfolio_id: Foreign key to the Portfolio.

stock_id: Foreign key to the Stock.

Relationships:

A holding belongs to a portfolio (many-to-one).

A holding references a stock (many-to-one).

1.5. Transaction

The Transaction entity records a stock transaction (buy or sell). Each transaction will update the user's holdings in the portfolio.

Attributes:

id: Unique identifier for the transaction.

type: Type of transaction (buy/sell).

quantity: Number of shares bought or sold.

price: Price at which the stock was bought or sold.

portfolio_id: Foreign key to the portfolio in which the transaction occurred.

stock_id: Foreign key to the stock involved in the transaction.

Relationships:

A transaction belongs to a portfolio (many-to-one).

A transaction references a stock (many-to-one).

1.6. Watchlist

The Watchlist entity lets the user track stocks they are interested in without owning them. It's similar to bookmarking.

Attributes:

id: Unique identifier for the watchlist entry.

user_id: Foreign key to the user who created the watchlist.

stock_id: Foreign key to the stock in the watchlist.

Relationships:

A watchlist entry belongs to a user (many-to-one).

A watchlist entry references a stock (many-to-one).

Repositories

Each entity has a corresponding repository that provides CRUD operations to interact with the database. These repositories extend JpaRepository, allowing you to fetch, save, update, and delete records without writing SQL queries.

UserRepository: Handles CRUD operations for User.

PortfolioRepository: Handles CRUD operations for Portfolio.

StockRepository: Handles CRUD operations for Stock.

HoldingRepository: Handles CRUD operations for Holding.

TransactionRepository: Handles CRUD operations for Transaction.

WatchlistRepository: Handles CRUD operations for Watchlist.

Services

Services contain the business logic for your application. They interact with repositories and process data.

3.1. StockPriceService

This service is responsible for fetching real-time stock prices using Yahoo Finance API. It calls the API, retrieves the stock data, and processes the price.

Method: getRealTimePrice(ticker) — Fetches the real-time stock price for the given ticker symbol.

Uses a Yahoo Finance library (such as yahoo-finance-api or an alternative) to fetch stock quotes and prices.

3.2. StockService

This service manages stock-related operations in the system, such as:

Creating new stock entries.

Fetching stock data.

Updating stock prices based on real-time data fetched by StockPriceService.

3.3. PortfolioService

This service handles portfolio operations:

Creating new portfolios.

Fetching portfolios owned by a user.

Updating portfolio details.

3.4. TransactionService

This service handles transactions (buy/sell) within a portfolio:

Updating stock holdings when a stock is bought or sold.

Creating new transactions and saving them to the database.

3.5. WatchlistService

This service allows the user to maintain a watchlist of stocks. Users can add or remove stocks from their watchlist.

Adds stocks to a user's watchlist.

Removes stocks from the watchlist.

Fetches the watchlist for a user.

Controllers

Controllers are responsible for handling HTTP requests and returning responses. They provide RESTful APIs to the client (frontend or other services).

4.1. StockController

GET /api/stocks/{ticker}: Fetches stock details (including real-time price) for a given stock ticker (e.g., "AAPL").

POST /api/stocks/create: Creates a new stock entry in the database.

4.2. PortfolioController

GET /api/portfolios/{userId}: Fetches the list of portfolios for a specific user.

POST /api/portfolios/create: Allows the user to create a new portfolio.

4.3. TransactionController

POST /api/transactions: Handles buying or selling stocks, updates holdings, and records the transaction.

4.4. WatchlistController

POST /api/watchlist: Adds a stock to the user's watchlist.

GET /api/watchlist/{userId}: Fetches the user's watchlist of stocks.

Real-time Stock Data Integration (Yahoo Finance API)

Real-time stock data is fetched using the Yahoo Finance API. This is integrated into the system to keep stock prices updated. The API fetches current stock prices for a given ticker symbol (e.g., AAPL), which is then saved into the database and used for portfolio calculations.

The StockPriceService uses the Yahoo Finance API library to fetch real-time stock data and updates the stock price accordingly.

Flow of the Application

Here’s how the application works from a high level:

User Login/Registration:

The user registers an account or logs in with credentials.

Portfolio Creation:

After logging in, the user can create one or more portfolios to organize their investments.

Stock Management:

The user can search for stocks, view stock prices in real-time, and add them to their portfolio.

Making Transactions:

The user can buy or sell stocks, updating their portfolio and holdings. Each transaction is recorded for future reference.

Watchlist:

The user can add stocks to their watchlist to monitor prices without owning them.

Conclusion

This project provides a complete Stock Portfolio Management System with functionalities for user management, portfolio management, stock price tracking, and transaction handling. It leverages Yahoo Finance API to provide real-time stock prices and uses Spring Boot, Spring Data JPA, and MySQL for backend services and data storage. The system is designed with clean architecture, focusing on separation of concerns between entities, repositories, services, and controllers. this is my project. understand it

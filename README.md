# 🚗 Vehicle Rental Management System

A JavaFX desktop application for managing a vehicle rental business.\
It provides a full CRUD system for managing **vehicles**, **clients**,
and **rentals**, along with a secure **login system**.\
The application uses **MySQL** as its database and follows a clean
MVC-style architecture.

## 📌 Features

### 🔐 Authentication

-   Login system\
-   Prevents unauthorized access

### 🚘 Vehicle Management

-   Add, edit, delete vehicles\
-   List and search available vehicles\
-   Manage vehicle availability

### 👤 Client Management

-   Add, update, delete clients\
-   View client information\
-   Search clients

### 📄 Rental Management

-   Create rental records\
-   Manage active and completed rentals\
-   Track rental history

### 🗄️ Database

-   MySQL schema included (`database.sql`)\
-   Easy import using phpMyAdmin or MySQL Workbench

## 🛠️ Technologies Used

-   **Java (JavaFX)**
-   **MySQL**
-   **JDBC**
-   **NetBeans / Ant**
-   **SceneBuilder for UI design**

## 📥 Installation & Setup

### 1️⃣ Clone the Repository

``` bash
git clone https://github.com/YourUsername/YourRepository.git
```

### 2️⃣ Import the Database

1.  Open phpMyAdmin\
2.  Create a new database\
3.  Go to **Import**\
4.  Select `database.sql`\
5.  Click **Go**

## ⚙️ Database Configuration

Update your connection settings (in your DB connection class):

``` java
String url = "jdbc:mysql://localhost:3306/YOUR_DATABASE_NAME";
String user = "root";
String password = "";
```

Ensure the **MySQL Connector/J** JAR is added to your `/lib` folder.

## ▶️ Running the Application

### Using NetBeans

-   Open the project\
-   Ensure JavaFX libraries are configured\
-   Press **Run** (F6)

### Using Ant

``` bash
ant clean
ant build
ant run
```

## 📁 Project Structure

    /src                 # Java source code
    /lib                 # External libraries
    /nbproject           # NetBeans config
    /database.sql        # MySQL schema
    README.md            # Documentation

## 📦 Packaging (JAR)

The JAR is generated in `/dist` when building the project.\
To generate a new one:

    ant clean
    ant jar

## 🧑‍💻 Author

Ben Edu

## 📜 License

Free to use for learning and personal development.

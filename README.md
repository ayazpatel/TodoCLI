# TodoCli

A simple command-line interface (CLI) application for managing a to-do list, built with Java and Hibernate.

## Project Structure

The project is a standard Maven project with the following structure:

```
TodoCli
├── pom.xml
└── src
    ├── main
    │   ├── java
    │   │   └── com
    │   │       └── ayaz
    │   │           ├── Main.java
    │   │           └── Todo.java
    │   └── resources
    │       └── hibernate.cfg.xml
    └── test
```

## Technologies Used

*   **Java:** The core programming language.
*   **Hibernate:** For Object-Relational Mapping (ORM) to interact with the database.
*   **MySQL:** The database used to store the to-do items.
*   **Maven:** For project build and dependency management.

## How to Build and Run

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/your-username/TodoCli.git
    ```
2.  **Navigate to the project directory:**
    ```bash
    cd TodoCli
    ```
3.  **Build the project using Maven:**
    ```bash
    mvn clean install
    ```
4.  **Run the application:**
    ```bash
    java -jar target/TodoCli-1.0-SNAPSHOT.jar
    ```

## Database Configuration

The database connection properties are configured in the `hibernate.cfg.xml` file located in the `src/main/resources` directory. You may need to modify this file to match your MySQL database settings.

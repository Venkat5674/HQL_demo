# Employee Management System (HQL Activity)

## Description
The Employee Management System is a console-based Java application that demonstrates the use of Hibernate Query Language (HQL) and JPA (Java Persistence API) for managing employee records. It provides a simple command-line interface to perform CRUD (Create, Read, Update, Delete) operations on an Employee entity backed by a MySQL database.

## Features
- **Add Employee**: Create new employee records with name, salary, and address.
- **View Employee**: Retrieve and display employee details using their unique ID.
- **Update Employee**: Modify existing employee information (name, salary, address).
- **Delete Employee**: Remove employee records from the database.

## Technologies Used
- **Java**: Core programming language (JDK 8+).
- **Hibernate**: ORM framework for database interaction.
- **JPA**: Java Persistence API for object-relational mapping.
- **Maven**: Build and dependency management tool.
- **MySQL**: Relational database management system.

## Prerequisites
Before running the application, ensure you have the following installed:
- Java Development Kit (JDK) 8 or higher
- Apache Maven
- MySQL Server

## Setup and Installation

1.  **Clone the Repository**
    ```bash
    git clone https://github.com/Venkat5674/HQL_demo.git
    cd HQL_demo
    ```

2.  **Configure Database**
    - Create a MySQL database (e.g., `hql_db`).
    - Update the database connection settings in `src/main/resources/META-INF/persistence.xml`:
        ```xml
        <property name="javax.persistence.jdbc.url" value="jdbc:mysql://localhost:3306/your_database_name"/>
        <property name="javax.persistence.jdbc.user" value="your_username"/>
        <property name="javax.persistence.jdbc.password" value="your_password"/>
        ```

3.  **Build the Project**
    ```bash
    mvn clean install
    ```

4.  **Run the Application**
    ```bash
    mvn exec:java -Dexec.mainClass="com.hql.App"
    ```
    Or run from your IDE by executing the `main` method in `com.hql.App`.

## Usage
Upon running the application, you will be presented with a menu:
```
--- Employee Management System ---
1. Add Employee
2. View Employee by ID
3. Update Employee
4. Delete Employee
5. Exit
Enter your choice:
```
Follow the on-screen prompts to manage employee records.

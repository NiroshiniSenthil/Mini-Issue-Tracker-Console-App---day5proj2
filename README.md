# Mini Issue Tracker – Console Application

A simple console-based Issue Tracker built using Java, PostgreSQL, and JDBC.

## Features

- Add Bug
- View All Bugs
- Update Bug Status
- Delete Bug
- Menu-driven Console Interface
- PostgreSQL Database Integration

## Tech Stack

- Java
- PostgreSQL
- JDBC
- Maven

## Project Structure

```text
src/main/java/com/day5proj2
│
├── dao
│   └── BugDAO.java
│
├── models
│   └── Bug.java
│
├── util
│   └── DBUtil.java
│
└── App.java
```

## Database Setup

Create database:

```sql
CREATE DATABASE issuetracker;
```

Create table:

```sql
CREATE TABLE bugs (
    id SERIAL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    description TEXT,
    status VARCHAR(50)
);
```

## PostgreSQL Dependency

Add this dependency inside `pom.xml`:

```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.7.3</version>
</dependency>
```

## Run Project

```bash
mvn clean compile
mvn exec:java
```

## Sample Menu

```text
===== MINI ISSUE TRACKER =====

1. Add Bug
2. View All Bugs
3. Update Bug Status
4. Delete Bug
5. Exit
```

\
# Hibernate HQL Movie Project

## Project Overview
This is a Maven-based Hibernate project implementing Hibernate Query Language (HQL) operations on a Movie entity class.

### Features:
- **Entity Class**: Movie.java with properties - ID, Name, Date, Status, Genre, Director, Duration, Rating, Language
- **HQL Operations**: 
  - Insert records using persistent objects
  - Update Name and Status using HQL with positional parameters
- **Database**: MySQL (fsadendexam)
- **Package**: com.klef.fsad.exam

## Project Structure
```
end sem fsad/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/klef/fsad/exam/
│   │   │       ├── Movie.java
│   │   │       └── ClientDemo.java
│   │   └── resources/
│   │       └── hibernate.cfg.xml
│   └── test/
├── pom.xml
└── README.md
```

## Prerequisites
1. **Java**: JDK 1.8 or higher
2. **Maven**: 3.6.0 or higher
3. **MySQL**: 5.7 or higher
4. **Git**: For version control

## Installation & Setup

### Step 1: Create MySQL Database
Run the following SQL commands in MySQL:
```sql
CREATE DATABASE IF NOT EXISTS fsadendexam;
USE fsadendexam;
```

### Step 2: Update Database Credentials
Edit `src/main/resources/hibernate.cfg.xml` and update:
```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">your_password</property>
```

### Step 3: Install Dependencies
```bash
cd "end sem fsad"
mvn clean install
```

### Step 4: Run the Application
```bash
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

## How to Push to GitHub

### Step 1: Initialize Git Repository
```bash
cd "end sem fsad"
git init
```

### Step 2: Add .gitignore
Create a `.gitignore` file in the project root:
```
# Maven
target/
*.jar
*.war
.classpath
.project
.settings/

# IDE
.idea/
.vscode/
*.swp
*.swo
*~

# OS
.DS_Store
Thumbs.db

# Logs
*.log
```

### Step 3: Stage Files
```bash
git add .
```

### Step 4: Initial Commit
```bash
git config user.name "Your Name"
git config user.email "your.email@example.com"
git commit -m "Initial commit: Hibernate HQL Movie Project"
```

### Step 5: Add Remote Repository
```bash
git remote add origin https://github.com/your-username/hibernate-hql-movie.git
```

### Step 6: Push to GitHub
```bash
git branch -M main
git push -u origin main
```

## HQL Operations Implemented

### 1. Insert Records Using Persistent Object
The `insertMovies()` method creates Movie objects and saves them using `session.save()`.

```java
Movie movie = new Movie("Inception", "2010-07-16", "Released", ...);
session.save(movie);
```

### 2. Update Using HQL with Positional Parameters

#### Update Movie Name:
```java
String hqlQuery = "UPDATE Movie SET name = ?1 WHERE id = ?2";
Query<?> query = session.createQuery(hqlQuery);
query.setParameter(1, newName);
query.setParameter(2, movieId);
query.executeUpdate();
```

#### Update Movie Status:
```java
String hqlQuery = "UPDATE Movie SET status = ?1 WHERE id = ?2";
query.setParameter(1, newStatus);
query.setParameter(2, movieId);
query.executeUpdate();
```

#### Update Both Name and Status:
```java
String hqlQuery = "UPDATE Movie SET name = ?1, status = ?2 WHERE id = ?3";
query.setParameter(1, newName);
query.setParameter(2, newStatus);
query.setParameter(3, movieId);
query.executeUpdate();
```

## Sample Output
```
===== Hibernate HQL Demo - Movie Entity =====

Step 1: Inserting Movie Records...
Movie 1 inserted: Inception
Movie 2 inserted: The Dark Knight
...
All movies inserted successfully!

Step 2: Updating Movie Name using HQL...
Movie name updated successfully for ID: 1
New name: Inception: Extended Edition

...and more operations
```

## Dependencies Used
- **Hibernate Core** 5.6.14.Final
- **MySQL Connector Java** 8.0.33
- **JUnit** 4.13.2

## Notes
- The `hibernate.hbm2ddl.auto=create` property will automatically create tables on first run
- Change it to `update` for subsequent runs to preserve data
- Ensure MySQL server is running before executing the application
- The project uses positional parameters (?1, ?2, etc.) for HQL queries

## Troubleshooting

### Database Connection Issues
- Verify MySQL is running
- Check username and password in hibernate.cfg.xml
- Ensure fsadendexam database exists

### Maven Build Issues
```bash
mvn clean install -U  # Update dependencies
```

### Class Not Found Errors
- Run `mvn compile` first
- Ensure all classes are in the correct package: `com.klef.fsad.exam`

## Author
KLEF Student - End Semester Exam Project

## License
Educational Use Only

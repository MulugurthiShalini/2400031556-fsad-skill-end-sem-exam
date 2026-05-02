# QUICK START GUIDE

## Files Created

✅ **Project Structure**
- pom.xml - Maven configuration with Hibernate and MySQL dependencies
- src/main/java/com/klef/fsad/exam/Movie.java - Entity class
- src/main/java/com/klef/fsad/exam/ClientDemo.java - Demo application
- src/main/resources/hibernate.cfg.xml - Hibernate configuration
- README.md - Comprehensive documentation
- .gitignore - Git ignore file

## Database Setup (IMPORTANT!)

Before running the application, create the MySQL database:

```sql
CREATE DATABASE IF NOT EXISTS fsadendexam;
```

Update database credentials in `hibernate.cfg.xml`:
- Line 10: Change `root` to your MySQL username (if different)
- Line 11: Change `root` to your MySQL password

## Running the Project

### Option 1: From Command Line
```bash
cd "end sem fsad"
mvn clean install
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

### Option 2: From IDE (Eclipse/IntelliJ)
1. Right-click project → Run As → Maven build
2. Goals: `exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"`

## Pushing to GitHub

### 1. Initialize Git
```bash
cd "end sem fsad"
git init
git add .
git config user.name "Your Full Name"
git config user.email "your.email@example.com"
git commit -m "Initial commit: Hibernate HQL Movie Project"
```

### 2. Add Remote (Replace with your repository URL)
```bash
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPO-NAME.git
git branch -M main
git push -u origin main
```

## Project Checklist

✅ a. Project created in workspace
✅ b. Packages, classes, XML files, and database configured:
   - Entity Class: Movie.java with ID, Name, Date, Status, Genre, Director, Duration, Rating, Language
   - Demo Class: ClientDemo.java with HQL operations
   - Package: com.klef.fsad.exam
   - Database: fsadendexam
   - Configuration: hibernate.cfg.xml

✅ Implemented Features:
   - I. Insert records using persistent objects (insertMovies() method)
   - II. Update Name and Status using HQL with positional parameters:
      * updateMovieNameById() - Updates name with ?1, ?2 positional parameters
      * updateMovieStatusById() - Updates status with ?1, ?2 positional parameters
      * updateMovieNameAndStatusById() - Updates both with ?1, ?2, ?3 positional parameters

✅ Additional Features:
   - displayAllMovies() - Retrieve all movies using HQL
   - Proper exception handling
   - Transaction management
   - Comprehensive JavaDoc comments

## Example Operations

The application will:
1. Insert 5 sample movies (Inception, Dark Knight, Interstellar, Avatar, Titanic)
2. Update movie name for ID 1
3. Update movie status for ID 2
4. Update both name and status for ID 3
5. Display all movies after each operation

## MySQL Connection Details

- URL: `jdbc:mysql://localhost:3306/fsadendexam`
- Username: `root` (default - change if different)
- Password: `root` (default - change if different)
- Driver: MySQL Connector/J 8.0.33

## File Locations

```
c:\Users\shali\OneDrive\Desktop\end sem fsad\
├── pom.xml
├── .gitignore
├── README.md
├── QUICK_START.md (this file)
└── src\main\
    ├── java\com\klef\fsad\exam\
    │   ├── Movie.java
    │   └── ClientDemo.java
    └── resources\
        └── hibernate.cfg.xml
```

## Troubleshooting

**Issue: MySQL connection failed**
- Solution: Ensure MySQL server is running and database exists

**Issue: Class not found exception**
- Solution: Run `mvn clean compile` first

**Issue: Maven not found**
- Solution: Install Maven or use IDE's built-in Maven

**Issue: Git command not recognized**
- Solution: Install Git or use Git Bash/GitHub Desktop

## Additional Commands

### Compile Only
```bash
mvn clean compile
```

### View Generated SQL
All SQL queries are logged (hibernate.show_sql=true in cfg.xml)

### Clean Build
```bash
mvn clean
```

### Install Dependencies
```bash
mvn dependency:resolve
```

Good luck with your exam submission! 🎓

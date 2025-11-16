# Quiz Game Application

A comprehensive, multi-user interactive desktop-based quiz platform built with Java Swing and MySQL.

## 📋 Table of Contents
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Installation & Setup](#installation--setup)
- [Usage](#usage)
- [Database Schema](#database-schema)
- [Contributing](#contributing)
- [License](#license)

## ✨ Features

### User Features
- **User Authentication:** Secure login and registration system
- **Interactive Quiz:** Real-time quiz interface with multiple-choice questions
- **Score Tracking:** Live score updates and final performance summary
- **Leaderboard:** View rankings and performance history
- **User Profile:** Manage personal information and quiz history

### Mentor/Admin Features
- **Quiz Management:** Create, edit, and delete quiz questions
- **Question Management:** Add/modify questions with multiple options
- **Answer Key Management:** Set correct answers for validation
- **Performance Analytics:** View and track student scores

## 🛠️ Technologies Used

- **Language:** Java
- **GUI Framework:** Java Swing, AWT
- **Database:** MySQL
- **Connectivity:** JDBC (Java Database Connectivity)
- **IDE:** NetBeans
- **Build Tool:** Apache Ant

## 📁 Project Structure

```
QuizGame/
├── src/
│   └── rootSource/
│       ├── login.java              # Player login module
│       ├── MentorLogin.java        # Mentor authentication
│       ├── RegisterForm.java       # User registration
│       ├── Optionpage.java         # Main menu after login
│       ├── Quizpage.java           # Quiz interface
│       ├── AddQuiz.java            # Quiz management
│       ├── LeadBoard.java          # Leaderboard display
│       ├── *.form                  # GUI forms (NetBeans)
│       └── [*.java, *.form files]
├── build/
├── nbproject/                      # NetBeans configuration
├── build.xml                       # Ant build configuration
├── README.md                       # This file
└── .gitignore                      # Git ignore rules

```

## 🚀 Installation & Setup

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- MySQL Server
- NetBeans IDE (optional, but recommended)

### Step 1: Clone the Repository
```bash
git clone https://github.com/PMDixit/quizgame.git
cd QuizGame
```

### Step 2: Database Setup

1. Create MySQL databases:
```sql
CREATE DATABASE users;
CREATE DATABASE test;
```

2. Create required tables in the `users` database:
```sql
-- Users table
CREATE TABLE usersdata (
    Username VARCHAR(50) PRIMARY KEY,
    Firstname VARCHAR(100) NOT NULL,
    Lastname VARCHAR(100),
    Password VARCHAR(100) NOT NULL,
    DateOfBirth VARCHAR(20),
    Adress TEXT,
    Score INT DEFAULT 0,
    remainattempt INT DEFAULT 2
);

-- Mentor table
CREATE TABLE mentor (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    questions_count INT
);
```

3. Create required tables in the `test` database:
```sql
-- Quiz questions table
CREATE TABLE quiz1 (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question VARCHAR(500) NOT NULL,
    option1 VARCHAR(200),
    option2 VARCHAR(200),
    option3 VARCHAR(200),
    option4 VARCHAR(200),
    correct_answer VARCHAR(200)
);
```

### Step 3: Configure Database Connection

Update the database credentials in the following files (replace "root" with your MySQL username):
- `login.java` - Line ~13
- `RegisterForm.java` - Line ~14
- `MentorLogin.java` - Line ~15
- `Quizpage.java` - Line ~13-14
- `AddQuiz.java` - Line ~19

```java
con = DriverManager.getConnection("jdbc:mysql://localhost:3306/users","root","");
con = DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
```

### Step 4: Build & Run

**Using NetBeans:**
1. Open the project in NetBeans
2. Press `F11` to build
3. Press `F6` to run

**Using Command Line:**
```bash
ant clean
ant build
ant run
```

## 💻 Usage

### For Players
1. **Register:** Click "CLICK HERE TO CREATE AN ACCOUNT" on login screen
2. **Login:** Enter your credentials
3. **Take Quiz:** Click "Start Quiz" to begin
4. **Submit Answers:** Select an option and click "Submit"
5. **View Results:** Check your final score and leaderboard ranking
6. **Logout:** Click "Logout" to exit

### For Mentors
1. **Login:** Click "MENTOR? CLICK HERE" on login screen
2. **Manage Quizzes:** Access the quiz management panel
3. **Add Questions:** Create new quiz questions with options and correct answers
4. **View Leaderboard:** Monitor student performance
5. **Edit/Delete:** Modify or remove existing questions

## 🗄️ Database Schema

### Users Database (`users`)
- **usersdata:** Stores user profiles and scores
- **mentor:** Stores mentor information and quiz metadata

### Test Database (`test`)
- **quiz1:** Stores quiz questions and answers

## 🤝 Contributing

Contributions are welcome! To contribute:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/YourFeature`)
3. Commit your changes (`git commit -m 'Add YourFeature'`)
4. Push to the branch (`git push origin feature/YourFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👥 Team

**Team Utkarsh** - Quiz Game Development Team

## 📞 Support

For issues, questions, or suggestions, please open an issue on the GitHub repository.

## 🔐 Security Notes

⚠️ **Important:** 
- Change default database credentials before deploying to production
- Use parameterized queries to prevent SQL injection (some areas need improvement)
- Store passwords securely with hashing algorithms
- Never commit sensitive information like database passwords

## 🎯 Future Enhancements

- [ ] Implement password hashing with bcrypt
- [ ] Add question categories/difficulty levels
- [ ] Implement timer for quizzes
- [ ] Add quiz history and detailed analytics
- [ ] Create REST API backend
- [ ] Migrate to modern framework (Spring Boot)
- [ ] Add unit and integration tests
- [ ] Implement role-based access control (RBAC)

---

**Last Updated:** November 2025

# MatrimonyPOC 💍

A **Proof of Concept** matrimonial (match-making) application built with **Core Java** — demonstrating registration, login, profile creation, and match searching using conditional logic.

## 🛠️ Tech Stack
- Java (Core Java, no frameworks)
- `java.util.Scanner` for console input/output

## 📂 Project Structure
com.POC
└── MatrimonyPOC.java (main class with entry point)


## 🚀 Features

### 1️⃣ Registration
- Takes name, age, gender, and password
- Validates gender (M/F only)
- Age eligibility rules:
  - Male → minimum 21 years
  - Female → minimum 18 years

### 2️⃣ Login
- Verifies username and password against registered credentials
- Handles: user not found, incorrect password

### 3️⃣ Profile Creation
- Collects education, job, salary, city, and hobbies
- Validates salary (must be > 0)
- Displays a formatted profile summary

### 4️⃣ Search Matches
- User provides preferences: gender, city, minimum age
- Matches against a sample profile using **nested if-else** logic
- Reports which preference failed (gender / city / age) or shows the match

## ▶️ How to Run
```bash
javac com/POC/MatrimonyPOC.java
java com.POC.MatrimonyPOC
🧪 Sample Test Cases
#	Input	Expected Output
1	Gender: X	"Invalid gender!"
2	Male, age 19	"Not eligible for registration"
3	Wrong password at login	"Incorrect Password!"
4	Salary: -500	"Enter valid amount!"
5	Preference: F, Hyderabad, age 25	"MATCH FOUND 💝"
6	Preference: M	"Gender preference not matching"
7	Preference: F, Chennai	"City preference not matching"
🎯 Concepts Demonstrated
Scanner input handling (nextInt, nextLine, buffer flush)
if / else if / else and nested if-else conditions
Logical operators (&&, ||, !)
String comparison (equals, equalsIgnoreCase)
boolean flags for state tracking
👤 Author: Pavan

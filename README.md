# Voting Eligibility Checker

## OOP with Java – Micro-Project

**Course Code:** 1BCS302
**Project Title:** Voting Eligibility Checker
**Statement Number:** 11
**Difficulty Level:** Moderate

---

## 1. Team Details

| Name                      | USN        | GitHub Username     |
| ------------------------- | ---------- | ------------------- |
| Harish Basavantappa Hosur | 2BL25CS040 | hosurharish060-star |

---

## 2. Problem Statement

The objective of this project is to develop a Java application that checks the voting eligibility of citizens based on their age and citizenship status.

The program performs the following operations:

1. Accepts the number of citizens from the user.
2. Reads the name, age, and citizenship status of each citizen.
3. Checks whether each person is eligible to vote.
4. Displays eligible and ineligible voters with the reason for ineligibility.
5. Generates a summary report with total eligible and ineligible voters.

A person is eligible to vote if:

- The person's age is 18 years or above.
- The person is an Indian citizen.

The program uses Java classes, objects, arrays, loops, and logical operators to perform the eligibility checking.

---

## 3. Objectives

- To understand the concepts of Object-Oriented Programming in Java.
- To implement classes and objects.
- To understand arrays and loops in Java.
- To apply logical operators for checking eligibility.
- To use constructors and encapsulation.
- To generate a voting eligibility summary report.
- To develop a simple and user-friendly console application.

---

## 4. Concepts Used

| Concept                | Description                                           | Implemented In             |
| ---------------------- | ----------------------------------------------------- | -------------------------- |
| Class                  | Blueprint for creating objects.                       | Citizen.java and Main.java |
| Object                 | Instance of a class.                                  | Main.java                  |
| Constructor            | Initializes citizen details.                          | Citizen.java               |
| Encapsulation          | Keeps data members private.                           | Citizen.java               |
| Arrays                 | Stores multiple citizen objects.                      | Main.java                  |
| Loops                  | Repeats operations for multiple citizens.             | Main.java                  |
| Logical Operators      | Checks age and citizenship conditions using && and !. | Citizen.java               |
| Counters               | Counts eligible and ineligible voters.                | Main.java                  |
| Conditional Statements | Checks voting eligibility.                            | Citizen.java               |

---

## 5. Project Structure

```text
voting-eligibility-checker/
│
├── README.md
│
├── src/
│   ├── Main.java
│   └── Citizen.java
│
├── output/
│   └── sample-output.txt
│
├── report/
│   └── Micro-Project-Report.pdf
│
├── out/
│
└── .gitignore
```

---

## 6. Description of Java Files

### Main.java

This is the driver class of the project.

Responsibilities:

- Accepts the number of citizens from the user.
- Reads citizen details such as name, age, and citizenship.
- Creates Citizen objects.
- Stores citizen objects in an array.
- Calls the eligibility checking method.
- Displays eligible and ineligible voters.
- Displays the final summary report.

### Citizen.java

This class stores citizen details and implements the voting eligibility logic.

Responsibilities:

- Stores citizen name, age, and citizenship status.
- Uses private data members for encapsulation.
- Initializes citizen details using a constructor.
- Checks whether a citizen is eligible to vote.
- Returns the reason for ineligibility.

---

## 7. How to Compile and Run

### Requirements

- Java Development Kit (JDK)
- Visual Studio Code or any Java-supported IDE
- Windows PowerShell or Command Prompt

### Step 1: Open the project folder

Open the terminal inside the main project directory.

### Step 2: Navigate to the source folder

```powershell
cd src
```

### Step 3: Compile the Java files

```powershell
javac Main.java Citizen.java
```

### Step 4: Execute the program

```powershell
java Main
```

### Step 5: Enter citizen details

Enter the number of citizens and provide their name, age, and citizenship status when prompted.

---

## 8. Sample Input and Expected Output

### Test Case 1: Multiple Citizens

**Input:**

```text
4

Rahul
21
Y

Priya
16
Y

Kiran
25
N

Arun
17
N
```

**Expected Output:**

```text
====================================
      VOTING ELIGIBILITY CHECKER
====================================

Eligible Voters:
Rahul - Eligible to Vote

Ineligible Voters:
Priya - Under 18
Kiran - Not an Indian Citizen
Arun - Under 18

----------- SUMMARY ----------------

Total Citizens      : 4
Eligible Voters     : 1
Ineligible Voters   : 3

Under 18            : 2
Not a Citizen       : 2

====================================
```

### Test Case 2: All Citizens Eligible

**Input:**

```text
2

Rahul
25
Y

Priya
30
Y
```

**Expected Output:**

```text
Eligible Voters: 2
Ineligible Voters: 0
```

### Test Case 3: All Citizens Ineligible

**Input:**

```text
2

Kiran
16
Y

Arun
25
N
```

**Expected Output:**

```text
Eligible Voters: 0
Ineligible Voters: 2

Under 18: 1
Not a Citizen: 1
```

---

## 9. Features of the Project

- Checks voting eligibility based on age and citizenship.
- Accepts details of multiple citizens.
- Uses arrays to store citizen objects.
- Uses separate classes for better code organization.
- Implements encapsulation using private data members.
- Displays the reason for ineligibility.
- Generates a summary report.
- Provides simple and understandable output.

---

## 10. Conclusion

The Voting Eligibility Checker project demonstrates the use of Object-Oriented Programming concepts in Java to solve a real-world problem.

Through this project, we learned how to implement classes, objects, constructors, encapsulation, arrays, loops, and logical operators.

The application checks the voting eligibility of citizens based on age and citizenship status and generates a summary report of eligible and ineligible voters.

This project improved our understanding of Java programming and the practical implementation of OOP concepts.

In the future, additional features such as voter ID verification, storing voter details in a database, and generating downloadable reports can be included.

---

**Project:** Voting Eligibility Checker
**Course:** OOP with Java (1BCS302)
**Statement Number:** 11

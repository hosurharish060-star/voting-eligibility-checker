HEAD

# Voting Eligibility Checker

## Course
OOP with Java (1BCS302)

## Micro-Project Problem Number
11

## Project Description
The Voting Eligibility Checker is a Java-based console
application that checks whether a person is eligible to vote.

It accepts the person's name, age and citizenship status.
It checks the eligibility conditions and displays the
result along with the reason for ineligibility.

## Problem Statement
Develop a Java program to read a list of citizens,
check their voting eligibility based on age and
citizenship, and display a report containing
eligible and ineligible voters with summary counts.

## Objectives
1. To understand arrays and loops in Java.
2. To apply logical operators.
3. To use classes and objects.
4. To check voting eligibility.
5. To generate a summary report.

## OOP Concepts Used

| Concept | Implementation |
|---|---|
| Class | Citizen.java and Main.java |
| Object | Citizen objects |
| Constructor | Initializes citizen details |
| Encapsulation | Private data members |
| Arrays | Citizen[] list |
| Logical operators | && and ! |
| Loops | for and while |
| Counters | eligible++, ineligible++ |

## Project Structure

src/
- Main.java
- Citizen.java

output/
- sample-output.txt

report/
- Micro-Project-Report.pdf

## How to Compile and Run

Open terminal in the project folder.

cd src

javac Main.java Citizen.java

java Main

## Sample Input

4
Rahul 21 Y
Priya 16 Y
Kiran 25 N
Arun 17 N

## Expected Output

Eligible voters: 1
Ineligible voters: 3

Under 18: 2
Not a citizen: 2

## Conclusion
This project demonstrates the use of Java arrays,
loops, logical operators, counters, classes and objects
to solve a real-world voting eligibility problem.


# Gym Management System

## Description

This project is a Java console application developed for Assignment 1 of the Object-Oriented Programming course.

The program manages gym members, their personal information, membership prices and membership status.

**Variant 3 — GymMember / Gym**

## Features

- Automatic unique ID generation
- Member registration and removal
- Searching members by ID
- Membership activation and deactivation
- Discount calculation
- Average membership price calculation
- Active member counting
- Input validation and exception handling
- Automated testing

## Project Structure

| File | Description |
|------|-------------|
| GymMember.java | Represents an individual gym member |
| Gym.java | Manages members using a fixed-size array |
| Main.java | Demonstrates all program features |
| GymMemberTest.java | Performs eight automated checks |

## Requirements

- Java JDK 11 or higher
- No external libraries required

## How to Run

### Clone the repository

```bash
git clone https://github.com/azasm25-collab/OOP.git
cd OOP
```

### Compile the program

```bash
javac -d out src/GymMember.java src/Gym.java src/Main.java src/GymMemberTest.java
```

### Run the main program

```bash
java -cp out Main
```

### Run the tests

```bash
java -cp out GymMemberTest
```

## Testing

The project includes eight automated checks covering three categories.

| Test | Description | Category |
|------|-------------|----------|
| 1 | Correct age | Normal |
| 2 | Active membership | Normal |
| 3 | Discount calculation | Normal |
| 4 | Membership deactivation | Normal |
| 5 | Empty gym | Boundary |
| 6 | Adding a member | Normal |
| 7 | Full gym | Boundary |
| 8 | Invalid age | Invalid |

All eight tests passed successfully.

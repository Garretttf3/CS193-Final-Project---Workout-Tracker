# Workout Tracker

A Java command-line application for logging workouts, saving exercise data, reviewing workout history, and displaying weekly statistics.

## The Problem

Workout progress is hard to measure when exercise details are scattered across notes, apps, or memory. This project provides a simple local tracker so users can consistently record sets, repetitions, weights, and workout dates, then review that history without depending on a complex fitness platform.

## How It Works

The version 1.0 program focuses on four core jobs:

- Log exercises with sets, repetitions, weights, and a workout date.
- Store each workout in an ArrayList and save the records to a CSV file.
- Load saved records and display previous workouts from the main menu.
- Display weekly workout statistics, including total exercises, sets, repetitions, and lifting volume.

The program flow is shown in the system diagram.

Design source: [System Diagram.drawio](docs/System%20Diagram.drawio)

![Workout Tracker System Diagram](docs/System%20Diagram.png)

## Tech Stack

- **Language:** Java
- **Libraries:** Java standard library, including `LocalDate`, file I/O, `ArrayList`, and `Scanner`
- **Data storage:** CSV files
- **External tools:** Git, GitHub, and draw.io

## Setup

The program requires Java JDK 17 or newer and Git. Both are already available in GitHub Codespace.

Clone the repository:

```bash
git clone https://github.com/Garretttf3/CS193-Final-Project---Workout-Tracker.git
cd CS193-Final-Project---Workout-Tracker
```

Compile and run the program:

```bash
javac src/*.java
java -cp src Main
```

## Usage

The command-line interface guides the user through a menu like this:

```text
Workout Tracker
1. Log Workout
2. View Workout History
3. Weekly Statistics
4. Exit

Choose an option: 1
Exercise name: Bench Press
Sets: 3
Reps: 8
Weight (lbs): 135
Date (YYYY-MM-DD): 2026-11-30
Workout logged successfully.
```

Users can select option 2 to view previous workouts or option 3 to display statistics for the current week. Workout records are saved to a CSV file and loaded when the program starts.

## Testing

The program is tested for valid and invalid workout inputs, saving and loading workout records, and calculating weekly statistics. Invalid inputs, such as negative or zero sets and repetitions, are rejected.

Tests can be compiled and run using:

```bash
mkdir -p out
javac -d out src/*.java tests/*.java
java -cp out WorkoutTest
```

## Roadmap

- [x] Log exercises with sets, reps, weights, and dates
- [x] Save and load workouts using CSV
- [x] View previous workout history
- [x] Display weekly workout statistics
- [ ] Track strength progress over time
- [ ] Create and save workout routines
- [ ] Set personal fitness goals

See the full planning document: [Eisenhower Matrix.pdf](docs/Eisenhower%20Matrix.pdf)

## Demo

Video walkthrough: Link will be added after recording.

## Repository Structure

```text
.
├── .gitignore
├── README.md
├── src/
│   ├── Main.java
│   └── Workout.java
├── tests/
│   └── WorkoutTest.java
└── docs/
    ├── Eisenhower Matrix.pdf
    ├── System Diagram.drawio
    └── System Diagram.png
```

## Demo

[Watch walkthrough](https://youtu.be/vOQIQw38A9w)

## Author

[Garretttf3](https://github.com/Garretttf3)
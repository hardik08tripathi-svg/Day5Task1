# Library Management System: JDK Tooling Setup
Java 17 + Maven project with a simple entry point.

## Run in IntelliJ
1. File > Open > select this folder (IntelliJ imports `pom.xml`).
2. Set the project SDK to JDK 17 or newer.
3. Run `Main.java`. Run `MainTest.java` for tests, or `mvn test`.

## Git tracking
    git init
    git add .
    git commit -m "Day 5 Task 1: project setup"

## Design notes
- Standard Maven layout; `.gitignore` excludes build, IDE and log files.
- A blank name is rejected, reported and logged to `library.log` without crashing.

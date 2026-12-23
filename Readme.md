# Playlist — Java OOP Assignment 2

## 1. Project Description

This project is a simple music playlist management system written in Java. It contains three main classes: `Artist`, `Song`, and `Playlist`. Users can create artists and songs, add songs to playlists, remove songs, change their order, and track plays and likes. The program also demonstrates object relationships, encapsulation, and array management.

### UML Class Diagram

![UML Class Diagram](docs/classes.png)

## 2. How to Compile and Run

Open the project folder in the terminal and run:

```bash
javac -d out src/*.java
```

Run the main program:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out LabTests
```

### Screenshots

**Main program output**

![Main Output](screenshots/main.png)

**LabTests output**

![LabTests Output](screenshots/tests.png)

## 3. OOP Concepts

**Why does `getArtist()` return the original object, while `getSongs()` returns a new array?**

`getArtist()` returns the original Artist object because Song stores a reference to that artist. `getSongs()` returns a new array to protect the internal Playlist array from external changes.

**Why is the relationship between Playlist and Song aggregation?**

Aggregation means that a Playlist contains Song objects, but songs can exist independently of playlists. The same Song object can belong to multiple playlists.

**Why is the relationship fixed?**

The relationship is fixed because the `artist` field in Song and the `songs` array in Playlist are declared as `final`. Their references cannot be reassigned after construction.

## 4. AI Usage

AI assistance was used to help understand the assignment requirements, review Java code, explain OOP concepts, and prepare the project documentation.
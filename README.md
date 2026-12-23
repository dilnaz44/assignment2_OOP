# assignment2_OOP
# Assignment 2 – Playlist

## 1. What the Program Does
This project implements the core functionality of a simple music application using Java and Object-Oriented Programming principles.
The program contains three main classes: Artist, Song and Playlist. Artist stores information about a music artist, Song stores song information and tracks plays and likes, and Playlist manages an ordered collection of songs using arrays.

The same Song object can belong to multiple playlists. The project demonstrates encapsulation, object relationships, data validation, and array operations.

### Class Diagram

![UML Class Diagram](docs/screenshots/OOP2.drawio.png)

## 2. How to Compile and Run

Requirements: Java 17 or newer.

Compile the project:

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

![Main output](docs/screenshots/main.png)

**LabTests output**

![LabTests output](docs/screenshots/LabTest.png)

## 3. Object Relationships and Encapsulation

### Why can getArtist() return the original object, while getSongs() returns a new array?

The Artist object can be returned directly because its fields are final and it cannot be modified after creation.
However, getSongs() must return a new array because returning the original internal array would allow external code to change the playlist contents.
The new array contains the same Song objects, but modifying the array does not modify the original playlist.

### Why is Playlist–Song an Aggregation?

Aggregation is used because a Song can exist independently of a Playlist.
A song can be created without belonging to any playlist. It can also belong to multiple playlists at the same time.

### One Bug and How I Fixed It

One problem I encountered was maintaining the correct order of songs after removing an element from the playlist.
I fixed this by shifting all following elements one position to the left and setting the last occupied position to null.

## 4. AI Use
AI tool: ChatGPT.
AI was used to help understand the assignment requirements, explain Java concepts and assist with code development and debugging.
The final implementation was reviewed and tested by me.

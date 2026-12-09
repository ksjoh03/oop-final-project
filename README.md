# Gym Membership and Class Booking System

A desktop application written in Java Swing for running a small gym. Members log in to browse classes, book them, and view or cancel their bookings, while the administrator registers members and adds or removes classes. Data is kept in local files, so it survives restarts.

## Requirements

- Java 17 or newer

## Build and run

Run these commands from the project root. The `data/` folder is created relative to the working directory.

```bash
javac --release 17 -d out $(find src/main/java -name "*.java")
```

```bash
java -cp out gym.App
```

## Login ids and sample data

| Id      | Who           | Membership |
|---------|---------------|------------|
| `admin` | Administrator | -          |
| `m001`  | Alex Kim      | Basic      |
| `m002`  | Sam Lee       | Plus       |

No password is needed. On the first run, three classes are created, with dates relative to that day:

| Id | When                    | Level        | Size | Purpose                    |
|----|-------------------------|--------------|------|----------------------------|
| 1  | Tomorrow 10:00-11:00    | Beginner     | 10   |                            |
| 2  | Tomorrow 10:30-11:30    | Intermediate | 10   | Overlaps class 1           |
| 3  | In two days 18:00-19:00 | Advanced     | 1    | Full after one booking     |

To reseed, close the application, delete the `data/` folder and start it again.

## Use cases

| Use case         | Actor                 | Where to click                                         |
|------------------|-----------------------|--------------------------------------------------------|
| View Classes     | Member, Administrator | Log in, then **View classes**                          |
| Register Member  | Administrator         | **Register member**, fill in the form, **Register**    |
| Add Class        | Administrator         | **Add class**, fill in the form, **Submit**            |
| Remove Class     | Administrator         | **View classes**, select a row, **Remove**             |
| Book Class       | Member                | **View classes**, select a row, **Book**               |
| Cancel Booking   | Member                | **View my bookings**, select a row, **Cancel booking** |
| View My Bookings | Member                | **View my bookings**                                   |

An open window does not refresh when data changes in another window; reopen it to see the latest data.

## Business rules

- Each membership limits the number of classes a member can have booked at once:

  | Membership | Monthly fee | Booking limit |
  |------------|-------------|---------------|
  | Basic      | $30         | 4             |
  | Plus       | $50         | 8             |
  | Premium    | $80         | 20            |

- A member cannot book the same class twice, or two classes that overlap in time.
- A class cannot be booked once it has reached its capacity.
- Removing a class also cancels every booking for it.
- Member ids are unique, and the id `admin` is reserved for the administrator.
- Class times use the format `yyyy-MM-dd HH:mm`; the end must be after the start, the size must be positive and the level must not be empty.

## Project structure

```
src/main/java/gym/
  App.java         entry point
  SampleData.java  seeds the first run
  model/           User, GymClass, Membership and its Basic, Plus and Premium subclasses
  handler/         UserHandler and ClassHandler: business rules
  io/              FileManager: loading and saving lists
  gui/             the Swing windows: login, member, administrator, class list,
                   booking list, add class and register member
docs/DESIGN.md     design notes
```

## Data storage

Data is stored with Java serialization in `data/classes.dat` and `data/users.dat`. Both files are ignored by git.

## UML diagrams

The class diagram is a PDF in the repository root. The sequence diagrams are in `Sequence Diagrams/` and the use case diagram is in `Usecase Diagram/` (PDF and PNG files).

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
| ------- | ------------- | ---------- |
| `admin` | Administrator | -          |
| `m001`  | Alex Kim      | Basic      |
| `m002`  | Sam Lee       | Premium    |

No password is needed. On the first run, five classes are created:

| Id | Name     | Trainer | Time slot | Level    | Capacity | Purpose                                 |
| -- | -------- | ------- | --------- | -------- | -------- | --------------------------------------- |
| 1  | Yoga     | Kim     | Mon 18:00 | Standard | 10       |                                         |
| 2  | Spinning | Lee     | Mon 18:00 | Standard | 10       | Same time slot as Yoga                  |
| 3  | Pilates  | Park    | Wed 07:00 | Premium  | 1        | Premium only, full after one booking    |
| 4  | Boxing   | Choi    | Fri 19:00 | Standard | 10       | With Yoga, reaches the Basic limit of 2 |
| 5  | Zumba    | Jung    | Sat 10:00 | Standard | 10       | A third booking for a Basic member      |

To reseed, close the application, delete the `data/` folder and start it again. Delete it also after updating from an older version, because the old data files can't be loaded.

## Use cases

| Use case         | Actor                 | Where to click                                                                                 |
| ---------------- | --------------------- | ---------------------------------------------------------------------------------------------- |
| View Classes     | Member, Administrator | Log in, then **View classes**                                                                  |
| Register Member  | Administrator         | **Register member**, enter a name, pick a membership, **Register**; the new member id is shown |
| Add Class        | Administrator         | **Add class**, enter name, trainer and capacity, pick day, time and level, **Submit**          |
| Remove Class     | Administrator         | **View classes**, select a row, **Remove**                                                     |
| Book Class       | Member                | **View classes**, select a row, **Book**                                                       |
| Cancel Booking   | Member                | **View my bookings**, select a row, **Cancel booking**                                         |
| View My Bookings | Member                | **View my bookings**                                                                           |

An open window does not refresh when data changes in another window; reopen it to see the latest data.

## Business rules

- Each membership has a monthly fee, a limit on how many classes can be booked at once, and the class levels it can book:

  | Membership | Monthly fee | Booking limit | Bookable class levels |
  | ---------- | ----------- | ------------- | --------------------- |
  | Basic      | $30         | 2             | Standard              |
  | Plus       | $45         | 4             | Standard              |
  | Premium    | $70         | 6             | Standard, Premium     |

- The monthly fee is shown to the member and the administrator, but it is not charged by the system.
- A booking is rejected if the class is full, the member has reached their booking limit, the class level is not available to their membership, the member has already booked the class, or the member already has a booking in the same time slot.
- Removing a class also cancels every booking for it.
- Classes use fixed weekly time slots (for example `Mon 18:00`) chosen from drop-down menus. The name and trainer must not be empty and the capacity must be a positive number.
- The system assigns each new member a unique id (`m001`, `m002`, ...). The administrator logs in with the fixed id `admin`.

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
```

## Data storage

Data is stored with Java serialization in `data/classes.dat` and `data/users.dat`. Both files are ignored by git.

## UML diagrams

The class diagram is a PDF in the repository root. The sequence diagrams are in `Sequence Diagrams/` and the use case diagram is in `Usecase Diagram/` (PDF and PNG files).

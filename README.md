# Gym Lockers — OOP Assignment 1

Compile and run:

```
cd src
javac *.java
java Main
```

Input: first the number of lockers, then their sizes, then commands:
`put NAME SIZE`, `take NAME`, `where NAME`, `status`, `report`, `day BARCODE`, `exit`.

Example:

```
6
10 20 20 30 50 80
put Aliya 15
report
day 230789
exit
```

## Task 4 — barcode 261008

Bags: 2→15, 6→35, 1→10, 0→5, 0→5, 8→45 l. Run: `day 261008`

```
Locker 1 (10 l): S3, bag 10 l, empty 0 l
Locker 2 (20 l): S1, bag 15 l, empty 5 l
Locker 3 (20 l): S4, bag 5 l, empty 15 l
Locker 4 (30 l): S8, bag 15 l, empty 15 l
Locker 5 (50 l): S7, bag 40 l, empty 10 l
Locker 6 (80 l): S6, bag 45 l, empty 35 l
Occupied lockers: 6 of 6
Free volume: 0 l
Occupied volume: 210 l (bags 130 l, empty 80 l)
```

## UML class diagram

Picture: `docs/UML.png`. The same diagram in Mermaid:

```mermaid
classDiagram
    class Student {
        -String name
        -int bagSize
        +Student(String name, int bagSize)
        +setBagSize(int size) void
        +getName() String
        +getBagSize() int
    }
    class Locker {
        -int number
        -int size
        -Student owner
        +Locker(int number, int size)
        +isFree() boolean
        +fits(Student student) boolean
        +put(Student student) void
        +take() Student
        +getEmptySpace() int
        +getNumber() int
        +getSize() int
        +getOwner() Student
        +toString() String
        +toReportString() String
    }
    class LockerRoom {
        -Locker[] lockers
        -int count
        +LockerRoom(int capacity)
        +addLocker(int size) Locker
        +put(Student student) Locker
        +take(String name) Locker
        +find(String name) Locker
        +where(String name) Locker
        +getOccupiedCount() int
        +getFreeVolume() int
        +getOccupiedVolume() int
        +getBagsVolume() int
        +getEmptyVolume() int
        +getStatus() String
        +getReport() String
        +getCount() int
        +getCapacity() int
        +getLocker(int number) Locker
    }
    class Main {
        -int[] TASK1_SIZES$
        +main(String[] args)$ void
        -readLockers(Scanner scanner)$ LockerRoom
        -runCommand(LockerRoom room, String line)$ void
        -runDay(String barcode)$ void
        -runCommandSafe(LockerRoom room, String line)$ void
        -checkWords(String[] words, int needed, String usage)$ void
        -parseNumber(String text, String what)$ int
    }
    LockerRoom "1" o-- "0..*" Locker : holds
    Locker "0..1" --> "0..1" Student : owner
    Main ..> LockerRoom : uses
    Main ..> Student : creates
```

(Student and Locker also have private constants `MIN_SIZE = 1`, `MAX_SIZE = 100`.)

## Task 5 — tests (lockers 10 20 20 30 50 80, tests 1-11, 13, 14 in one session)

| # | Input | Expected | Actual | Result |
|---|-------|----------|--------|--------|
| 1 | `put Aliya 20` | Aliya -> locker 2 (20 l) | Aliya -> locker 2 (20 l) | PASS |
| 2 | `put Dias 30` | Dias -> locker 4 (30 l) | Dias -> locker 4 (30 l) | PASS |
| 3 | `put U 1` | U -> locker 1 (10 l) | U -> locker 1 (10 l) | PASS |
| 4 | `put V 80` | V -> locker 6 (80 l) | V -> locker 6 (80 l) | PASS |
| 5 | `put W 100` | Error: no free locker for W | Error: no free locker for W | PASS |
| 6 | `put Erlan 120` | Error: a bag must have 1-100 l | Error: a bag must have 1-100 l | PASS |
| 7 | `put Z 0` | Error: a bag must have 1-100 l | Error: a bag must have 1-100 l | PASS |
| 8 | `put X abc` | Error: a bag size must be a number, not "abc" | Error: a bag size must be a number, not "abc" | PASS |
| 9 | `put Y` | Error: usage: put NAME SIZE | Error: usage: put NAME SIZE | PASS |
| 10 | `put Aliya 15`, `put Aliya 5` | Error: Aliya already has a locker | Error: Aliya already has a locker | PASS |
| 11 | `take Bob` | Error: Bob has no locker | Error: Bob has no locker | PASS |
| 12 | sizes `3` / `10 0 30` | Error: a locker size must be 1-100 | Error: a locker size must be 1-100 | PASS |
| 13 | `foo` | Error: unknown command "foo" | Error: unknown command "foo" | PASS |
| 14 | `day 12a` | Error: a barcode must have 6 digits | Error: a barcode must have 6 digits | PASS |

## Question (Task 3)

If students only put bags, rule 2 is never worse: if another plan gives student A a bigger
locker, we can swap A's locker with the smallest one, and the student who had it still fits
into the bigger one. But with `take` it can happen:

```
2
20 30
put A 15     -> locker 1 (20 l)
put B 18     -> locker 2 (30 l)
take A       -> locker 1 (20 l) is free
put C 25     -> Error: no free locker for C
```

If A had got the 30 l locker and B the 20 l one, after A leaves the 30 l locker is free and
C would get it. Rule 2 does not know that A will leave soon.

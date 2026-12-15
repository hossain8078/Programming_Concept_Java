# Programming Concepts – Java (COMP 233)

My Java coursework from COMP 233, Semester 2 of the Business Information Systems program at Saskatchewan Polytechnic, Regina. The labs build one banking program step by step, from a single class to file handling, inheritance, abstract classes and sorting. The course then moves on to databases, a GUI client/server example and a final project: a multi-threaded Java client/server application for a SQL Server song database.

[![Java Build](https://github.com/hossain8078/Programming_Concept_Java/actions/workflows/build.yml/badge.svg)](https://github.com/hossain8078/Programming_Concept_Java/actions/workflows/build.yml)

**Author:** Md Alamgir Hossain, PMP, CSM, ITIL v5 · [LinkedIn](https://www.linkedin.com/in/alamgircanb) · [pmport.ca](https://pmport.ca)

**[Read the wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki)** for every class and method explained step by step.

## Contents

[What is inside](#what-is-inside) · [Course map](#course-map) · [Architecture](#architecture) · [Repo map](#repo-map) · [Labs](#labs) · [Final project](#final-project) · [Git history](#git-history) · [Build check](#build-check-github-actions) · [How to run](#how-to-build-and-run) · [Known issues](#known-issues)

## What is inside

| # | Project | Main concept | Folder | Explained |
| --- | --- | --- | --- | --- |
| 1 | Bank account | Classes, objects, arrays, console menu | [labs/lab-1-bank-account](labs/lab-1-bank-account) | [wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki/Lab-1-Bank-Account) |
| 2 | Bank account with Date | Composition (an account has a Date) | [labs/lab-2-bank-account-with-date](labs/lab-2-bank-account-with-date) | [wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki/Lab-2-Bank-Account-With-Date) |
| 3 | File reading and writing | Loading and saving accounts to a text file | [labs/lab-3-file-reading-writing](labs/lab-3-file-reading-writing) | [wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki/Lab-3-File-Reading-Writing) |
| 4 | Customer and Person | Inheritance (`Customer extends Person`) | [labs/lab-4-customer-person-inheritance](labs/lab-4-customer-person-inheritance) | [wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki/Lab-4-Customer-And-Person) |
| 5 | Chequing and Savings | Abstract class and method overriding | [labs/lab-5-abstract-accounts](labs/lab-5-abstract-accounts) | [wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki/Lab-5-Abstract-Accounts) |
| 6 | Sorting accounts | `Comparable` and `compareTo` | [labs/lab-6-comparable-sorting](labs/lab-6-comparable-sorting) | [wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki/Lab-6-Comparable-Sorting) |
| 7 | Song program | JDBC, SQL Server, DAO pattern | [labs/lab-7-song-database](labs/lab-7-song-database) | [wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki/Lab-7-Song-Database) |
| ★ | Final project | Client/server, threads, Swing GUI, SQL CRUD | [final-project/submitted](final-project/submitted) | [wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki/Final-Project) |

Some labs keep two versions: `submitted` is what I handed in, and `revised` is the version I updated after the instructor's comments.

## Course map

```mermaid
flowchart TB
    subgraph B["1 · Bank account program (Labs 1–6)"]
        direction LR
        L1["Lab 1 · Bank account<br/>classes, arrays, menu"]
        L2["Lab 2 · Account with Date<br/>composition"]
        L3["Lab 3 · File reading & writing<br/>load and save accounts"]
        L4["Lab 4 · Customer & Person<br/>inheritance"]
        L5["Lab 5 · Abstract BankAccount<br/>Chequing & Savings"]
        L6["Lab 6 · Comparable<br/>sorting accounts & customers"]
        L1 --> L2 --> L3 --> L4 --> L5 --> L6
    end
    subgraph C["2 · In-class concepts"]
        direction LR
        D["Derivation<br/>Person → Student, Employee"]
        CO["Composition<br/>Student has Course"]
        AK["Animal Kingdom<br/>abstract class + interface"]
        D --> CO --> AK
    end
    subgraph S["3 · Databases, GUI & networking"]
        direction LR
        L7["Lab 7 · Song program<br/>JDBC + SQL Server, DAO"]
        G["GUI Songs example<br/>Swing client + socket server"]
        L7 --> G
    end
    F["★ Final project · Song database client/server<br/>Swing GUI · ServerSocket · thread pool of 100<br/>select / insert / update / delete services · logging"]

    B --> C --> S --> F

    classDef cap fill:#fde68a,stroke:#b45309,stroke-width:2px,color:#000;
    class F cap;
```

## Architecture

How the final project works. The full explanation is in the [wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki/Final-Project).

```mermaid
flowchart LR
    U(("User")) -->|"Lookup, Insert,<br/>Update, Delete"| G["GUIClient<br/>Swing window"]
    G --> C["Client<br/>builds the command"]
    C -->|"text command over TCP<br/>port 3202"| S["Server<br/>thread pool of 100"]
    S --> P["ProcessSQL<br/>one per client"]
    P --> L[("server_log.txt")]
    P --> V["Select / Insert / Update /<br/>Delete service"]
    V --> D["SongDAO"]
    D -->|"JDBC"| DB[("SQL Server<br/>Songs table")]
    V -->|"reply text"| C
```

### GitDiagram view

Generated by [GitDiagram](https://gitdiagram.com) from the repository code. Open the [interactive version](https://gitdiagram.com/hossain8078/programming_concept_java) to click through to each file.

[![Architecture diagram of hossain8078/programming_concept_java](https://gitdiagram.com/hossain8078/programming_concept_java/diagram.png)](https://gitdiagram.com/hossain8078/programming_concept_java)

## Repo map

```text
Programming_Concept_Java/
├── .github/workflows/build.yml          GitHub Actions build check
├── labs/                                Graded labs 1–7 (my own work)
│   ├── lab-1-bank-account/              submitted and revised
│   ├── lab-2-bank-account-with-date/    submitted and revised
│   ├── lab-3-file-reading-writing/
│   ├── lab-4-customer-person-inheritance/
│   ├── lab-5-abstract-accounts/
│   ├── lab-6-comparable-sorting/
│   └── lab-7-song-database/
├── in-class/
│   ├── derivation/                      Inheritance
│   ├── composition/                     Objects inside objects
│   ├── animal-kingdom-interfaces/       Abstract class and interface
│   └── gui-songs-client-server/         The instructor's GUI songs example
└── final-project/
    ├── submitted/                       ★ The version I handed in, plus the .zip
    ├── drafts/                          Two earlier drafts
    ├── class-walkthrough/               Built step by step with the instructor
    └── instructor-starter/              The instructor's starter code
```

## Labs

### Lab 1 – Bank account

A console program that stores five bank accounts in an array and shows a menu: display all accounts, look up, edit, deposit, withdraw and transfer by account number.

- `submitted/` – the version I handed in, with the UML at the top of the driver.
- `revised/` – updated after the instructor's comments (for example, the `Scanner` and accounts array were made static).

### Lab 2 – Bank account with Date

Adds a `Date` class, so each account stores its last transaction date as an object instead of a string. This is composition: a `BankAccount` *has a* `Date`.

- `submitted/` and `revised/` as in Lab 1. The revised version only differs in the driver.

### Lab 3 – File reading and writing

Adds a `FileHandler` class. Accounts are read from a text file when the program starts, and the menu gains **Add New Account** and **Exit and Save**, which writes the accounts back to `233BankAccountTestData.txt`.

### Lab 4 – Customer and Person (inheritance)

Introduces `Person` and `Customer extends Person`, so account holder details move out of `BankAccount` into a customer object. File handling from Lab 3 is kept.

### Lab 5 – Abstract accounts

`BankAccount` becomes an abstract class with an abstract `withdraw` method. `ChequingAccount` and `SavingsAccount` extend it and each override `withdraw` with their own rules. The menu adds customer lookups and interest calculation.

### Lab 6 – Sorting with Comparable

`BankAccount` and `Customer` implement `Comparable` with their own `compareTo`, so the driver can sort them with `Arrays.sort` before displaying accounts and customers.

### Lab 7 – Song database

Connects to a SQL Server `Songs` database with JDBC. A `SongDAO` class keeps the SQL separate from the menu, which can display all songs and get, update or delete a song by ID.

## In-class exercises

| Folder | What it shows |
| --- | --- |
| [in-class/derivation](in-class/derivation) | Inheritance: `Student` and `Employee` extend `Person` |
| [in-class/composition](in-class/composition) | Composition: a `Student` holds `Course` objects |
| [in-class/animal-kingdom-interfaces](in-class/animal-kingdom-interfaces) | An abstract `Animal` class and a `Noisy` interface implemented by `Dog`, `Cat` and `Fish` |
| [in-class/gui-songs-client-server](in-class/gui-songs-client-server) | The instructor's example: a Swing GUI client and a socket server for the songs database |

## Final project

**Folder:** [final-project/submitted](final-project/submitted) · **Explained:** [wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki/Final-Project)

A client/server application for the SQL Server `Songs` database.

- **Client.** A Swing `GUIClient` with Lookup, Insert, Update and Delete buttons. The `Client` class handles the socket connection to the server for the GUI.
- **Server.** A `ServerSocket` accepts connections and hands each request to a fixed thread pool of 100 threads (`ExecutorService`).
- **Processing.** `ProcessSQL` (a `Runnable`) reads the command and passes it to the matching service: `SQLSelectService`, `SQLInsertService`, `SQLUpdateService` or `SQLDeleteService`, which all extend `Service`.
- **Data access.** `SongDAO` runs the SQL and uses `Song` objects to hold the data.
- **Logging.** `LoggerUtil` writes every command to `server_log.txt`.

### Message flow

```mermaid
sequenceDiagram
    participant G as GUIClient
    participant C as Client
    participant P as ProcessSQL (server thread)
    participant V as SQLSelectService
    participant D as SongDAO

    G->>C: sendCommand("#select|4")
    C->>P: "#select|4" over the socket
    P->>V: doWork()
    V->>D: getSongById(4)
    D-->>V: Song
    V-->>C: "4|title|artist|album|year|genreId"
    C-->>G: fill the text boxes
```

### Commands

Client and server send plain text with the parts separated by `|`.

| Command | Format | Reply |
| --- | --- | --- |
| Lookup | `#select\|id` | The song values, or ID 0 when it is not found |
| Insert | `#insert\|title\|artist\|album\|year\|genreId` | Success message |
| Update | `#update\|id\|title\|artist\|album\|year\|genreId` | Success message |
| Delete | `#delete\|id` | Success message |

The `Songs` table uses an `IDENTITY` column, so inserts leave out the ID.

### Versions

| Folder | Contents |
| --- | --- |
| `final-project/submitted/` | The version I submitted, plus the submitted `.zip` |
| `final-project/drafts/draft-with-comments/` | A draft with detailed comments, saved without `Client.java` |
| `final-project/drafts/draft-without-comments/` | A shorter draft without the detailed comments, also saved without `Client.java` |
| `final-project/class-walkthrough/` | The version built step by step with the instructor in class |
| `final-project/instructor-starter/` | The instructor's starter code (`Client`, `GUIClient`, `Song`, `SongDAO`) |

## Git history

```mermaid
%%{init: {'gitGraph': {'mainBranchName': 'main'}}}%%
gitGraph
    commit id: "06bef7a" tag: "Sep 10" type: HIGHLIGHT
    commit id: "91c1343"
    branch Reorganize
    commit id: "248aed8" tag: "Nov 22"
    commit id: "718d9ee"
    checkout main
    merge Reorganize id: "f2105be" tag: "PR #1"
    commit id: "b23580c"
    branch docs/readme-wiki-ci
    commit id: "CI build" tag: "Dec 15"
    commit id: "README and wiki"
    checkout main
    merge docs/readme-wiki-ci tag: "PR #2"
```

| Commit | Date | What changed |
| --- | --- | --- |
| `06bef7a` | Sep 10, 2026 | Initial commit |
| `91c1343` | Sep 10, 2026 | Uploaded all my Semester 2 Java assignments |
| `248aed8` | Nov 22, 2026 | Reorganized them into labs, in-class and final project folders (PR #1) |
| `718d9ee` | Nov 22, 2026 | Added the README with the course map (PR #1) |
| `b23580c` | Nov 22, 2026 | Added the course map link |
| PR #2 | Dec 15, 2026 | Added the GitHub Actions build check, updated this README and added the [wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki) |

## Build check (GitHub Actions)

Every push and pull request to `main` runs the **Java Build** workflow in `.github/workflows/build.yml`. It:

1. Compiles all 18 projects with Java 17, each one on its own, because the labs share class names.
2. Runs the derivation and composition examples and checks their output.
3. Runs Lab 4, makes a deposit and checks the saved file.
4. Runs Lab 6 and checks the accounts are sorted.
5. Starts the final project server and checks it accepts a client.

If something does not compile or gives the wrong output, the check turns red on the pull request. The SQL code is compiled but not run, because there is no SQL Server in the build. More in the [wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki/CI-Build).

## Requirements

- Java JDK 17 (Labs 1 to 4 also work on Java 8)
- NetBeans (optional, the command line works too)
- For Lab 7, the GUI songs example and the final project: SQL Server on `localhost:1434` with a `Songs` database, and the Microsoft JDBC driver for SQL Server

## How to build and run

Only the `src` folders are in this repository (no NetBeans project files).

**From the command line**, for example Lab 6:

```bash
javac -d build/lab6 labs/lab-6-comparable-sorting/src/BankAccountProgram/*.java
java -cp build/lab6 BankAccountProgram.BankAccountDriver
```

**Final project** (start the server first, and only the server needs the JDBC driver):

```bash
javac -d build/final final-project/submitted/src/finalproject/*.java
java -cp "build/final:mssql-jdbc.jar" finalproject.Server
java -cp build/final finalproject.GUIClient
```

Run the client in a second terminal. On Windows use `;` in place of `:`.

**In NetBeans:**

1. Create a new **Java with Ant → Java Application** project without a main class.
2. Copy the `src` folder of the program you want into the project, replacing the empty one.
3. Run the class with the `main` method, for example `BankAccountDriver` for the bank labs.

The [How to run](https://github.com/hossain8078/Programming_Concept_Java/wiki/How-To-Run) page has the command for every program, the data file for Labs 3 and 4 and the table for the database programs.

## Known issues

I keep the code as I handed it in. These are the main things I would change now:

- Lab 3 saves the date of a new transaction in the wrong order. Lab 4 fixes it.
- The SQL is built by joining text, so a title with an apostrophe breaks it. `PreparedStatement` would fix it.
- The final project server says an insert, update or delete worked even if the SQL failed.

The full list is in the [wiki](https://github.com/hossain8078/Programming_Concept_Java/wiki/Known-Issues).

## Skills demonstrated

- **Object-oriented programming:** classes, objects, encapsulation, constructors, composition, inheritance, abstract classes, interfaces, polymorphism
- **Collections and sorting:** arrays, `ArrayList`, `Comparable`
- **File I/O:** reading and writing text files
- **Databases:** JDBC, SQL Server, the DAO pattern, CRUD operations
- **Networking and concurrency:** sockets, object streams, `ExecutorService` thread pools
- **GUI:** Java Swing forms in NetBeans

## Tools

Java · NetBeans (Ant) · SQL Server · JDBC · Swing · Git and GitHub · GitHub Actions

## Credits

The GUI songs example in `in-class/` and the code in `final-project/instructor-starter/` were provided by my instructor. `final-project/class-walkthrough/` was built together in class.

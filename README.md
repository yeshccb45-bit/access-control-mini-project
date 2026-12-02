# Access Control & Secrets Governance System

A beginner-friendly, console-based Java mini project that demonstrates object-oriented programming through a simple access-control and secret-metadata scenario. It uses four Java source files and does not require a database or external libraries.

> **Learning project only:** This program demonstrates OOP concepts. Its role check is a simulation, not real authentication or authorization. It stores and displays sample secret metadata, not actual credentials.

## Project structure

```text
access-control-mini-project/
├── README.md
└── src/
    ├── User.java
    ├── Admin.java
    ├── Secret.java
    └── Main.java
```

## Requirements

- Java Development Kit (JDK) installed
- A terminal or command prompt

Check that Java is available:

```powershell
java -version
javac -version
```

## Compile and run

From the repository root, compile the four source files into the `src` directory:

```powershell
javac .\src\User.java .\src\Admin.java .\src\Secret.java .\src\Main.java
java -cp .\src Main
```

Alternatively, open a terminal in the `src` directory:

```powershell
javac *.java
java Main
```

When the program displays `Enter your choice:`, enter a menu number such as `1` and press Enter. Type the choice in the terminal, not in the editor or chat panel.

## Menu options

| Choice | Action |
| --- | --- |
| `1` | Display the sample administrator's user details |
| `2` | Display a message indicating that the administrator can manage secret metadata |
| `3` | Display the sample secret's metadata |
| `4` | Enter a role and simulate an access check |
| `5` | Exit the program |

For option `4`, entering `ADMIN` (case-insensitive) displays `Access Granted!`. Any other entered role displays `Access Denied!`. This is a fixed demonstration, not a check against stored users or permissions.

Non-numeric input is rejected with a prompt to enter a number from 1 to 5. A numeric choice outside that range displays `Invalid choice!`.

## OOP concepts used in this project

| Concept | Where it appears |
| --- | --- |
| Class and object | `User`, `Admin`, and `Secret` define types; `Main` creates `Admin` and `Secret` objects. |
| Encapsulation | `User` and `Secret` keep their fields `private`; `User` provides getters. |
| Inheritance | `Admin extends User` and initializes inherited fields with `super(...)`. |
| Abstraction | `User` is abstract and declares `displayDetails()` without implementing it. |
| Polymorphism | `Admin` overrides `displayDetails()` with administrator-specific behavior. |
| Constructors | `User`, `Admin`, and `Secret` constructors initialize object data. |
| Method overriding | `Admin.displayDetails()` uses `@Override` to implement the abstract method from `User`. |

### Abstraction

`User` is an abstract class. It defines shared user details and declares the abstract `displayDetails()` method, leaving subclasses to provide the display behavior.

### Encapsulation

The fields in `User` and `Secret` are `private`. `User` exposes its values through getter methods, while the secret metadata is displayed through `displaySecret()`.

### Inheritance

`Admin` extends `User`, reusing the common user ID, name, and role fields. Its constructor calls `super(...)` to initialize those inherited values.

### Polymorphism

`Admin` overrides `displayDetails()` with administrator-specific output. The method is declared in `User` and implemented in `Admin`.

### Classes, objects, and constructors

`Main` creates an `Admin` object and a `Secret` object. Their constructors initialize the sample values used by the menu.

## Source file guide

- **`User.java`** — Abstract base class for a user. Contains private user fields, getters, and the abstract `displayDetails()` method.
- **`Admin.java`** — Administrator subclass. Implements `displayDetails()` and provides the `manageSecret()` demonstration method.
- **`Secret.java`** — Holds sample secret metadata: ID, name, owner, and expiry date. `displaySecret()` prints those values.
- **`Main.java`** — Program entry point. Creates the sample objects, displays the menu, reads input, and dispatches each choice.

## Example

Choosing `1` displays:

```text
User ID : 101
Name    : System Admin
Role    : ADMIN
Access  : Full Management Access
```

## Scope and limitations

- There is no database, persistence, or user account management.
- The access check compares the entered text with `ADMIN`; it does not authenticate a person or enforce security permissions.
- The sample secret contains metadata only. Do not enter real passwords, keys, or credentials into this program.
- The expiry date is printed as text and is not parsed or automatically validated.
- The sample administrator and secret are fixed in `Main.java`.

# Java Practice and Student Management System

A small Java workspace containing a set of practice programs and a console-based student management system.

## Highlights

- Object-oriented Java examples: inheritance, encapsulation, polymorphism, and interfaces
- Student, subject, and grade management with simple file persistence
- Shape examples in the `shapes` package
- Several standalone Java practice programs in the project root

## Project Structure

- `com/studentmanagement/core` - domain model and core student management logic
- `com/studentmanagement/ui` - console UI for the student management workflow
- `mainapp` - simple launcher demonstrating shape classes
- `shapes` - shape implementations used by the launcher
- root-level `*.java` files - assorted Java practice exercises

## Requirements

- Java Development Kit (JDK) 8 or newer

## How to Run

Compile the project from the repository root:

```bash
javac -d out $(find . -name "*.java")
```

Run the main launcher:

```bash
java -cp out mainapp.MainApp
```

Run the student management console:

```bash
java -cp out com.studentmanagement.ui.StudentManagementUI
```

On Windows PowerShell, you can compile with:

```powershell
Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName } | javac -d out -classpath out @-
```

## Data Files

The student management system writes simple text files in the project root:

- `student.txt`
- `subject.txt`
- `grade.txt`

## License

MIT

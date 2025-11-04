Step-by-Step Procedure
1️⃣ Project Setup

Opened Eclipse IDE

Created a new Java project named StudentManagementSystem

Created a package p1

Added two classes:

Student.java → holds student details (id, name, age, course)

StudentService.java → handles all operations (add, view, search, update, delete, save/load)

Main.java → provides menu-driven user interaction (switch-case using Scanner)

2️⃣ Data Structure Setup

Used a List (ArrayList) to store all Student objects dynamically.

Each operation (add/view/delete/update) works on this list.

3️⃣ Menu Creation (Main Class)

Built a console menu with options like:

Add Student

View All

Search by ID

Update by ID

Delete by ID

Save to File

Load from File

Exit

Used a loop to keep showing the menu until the user chooses Exit.

4️⃣ Implemented CRUD Operations

Added logic in StudentService for:

Add Student → takes user input, adds to list

View All → displays all students

Search by ID → checks list for a matching ID

Update by ID → edits an existing record

Delete by ID → removes record from list

5️⃣ File Handling

Used PrintWriter to save all student data into a text file (students.txt)

Used Scanner + File to read data back when loading

Ensured program can reload previous data on next run.

6️⃣ Update Feature

Added “Update Student Details” option

After update, we added a prompt asking whether to save file changes.

7️⃣ Testing in Console

Executed the program in Eclipse console

Added, viewed, updated, deleted records to confirm correctness

Checked that data was saved to and loaded from file.

8️⃣ Git & GitHub Integration

Installed Git

Initialized local repository in project folder

Connected remote GitHub repository

Committed and pushed all code to GitHub (Student-Management-System-Java)

✅ End Result

You now have a fully working console-based Java project with:

CRUD operations

File persistence

User-friendly menu

Clean GitHub version control setup

Student Management System

A. Project Overview
This project is a simple Student Management System developed using Java and Object-Oriented Programming (OOP).
The program allows users to create student objects, store their information, manage GPA and credits, and organize students into courses.
The project demonstrates classes, objects, constructors, methods, arrays, encapsulation, and basic calculations.

B. Class Descriptions1. Student Class
The Student class stores information about all these students.
It contains five private fields:
1. name
2. id
3. major
4. gpa
5. credits
The constructor initializes student information. GPA starts at 0.0 and also credits start at 0 and ends.
The class also includes:
1. Getters and setters
2. addCredits() to increase credits
3. updateGPA() to update GPA
4. isHonors() to check if GPA is at least 3.5
5. toString() to display student information
6. Course Class
The Course class stores course information and array of Student objects.
It contains:
- courseName
- instructor
- students[]
Its methods allow the program to add students to a course, also calculate the average GPA with finding the student with the highest number of credits, and display course information
The Course class demonstrates composition through its relationship with Student objects.

3. Main Class
The Main class runs the program. It creates five student objects with names and updates their GPA and credits, creates a courses of aitu and adds students to it. It also contains three static methods. There are:getTopStudent() its make finds the student with the highest GPA. And countHonors() it counts students with GPA of 3.5 or higher. And last one totalCredits() it calculates the total credits of all students.

C. Instructions to Compile and Run
Make sure Java is installed. Open the terminal inside the `src` folder. Compile the program:
```bash
javac *.java
```
Run the program:
```bash
java Main
```
 D. Screenshots and Program Output
The screenshot in this way demonstrates the execution of the Student Management System.
![Program Output](docs/screenshots/programm1.png) ![Program Output](docs/screenshots/programm2.png)

E. Reflection
During this project, I learned how to create and use classes and objects in Java. I practiced constructors, private fields, getters, setters, and methods. I also learned how to work with arrays of objects and connect different classes together. I also revised java because i learned it in 10th grade and its helps me to remind me. One of the challenges was understanding how objects interact with each other. This project helped me understand the importance of Object-Oriented Programming and how it makes code more organized and easier to maintain.

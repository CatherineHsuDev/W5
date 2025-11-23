# 📘 Course Enrollment and Grade Management System

A Java console application for managing students, courses, enrollment, and grading.

---

## 📌 Features

✔ Add new courses  
✔ Enroll students in courses  
✔ Assign grades to students  
✔ Calculate overall grades  
✔ Validate duplicate course codes and duplicate enrollments  
✔ Track global enrollment across all courses

---

Class Overview

1. Main Class

Provides the user interface

Reads admin input

Calls methods in CourseManagement

2. CourseManagement Class

Stores courses and students

Adds courses

Enrolls students

Assigns grades

Calculates final grades

3. Student Class

Stores name, ID, enrolled courses

Contains an inner class CourseGrade

Tracks grades for each enrolled course

4. Course Class

Stores course info and max capacity

Validates when a student can or cannot enroll

Has static variable tracking total enrollments across all courses

🧪 Command Prompt Testing Summary
✔ Duplicate course code
This course code has already been used.

✔ Duplicate student enrollment
Student is already enrolled in this course.

✔ Grade assignment

Before grading → 0
After grading → shows assigned grade

✔ Wrong input handling

Invalid menu number

Invalid student ID

Invalid grade input

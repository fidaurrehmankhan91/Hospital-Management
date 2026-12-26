# Hospital Management System

A console-based Java project for the Data Structure course.

## Features
- Add a patient with a priority (1 = critical, 2 = serious, 3 = normal)
- Treat the most urgent patient first
- Search a patient by ID
- Show the waiting list and treatment history

## Data Structures Used
| Structure | Purpose |
|---|---|
| HashMap | Patient records, search by ID |
| PriorityQueue | Waiting list by urgency |
| Stack | Treatment history |

## How to Run
```
javac HospitalManagement.java
java HospitalManagement
```

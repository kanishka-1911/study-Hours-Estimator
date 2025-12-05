# Study Hours Estimator ⌛

A simple Java console application to calculate and track your **weekly study hours** based on your daily schedule.  
It provides feedback on your study potential and helps you balance work, sleep, and relaxation.
This tool is beginner-friendly and demonstrates Java basics like:

 • Scanner for user input
 
 • Arithmetic calculations

 • Use of Helper Functions

 • Simple validation

 • Console output formatting

---

## Features

- Enter your daily schedule including:
  - Sleeping hours
  - Work hours
  - Relaxation hours on weekdays
  - Relaxation hours on weekends
- Calculates:
  - Available study hours per weekday
  - Available study hours per weekend day
  - Total study hours per week
- Provides feedback based on total weekly study hours.
- Allows clearing data to start fresh.
- User-friendly menu interface with input validation.

---
## Formula Used

Weekday Available Study Hours:
```bash
24 - sleep_hours - work_hours - weekday_relax - buffer
```

Weekend Available Study Hours:
```bash
24 - sleep_hours - weekend_relax - buffer
```

Total Weekly Study Hours:
```bash
weekday_hours * 5 + weekend_hours * 2
```

(buffer = 3 hours) for eating, travel, misc. activities.
Change it anytime inside the code.
## How to Use
 Run the program:

```bash
javac StudyHoursCalculator.java
java StudyHoursCalculator
```
---
## Example 
```bash
===== ⌛Study Hours Calculator =====
1.Enter Daily Schedule
2.View Study Hours Summary
3.Clear Data
4.Exit

Choose an option: 1

--- Enter Your Daily Schedule ---
How many hours do you sleep everyday?
7
How many hours do you work everyday?
8
Relaxation hours needed on weekdays?
2
Relaxation hours needed on weekends?
3

Data saved successfully!

===== ⏱️Study Hours Summary =====
Study hours per weekday: 4.0
Study hours per weekend day: 14.0
Total study hours per week: 38.0
Feedback: Great! You have strong weekly study potential!
```
---


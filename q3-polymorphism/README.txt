# Question 3: Polymorphism – Employee Payroll System

## 1. How to Run the Program

Open the terminal in the `q3-polymorphism` folder and run:

```bash
javac *.java
java PayrollTest
```

## 2. Explanation of Polymorphism

Polymorphism is an object-oriented programming principle that allows objects of different classes to be treated through a common parent class or interface.

In this program, different employee types, such as SalariedEmployee, HourlyEmployee, CommissionEmployee and Intern, inherit from a common Employee class.

Each subclass provides its own implementation of methods such as calculating pay and displaying employee details. This allows the program to process different employee types using a common reference while producing different results depending on the actual object.

Polymorphism makes the program flexible, reusable and easier to maintain.

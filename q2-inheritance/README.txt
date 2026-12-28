# Question 2: Inheritance – Transport Fare System

## 1. How to Run the Program

Open the terminal in the `q2-inheritance` folder and run:

```bash
javac *.java
java TransportTest
```

## 2. Explanation of the Final Method

The `getRegistrationNumber()` method in the parent class was declared as `final`. This means that subclasses cannot override or change its implementation.

When an attempt was made to override this method in a subclass, the Java compiler produced an error because final methods cannot be overridden.

The `final` keyword helps protect important methods from being modified by subclasses and ensures consistency in the program.

# Question 1: Encapsulation – Digital Wallet System

## 1. How to Run the Program

Open the terminal in the `q1-encapsulation` folder and run:

```bash
javac *.java
java WalletTest
```

## 2. Explanation of Encapsulation

Encapsulation is an object-oriented programming principle that combines data and methods into a single class while restricting direct access to the data.

In this program, the wallet's balance and PIN are declared private. This prevents other classes from accessing or modifying them directly. Public methods such as deposit, withdraw and transfer provide controlled access to the wallet's data.

This protects the wallet information, maintains data security and ensures that transactions follow the required rules.

# dcit201-assignment1-java-22443498
# DCIT 201 – Java Assignment 1

**Name:** Lilian Nuvor  
**Student ID:** 22443498

**GitHub Repository:** https://github.com/liliannuvor36-cmyk/dcit201-assignment1-java-22443498

## Question 1 – Encapsulation

**Folder:** `q1-encapsulation`

**How to run:**
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

**Program output:**
```text
Valid deposit: true
Invalid deposit: false
Ama's balance: GHS 6000.0
Wrong PIN withdrawal: false
Successful withdrawal: true
Withdrawal above balance: false
Withdrawal exceeding daily limit: false
Successful transfer: true
```

**Explanation:**  
Encapsulation protects the wallet's data by making its fields private and allowing access through public methods. This helps control deposits, withdrawals and transfers while protecting the balance and PIN.

## Question 2 – Inheritance

**Folder:** `q2-inheritance`

**How to run:**
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

**Program output:**
```text
Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 40.0
-------------------------
Reg: GR-2345-24 | Capacity: 18 | Route: Madina to Accra
Fare for 20 km: GHS 24.0
-------------------------
Reg: GR-3456-24 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 40.8
-------------------------
Reg: GR-4567-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 80.0
-------------------------
Reg: GR-5678-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20 km: GHS 165.0
```

**Explanation:**  
Inheritance allows subclasses such as Trotro, Taxi, IntercityBus and VipBus to inherit common properties and methods from the Vehicle superclass. A final method cannot be overridden by subclasses.

## Question 3 – Polymorphism

**Folder:** `q3-polymorphism`

**How to run:**
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

**Program output:**
```text
Staff ID: EMP001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.0
Staff ID: EMP002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 5700.0
Staff ID: EMP003 | Name: Akosua Boateng | Role: Commission | Pay: GHS 4000.0
Staff ID: EMP004 | Name: Yaw Owusu | Role: Intern | Pay: GHS 1200.0

Total Payroll: GHS 15900.0
10% Bonus for Ama: GHS 500.0
15% Bonus for Kojo: GHS 855.0

Employee Descriptions:
Fixed monthly pay: GHS 5000.0
Hours worked: 180.0
Sales total: GHS 20000.0
Fixed monthly pay: GHS 1200.0
```

**Explanation:**  
Polymorphism allows objects of different employee subclasses to be treated as Employee objects while providing their own implementations of methods such as calculating pay. This makes the payroll system flexible and reusable.

## Question 4 – Abstraction

**Folder:** `q4-abstraction`

**How to run:**
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

**Program output:**
```text
Channel: SMS | Recipient: 0241234567 | Message: Faculty notice: The examinatio... | Cost: GHS 0.05
Channel: Email | Recipient: student@example.com | Message: Your registration has been con... | Cost: GHS 0.0
Channel: Push Notification | Recipient: tok_12345678 | Message: A new notice is available in t... | Cost: GHS 0.0
FAILED: Invalid recipient
Channel: SMS | Recipient: 0201234567 | Message: This is a very long SMS messag... | Cost: GHS 0.1

Total Notification Cost: GHS 0.15000000000000002

Scheduling Notifications:
SMS scheduled for 2026-12-28 09:00
Email scheduled for 2026-12-28 09:00
SMS scheduled for 2026-12-28 09:00
```

**Explanation:**  
The abstract class Notification provides a common structure for different notification types. The subclasses implement the required methods. The Schedulable interface defines the scheduling behaviour. An abstract class cannot be instantiated directly; an attempt to create an object from it produces a compilation error.

## Use of AI

I used ChatGPT as a learning assistant to explain Java concepts, guide me through debugging and testing, and help organize the README documentation. I reviewed and ran the programs to check their outputs.
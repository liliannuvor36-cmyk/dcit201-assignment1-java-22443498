# Question 4: Abstraction – Student Notification Service

## 1. Why is Notification an Abstract Class?

The Notification class is abstract because it provides a common structure for all notification types, but it should not be used to create notification objects directly. Different notification channels, such as SMS, Email and Push Notification, have their own ways of validating recipients and calculating costs. The abstract methods require each subclass to provide its own implementation. This promotes code reuse and supports polymorphism.

## 2. Why is Schedulable an Interface?

Schedulable is an interface because it defines a behaviour that different notification classes can implement. Both SMS and Email notifications can be scheduled, while Push Notification cannot. Using an interface allows classes to share this behaviour without forcing every notification type to support scheduling.

## 3. Attempt to Instantiate the Abstract Class

The following code was used to test whether an object could be created directly from the Notification abstract class:

```java
Notification n = new Notification("0241234567", "Test message");
```

### Compiler Error

```text
AbstractTest.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Test message");
                         ^
1 error
```

### Explanation

The compiler produces this error because an abstract class cannot be instantiated directly. Instead, objects must be created from concrete subclasses such as SmsNotification, EmailNotification and PushNotification.
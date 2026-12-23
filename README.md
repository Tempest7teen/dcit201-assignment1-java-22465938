# DCIT 201 Assignment 1: Object-Oriented Programming in Java

- **Name:** Alvin Dziedzorm Avevor
- **Student ID:** 22465938
- **Repository:** https://github.com/Tempest7teen/dcit201-assignment1-java-22465938

## How to run

You need Java 17 or newer. Each question is in its own folder and runs on its own. Open a terminal in the repository folder, then:

**Question 1: Encapsulation**
```
cd q1-encapsulation
javac *.java
java WalletTest
```

**Question 2: Inheritance**
```
cd q2-inheritance
javac *.java
java VehicleTest
```

**Question 3: Polymorphism**
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

**Question 4: Abstraction**
```
cd q4-abstraction
javac *.java
java NotificationTest
```

---

## Question 1: Encapsulation (Mobile Money Wallet)

### Output
```
Deposit 10000 into Ama: true
Deposit -50 into Ama: false
Ama withdraws 200 with wrong PIN: false
Ama withdraws 500: true
Ama transfers 1000 to Kofi: true
Kofi withdraws 5000 (more than balance): false
Ama withdraws 4000 (breaks daily limit): false
Kofi changes PIN with wrong old PIN: false
Kofi changes PIN from 5678 to 4321: true
Kofi withdraws 100 with new PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Ama's transactions: 3
Kofi's transactions: 2
Ama Mensah (024****567): GHS 8500.00
Kofi Boateng (050****567): GHS 900.00
```

### Why there is no setBalance() or getPin()

The balance should only change through deposit(), withdraw() and transfer(), because those methods check the rules first: the amount must be positive, the PIN must be correct, and the daily limit must not be passed. A setBalance() method would let any code skip all of those checks and set the balance to whatever it wants.

There is no getPin() because the PIN is a secret. Outside code never needs to read it. It only needs to check whether a PIN someone typed is correct, and withdraw() and changePin() already do that inside the class.

### What could go wrong if balance were public

Any code could write something like `wallet.balance = 1000000;` and create money from nothing, or set the balance to a negative number. It could also change the balance without the transaction being counted, and without any check on the PIN or the daily limit. The wallet would no longer be able to protect its own data.

---

## Question 2: Inheritance (Transport Fares)

### Output
```
Vehicle
Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 35.00

Trotro
Reg: GT-5678-23 | Capacity: 18 | Route: Madina - Circle
Fare for 20 km: GHS 19.00

Taxi
Reg: GE-2468-22 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Taxi
Reg: GW-1357-21 | Capacity: 4 | A/C: No
Fare for 20 km: GHS 40.00

IntercityBus
Reg: GN-9090-24 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00

VipBus
Reg: GS-4321-25 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

### Class hierarchy
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Trying to override getRegistrationNumber() in Taxi

I added this method to Taxi:

```java
@Override
public String getRegistrationNumber() {
    return "FAKE";
}
```

Compiler error:
```
Taxi.java:27: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

getRegistrationNumber() is declared `final` in Vehicle, and a final method cannot be overridden by any subclass. The compiler stops the program before it can run. This protects the registration number, because no subclass can change what it returns. I removed the method afterwards so the code compiles again.

---

## Question 3: Polymorphism (Staff Payroll)

### Output
```
S001 | Ama Mensah | Salaried | GHS 4500.00
S002 | Kwame Owusu | Hourly | GHS 4750.00
S003 | Efua Asante | Commission | GHS 3500.00
S004 | Yaw Boateng | Intern | GHS 1200.00
Total payroll: GHS 13950.00
Bonus for Ama Mensah (10%): GHS 450.00
Bonus for Ama Mensah (15%): GHS 675.00
Ama Mensah is on a fixed amount.
Kwame Owusu worked 180.0 hours.
Efua Asante sold GHS 30000.00 worth of goods.
Yaw Boateng is on a fixed amount.
```

### Compile-time and run-time polymorphism

**Compile-time polymorphism** is the two overloaded `calculateBonus` methods in Payroll. They have the same name but different parameters: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler decides which one to call based on how many arguments are passed.

**Run-time polymorphism** is the overridden methods. calculatePay() and getRole() are overridden in HourlyEmployee and CommissionEmployee, and getRole() is overridden in Intern. When `totalPayroll()` or `toString()` calls `calculatePay()` or `getRole()`, Java decides while the program is running which version to use, based on the actual object.

### Why each employee prints the correct role

The array type is `Employee[]`, but each slot holds an actual object: an HourlyEmployee, a CommissionEmployee, an Intern or a plain Employee. When `toString()` calls `getRole()` and `calculatePay()`, Java uses the version from the object's real class, not from the variable's type. That is why toString() calls those methods instead of using the fields directly: each subclass gets to supply its own role and pay, even though toString() is only written once, in Employee.

---

## Question 4: Abstraction (Student Notification Service)

### Output
```
SENT [SMS] to 0241234567: "Lectures resume on Monday." (GHS 0.05)
SENT [SMS] to 0501234567: "Reminder: DCIT 201 Assignment ..." (GHS 0.10)
SENT [Email] to ama.mensah@st.ug.edu.gh: "Your exam timetable has been p..." (GHS 0.00)
FAILED [Email] invalid recipient: kofi.gmail
SENT [Push] to tok_abc123xyz: "New grade posted for DCIT 201." (GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-10 08:00
SMS to 0501234567 scheduled for 2027-01-10 08:00
Email to ama.mensah@st.ug.edu.gh scheduled for 2027-01-10 08:00
```

### Trying new Notification(...) in main

I added this line to main in NotificationTest:

```java
Notification n = new Notification("0241234567", "Hello");
```

Compiler error:
```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

Notification is an abstract class, so you cannot create an object from it directly. It has abstract methods (getChannel(), isValidRecipient() and getCost()) with no body, so a plain Notification would not know what channel it is, whether its recipient is valid, or how much it costs. You can only create objects from the subclasses that fill in those methods: SmsNotification, EmailNotification and PushNotification. I removed the line afterwards so the code compiles again.

### Why Notification is an abstract class and Schedulable is an interface

Notification is an abstract class because every notification shares real data and code: a recipient, a message, their getters, and the send() method, which works the same way for every channel. An abstract class can hold fields and finished methods, while still forcing subclasses to write the parts that differ.

Schedulable is an interface because scheduling is an extra ability that only some notifications have. SMS and email can be scheduled, but push cannot. An interface lets a class add that ability with `implements Schedulable` without changing the class it extends. A class can only extend one class but can implement many interfaces, so Schedulable can be added only where it is needed.

---

## AI use statement

I used Claude to assist in this assignment. It helped me understand the code and the concepts behind it, helped me correct errors in my code, helped me polish my code and helped generate this README.
# DCIT 201: Programming I, Assignment 1

## a) Student details

- **Name:** Lewis-Sottie Emmanuella Edem Afie
- **Student ID:** 22574716

## b) Repository

https://github.com/wysdem-cyber/dcit201-assignment1-java-22574716

## c) How to run each question

JDK 16 or later is required (the code uses pattern matching with `instanceof`). Start from the top folder of the repository.

**Question 1: Encapsulation**

```bash
cd q1-encapsulation
javac *.java
java WalletTest
cd ..
```

**Question 2: Inheritance**

```bash
cd q2-inheritance
javac *.java
java VehicleTest
cd ..
```

**Question 3: Polymorphism**

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
cd ..
```

**Question 4: Abstraction**

```bash
cd q4-abstraction
javac *.java
java NotificationTest
cd ..
```

## d) Output of each question

### Question 1: Encapsulation

```text
--- Deposits ---
Deposit 8000: successful
Deposit -50: rejected
Deposit 0: rejected
--- Withdrawals and transfers ---
Withdraw 100 with wrong PIN: rejected
Withdraw 0: rejected
Withdraw 500: successful
Transfer 1000 to Kofi: successful
Transfer with wrong PIN: rejected
Transfer to null: rejected
Transfer to same wallet: rejected
Kofi withdraws 2000 (more than balance): rejected
--- Daily limit: GHS 5000.0 ---
Withdraw 4000 (total would be 5500): rejected
Transfer 4000 (total would be 5500): rejected
Withdraw 3500 (total is exactly 5000): successful
Withdraw 1 more: rejected
--- PIN change ---
Wrong old PIN: rejected
New PIN not 4 digits: rejected
Valid change: successful
Withdraw 1 with old PIN: rejected
Kofi changes PIN: successful
Kofi withdraws 100 with new PIN: successful
--- Invalid wallets ---
Caught: Phone number must be 10 digits starting with 0
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
--- Getters ---
Owner: Ama Mensah
Phone: 0241234567
Masked phone: 024****567
Balance: GHS 3000.00
Ama's transactions: 4
Kofi's transactions: 2
--- Final wallets ---
Ama Mensah (024****567): GHS 3000.00
Kofi Boateng (055****321): GHS 900.00
```

### Question 2: Inheritance

```text
--- Fares for a 20 km trip ---
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare: GHS 42.00
Reg: AS-9012-22 | Capacity: 45 | Company: STC
Fare: GHS 50.00
Reg: GT-3456-25 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare: GHS 75.00
--- Other cases ---
Reg: GE-1111-21 | Capacity: 4 | A/C: No
Fare: GHS 35.00
Reg: GN-2222-20 | Capacity: 30 | Company: VIP | Wi-Fi: No
Fare: GHS 75.00
getCompany(): STC
getRegistrationNumber(): AS-3333-19
getCapacity(): 45
```

### Question 3: Polymorphism

```text
--- Staff ---
S001 | Akua Owusu | Salaried | GHS 4500.00
H002 | Yaw Darko | Hourly | GHS 3560.00
C003 | Efua Asante | Commission | GHS 3500.00
I004 | Kwame Ofori | Intern | GHS 1200.00
Total payroll: GHS 12760.00
--- Bonus for Akua Owusu ---
Default (10%): GHS 450.00
Custom (15%): GHS 675.00
--- Descriptions ---
Akua Owusu is on a fixed amount.
Yaw Darko worked 172.0 hours.
Efua Asante sold GHS 30000.00.
Kwame Ofori is on a fixed amount.
--- No overtime ---
H005 | Adwoa Sarpong | Hourly | GHS 3200.00
H006 | Kojo Appiah | Hourly | GHS 2000.00
```

### Question 4: Abstraction

```text
--- Sending ---
SMS to 0241234567: Lectures start on Monday. (cost: GHS 0.05)
SMS to 0557654321: Reminder: Reminder: Reminder: ... (cost: GHS 0.10)
FAILED: invalid SMS recipient: 12345
Email to student@st.ug.edu.gh: Your examination timetable has... (cost: GHS 0.00)
FAILED: invalid Email recipient: student.ug@edu
Push to tok_a1b2c3d4: New grade posted. (cost: GHS 0.00)
FAILED: invalid Push recipient: tok_123
Total cost: GHS 0.15
--- Scheduling ---
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0557654321 scheduled for 2027-01-11 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-11 08:00
```

## e) "In your README" answers

### Question 1

**Why is there no `setBalance()` or `getPin()`?**
A `setBalance()` method would let any code set the balance to any value without passing the rules. Money should only move through `deposit()`, `withdraw()` and `transfer()`, which validate the amount and count the transaction. A `getPin()` method would let other code read the secret and then use it to withdraw or transfer money. The class only needs to check whether a given PIN is correct, so it never has to hand the PIN out.

**What could go wrong if `balance` were public?**
Any class could write `wallet.balance = 1000000;` or `wallet.balance = -500;`. This would create money from nothing or leave a negative balance. It would also skip the PIN check, the daily limit and the transaction count, so the records could no longer be trusted.

### Question 2

**Class hierarchy**

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Trying to override `getRegistrationNumber()` in `Taxi`**

This method was temporarily added to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI";
}
```

The compiler reported:

```text
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, and a subclass cannot override a `final` method. This guarantees that every kind of vehicle reports its real registration number. The method was removed afterwards so that the program compiles.

### Question 3

**Compile-time polymorphism** is the method overloading in `Payroll`: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler chooses between them from the arguments in the call.

**Run-time polymorphism** is the method overriding. `HourlyEmployee` and `CommissionEmployee` override `calculatePay()` and `getRole()`, and `Intern` overrides `getRole()`. The calls to these methods inside `toString()` and `totalPayroll()` run the version that belongs to the actual object.

**Why does each employee print the correct role when the array type is `Employee[]`?**
The array type only controls which methods the compiler allows us to call. Each element still refers to an object of its own class. When `getRole()` is called, Java looks at the class of that object while the program is running and runs its version (dynamic method dispatch).

### Question 4

**Trying `new Notification(...)` in `main`**

This line was temporarily added to `NotificationTest`:

```java
Notification n = new Notification("0241234567", "Hi");
```

The compiler reported:

```text
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

`Notification` is abstract: it has methods with no body (`getChannel()`, `isValidRecipient()` and `getCost()`), so a plain `Notification` object would be incomplete. Only concrete subclasses that implement all three can be created. The line was removed afterwards so that the program compiles.

**Why is `Notification` an abstract class while `Schedulable` is an interface?**
`Notification` holds state and behaviour that every channel shares: the `recipient` and `message` fields, a constructor, getters and the `final` method `send()`. An abstract class can provide all of these and still leave the channel-specific methods to subclasses. `Schedulable` describes an extra ability that only some notifications have. SMS and email implement it, but push does not. A class can extend only one class but can implement several interfaces, so an interface suits an optional ability.



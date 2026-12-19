# DCIT201 Assignment 1: OOP Principles in Java

- **Name:** <Your Full Name>
- **Student ID:** <Your Student ID>
- **Repository:** https://github.com/<your-username>/dcit201-assignment1-java-<studentID>

Requires Java 16 or later (Q3 and Q4 use pattern matching with `instanceof`).

## How to run

```
cd q1-encapsulation && javac *.java && java WalletTest
cd q2-inheritance   && javac *.java && java VehicleTest
cd q3-polymorphism  && javac *.java && java PayrollTest
cd q4-abstraction   && javac *.java && java NotificationTest
```

## Question 1: Encapsulation

```
Valid deposit of 6000 (Ama): true
Invalid deposit of -50 (Ama): false
Invalid deposit of 0 (Ama): false
Withdraw 100 with wrong PIN: false
Withdraw 200 with right PIN: true
Withdraw -10 with right PIN: false
Transfer 300 Ama -> Kofi: true
Transfer to null: false
Transfer to self: false
Transfer with wrong PIN: false
Kofi withdraws 1000 (balance is 300): false
Ama withdraws 4400 (total today 4900): true
Ama withdraws 200 (would make 5100 > limit): false
Change PIN with wrong old PIN: false
Change PIN to 3 digits: false
Change PIN correctly: true
Kofi withdraws 50 with old PIN: false
Kofi withdraws 50 with new PIN: true
Caught invalid phone: Phone number must be 10 digits starting with 0
Caught invalid PIN: PIN must be exactly 4 digits
Ama transactions: 4
Kofi transactions: 2
Ama Mensah (024****567): GHS 1100.00
Kofi Boateng (055****543): GHS 250.00
```

**Why no `setBalance()` and no `getPin()`?** A setter for the balance would let any code write `wallet.setBalance(1000000)` and skip the rules in `deposit()`, `withdraw()` and `transfer()` (positive amounts, correct PIN, enough money, daily limit). A `getPin()` would hand the secret to any caller, who could then withdraw from the wallet. If `balance` were public, any class could change it directly: set it to a huge number, make it negative, or change it without updating `withdrawnToday` and `transactionCount`, so the wallet's data would become inconsistent and could not be trusted.

## Question 2: Inheritance

```
Reg: GR-0001-24 | Capacity: 10
  Fare for 20 km: GHS 35.00

Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
  Fare for 20 km: GHS 18.00

Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 48.00

Reg: GT-9999-23 | Capacity: 4 | A/C: No
  Fare for 20 km: GHS 40.00

Reg: AS-4321-22 | Capacity: 60 | Company: OA Travel
  Fare for 20 km: GHS 50.00

Reg: GW-7777-25 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare for 20 km: GHS 75.00
```

**Class hierarchy**

```
Vehicle
 |-- Trotro
 |-- Taxi
 |-- IntercityBus
      |-- VipBus
```

**Overriding `getRegistrationNumber()` in `Taxi`** produced this compiler error:

```
Taxi.java:4: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "x"; }
                  ^
  overridden method is final
```

The method is declared `final` in `Vehicle`, which means no subclass is allowed to change it. This guarantees that a registration number is always read the same way for every kind of vehicle.

## Question 3: Polymorphism

```
S001 | Esi Owusu | Salaried | GHS 4500.00
H001 | Yaw Darko | Hourly | GHS 3800.00
C001 | Abena Asare | Commission | GHS 3500.00
I001 | Nana Addo | Intern | GHS 1200.00

Total payroll: GHS 13000.00
Default bonus (10%) for Yaw Darko: GHS 380.00
Bonus (15%) for Yaw Darko: GHS 570.00

Esi Owusu is on a fixed amount.
Yaw Darko worked 180.0 hours.
Abena Asare sold GHS 30000.00.
Nana Addo is on a fixed amount.
```

**Compile-time polymorphism:** the two overloaded `calculateBonus` methods in `Payroll`. The compiler chooses which one to call from the number of arguments.

**Run-time polymorphism:** `calculatePay()` and `getRole()` overridden in the subclasses, and `toString()` which calls them. The loop over `Employee[]` and `totalPayroll()` also rely on it.

**Why each employee prints the correct role:** the array type `Employee[]` only decides which methods may be called. Which version runs is decided at run time by the real object stored in each slot (dynamic dispatch). So a `HourlyEmployee` object runs `HourlyEmployee.getRole()` even when it is referred to as an `Employee`.

## Question 4: Abstraction

```
SMS long message length: 260 characters

SENT [SMS] to 0241234567: "Lectures resume on Monday at 8..." (cost GHS 0.05)
SENT [SMS] to 0551112222: "Dear student, the end of semes..." (cost GHS 0.10)
FAILED [SMS]: invalid recipient '12345'
SENT [Email] to student@st.ug.edu.gh: "Your lab marks are now availab..." (cost GHS 0.00)
FAILED [Email]: invalid recipient 'not-an-email'
SENT [Push] to tok_abcdef123456: "Quiz tomorrow in the main lab." (cost GHS 0.00)
FAILED [Push]: invalid recipient 'tok_short'

Total cost of valid notifications: GHS 0.15

SMS to 0241234567 scheduled for 2026-12-21 08:00
SMS to 0551112222 scheduled for 2026-12-21 08:00
Email to student@st.ug.edu.gh scheduled for 2026-12-21 08:00
```

**`new Notification(...)` in `main`** produced this compiler error:

```
BadTest.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
```

An abstract class has methods with no body (`getChannel()`, `isValidRecipient()`, `getCost()`), so an object of it would not know how to behave. Only concrete subclasses can be created.

**Abstract class vs interface:** `Notification` is a real "is-a" parent: it holds shared state (recipient, message) and shared code (`send()`), and every notification has these. `Schedulable` is only an ability that some notifications have (SMS and email, but not push), so it is an interface. A class can extend only one class but implement many interfaces, and unrelated classes can share the same ability.

## AI use statement

<Write this yourself and make it honest. For example: "I used Claude to help me understand the questions and to produce a first version of the code, which I then read, tested and can explain line by line." Or say you did not use AI.>

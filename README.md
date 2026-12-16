# dcit201-assignment1-java-22433455
DCIT201 ASSIGNMENT 1: JAVA OOP
Name: Jason Awuku Afari
Student ID: 22433455
Repository:https://github.com/JaycnCodes/dcit201-assignment1-java-22433455

How to run

Each question compiles and runs on its own. 
First open a terminal and go into the repository folder 
cd dcit201-assignment1-java-22433455

Then, for each question, go into its folder, compile and run.

Question 1 Encapsulation: cd q1-encapsulation, javac *.java, java WalletTest


Question 2 Inheritance: cd q2-inheritance, javac *.java, java VehicleTest

Question 3 Polymorphism: cd q3-polymorphism, javac *.java, java PayrollTest

Question 4 Abstraction: cd q4-abstraction, javac *.java, java NotificationTest

Question 1: Encapsulation(Mobile Money Wallet) Output:
```
Deposits
Deposit 2000 (valid): true
Deposit -50 (invalid):false

Withdrawals
Withdraw 500, wrong PIN:false
Withdraw 500, correct PIN: true

Transfers
Transfer 300 from Ama to Kofitrue
Transfer to null: false
Transfer to self: false

Limits
Withdraw 1500 (more than balance): false
Withdraw 4500(breaks daily limit): false

PIN change
Change PIN, wrong old PIN: false
Change PIN, new PIN too short: false
Change PIN, valid: true
Withdraw 100 with old PIN: false
Withdraw 100 with new PIN: true

Invalid wallets
Caught: Phone number must be 10 digits starting with 0

Final state
Ama Mensah (024****345): GHS 11100.00| transactions: 5
Kofi Boateng (055****379): GHS 300.00| transactions: 1
```
Answer:
The class has no setBalance() because the balance must only change through changes in deposit(),withdraw() and transfer().These functions ensure that the rules (positive amount,correct PIN, enough money, daily limit) are being followed. A setBalance() will skip all that. There is no getPin() because the PIN is meant to be a secret. Nothing outside the class needs to read it.

If balance were public, any code would be able to create money out of nothing and bypass the set rules.

Question 2: Inheritance (Transport Fares)
```
Class hierarchy:
--Trotro
--Taxi
--IntercityBus
    --VipBus
   ```
Output:
```
Fares for a 20.0km trip
Reg:GE-5532-24 | Capacity:15| Route: Madina-Circle
Fare: GHS 18.00

Reg:GW-2136-23 | Capacity:4| A/C:Yes
Fare: GHS 42.00

Reg:GX-7695-24 | Capacity:50 | Company: STC
Fare: GHS 60.00

Reg:GA-5390-21 | Capacity:40 | Company: VIP Jeoun | Wi-Fi: Yes
Fare: GHS 90.00
```

Compiler error from overriding getRegistrationNumber() in Taxi:
```
PS C:\Users\Kawuk\Desktop\DCIT201 ASSIGNMENT\dcit201-assignment1-java-22433455\q2-inheritance> javac *.java
Taxi.java:33: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber(){
^
overridden method is final
1 error
```
Answer:
getRegistrationNumber() is declared final in Vehicle, and a final method cannot be overriden. The compiler therefore rejects the @Override in Taxi with "overridden method is final." The registration number identifies a vehicle, so no subclass should be able to change how it is returned.

Question 3:Polymorphism(Staff Payroll):
Output:
```
PS C:\Users\Kawuk\Desktop\DCIT201 ASSIGNMENT\dcit201-assignment1-java-22433455\q3-polymorphism> java PayrollTest
S001 |Ama Mensah |Salaried | GHS 4500.00
H001 |Kofi Boateng |Hourly | GHS 2850.00
C001 |Esi Owusu |Commission | GHS 3500.00
I001 |Yaw Darko |Intern | GHS 1200.00

Total payroll: GHS 12050.00
Default bonus (10%) for Ama Mensah: GHS 450.00
15% bonus for Ama Mensah: GHS 675.00

Ama Mensah is on a fixed amount.
Kofi Boateng worked 180.0 hours.
Esi Owusu sold GHS 30000.00 in total.
Yaw Darko is on a fixed amount.
```

Answer:
Compile-time polymorphism is shown by the two calculateBonus() methods in Payroll, calculateBonus(Employee e) and calculateBonus(Employee e, double percent). The compiler chooses which one to call from the number and types of arguments, before the program runs.
Run-time polymorphism is shown by calculatePay() and getRole(), which HourlyEmployee, CommissionEmployee and Intern override. It is used in totalPayroll(),where e.calculatePay() runs the version belonging to each object, and in Employee.toString(), which calls getRole() and calculatePay().
Each employee prints the correct role even though the array type is Employee[] because the array type only decides which methods can be called. Which version of an overridden method runs depends on the real class of the object, and java works that out at run time.

Question 4: Abstraction(Student Notification Service):
Output:
```
Sending all
[SMS] To: 0234580992 | Message: Lectures resume on Monday.  | Cost: GHS0.05
[SMS] To: 0546234560 | Message: Exam timetable update. Exam ti... | Cost: GHS0.10
FAILED: invalid recipient '12345' for SMS
[Email] To: student@ug.edu.gh | Message: Fee reminder | Cost: GHS0.00
FAILED: invalid recipient 'student-at-ug-edu.gh' for Email
[Push] To: tok_abc123jhx706 | Message: New notice on the portal. | Cost: GHS0.00
Total cost: GHS 0.15

Scheduling for 2026-12-20 09:00
SMS to 0234580992 scheduled for 2026-12-20 09:00
SMS to 0546234560 scheduled for 2026-12-20 09:00
Email to student@ug.edu.gh scheduled for 2026-12-20 09:00
```

Compiler error from new Notification(...):
```
PS C:\Users\Kawuk\Desktop\DCIT201 ASSIGNMENT\dcit201-assignment1-java-22433455\q4-abstraction> javac *.java
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
Notification n = new Notification ("0241234572", "Hello");
^
1 error
```

Answer:
Notification is abstract, so it cannot be instantiated: it has abstract methods with no body, so an object of it would have methods that cannot run. There is also no such thing as a notification that is none of SMS,email or push. The compiler stops the mistake
Notification is an abstract class because all notifications share state and code. An interface cannot hold instance fields or constructor. Schedulable is an interface because scheduling is an ability that only some notificaations have, not a kind of notification.\

AI tool statement:
I used Claude to assist me in explaining concepts I did not understand and to help me debug my code aswell. I also used it to help explain the answers used in the README.



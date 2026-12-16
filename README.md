# dcit201-assignment1-java-22433455
DCIT201 ASSIGNMENT 1: JAVA OOP
Name: Jason Awuku Afari
Student ID: 22433455
Repository:https://github.com/JaycnCodes/dcit201-assignment1-java-22433455

How to run
Each question compiles and runs on its own. First open a terminal and go into the repository folder 
cd dcit201-assignment1-java-22433455
Then, for each question, go into its folder, compile and run
Question 1 Encapsulation: cd q1-encapsulation, javac *.java, java WalletTest
Question 2 Inheritance: cd q2-inheritance, javac *.java, java VehicleTest
Question 3 Polymorphism: cd q3-polymorphism, javac *.java, java PayrollTest
Question 4 Abstraction: cd q4-abstraction, javac *.java, java NotificationTest

Question 1: Encapsulation(Mobile Money Wallet) Output:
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
Answer:
The class has no setBalance() because the balance must only change through changes in deposit(),withdraw() and transfer().These functions ensure that the rules (positive amount,correct PIN, enough money, daily limit) are being followed. A setBalance() will skip all that. There is no getPin() because the PIN is meant to be a secret. Nothing outside the class needs to read it.

If balance were public, any code would be able to create money out of nothing and bypass the set rules.

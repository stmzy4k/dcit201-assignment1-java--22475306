# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

Name: Richmond Awinibuno Azuntaaba
Student ID:22475306
Public Repository: https://github.com/stmzy4k/dcit201-assignment1-java--22475306

#How to compile and run

No 'package' statements are used; compile and run each question from its folder:


 ##Q1 - Encapsulation 
 ''' powershell
 cd q1-encapsulation
 javac *.java
 java WalletTest

 OUTPUT

Valid deposit(6000.00): true
Invalid deposit(-50.00): false
Invalid deposit(0.00): false
Withdraw 200.00 wrong PIN: false
Withdraw 500.00 valid PIN: true
Transfer 1200.00 Ama -> Kwame: true
Transfer to self reject: false
Transfer to null rejected: false
Withdraw larger than balance: false
Top up Kwame for daily-limit test: true
Withdraw 3500.00 (breaks 5000 daily limit): false
Change PIN (wrong old PIN): false
Change PIN (invalid new PIN): false
Change PIN (valid): true
Withdraw 100.00 with new PIN: true
Caught invalid phone number: Phone number must be 10 digits starting with 0.

--- Final Wallet States ---
Ama Mensah (024****674): GHS 4200.00 | Transactions: 4
Kwame Boateng (055****373): GHS 5200.00 | Transactions: 2



##Q2- Inheritance
cd q2-inheritance
javac *.java
java VehicleTest

OUTPUT

Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina | 20 km Fare: GHS 19.00
Reg: GW-4512-23 | Capacity: 4 | A/C: Yes | 20 km Fare: GHS 48.00
Reg: GT-8821-22 | Capacity: 45 | Company: STC | 20 km Fare: GHS 55.00
Reg: GR-9901-24 | Capacity: 36 | Company: VIP Jeoun | Wi-Fi: Yes | 20 km Fare: GHS 97.50

##Q3- Polymorphism
cd q3-polymorphism
javac *.java
java PayrollTest

OUTPUT

===Staff Payroll ===
STF-001 | Ama Mensah | Salaried | GHS 3500.00
STF-002 | Kwame Boateng | Hourly | GHS 4562.50
STF-003 | Akua Serwaa | Commission | GHS 3200.00
STF-004 | Kofi Owusu | Intern | GHS 1200.00

Total Payroll: GHS 12462.50
Akua Serwaa 10% Bonus: GHS 320.00
Akua Serwaa 15% Bonus: GHS 480.00

=== Describe ===
Ama Mensah is on fixed amount.
Kwame Boateng worked 175.0 hours.
Akua Serwaa made GHS 15000.00 in sales.
Kofi Owusu is on fixed amount.

##Q4- Abstraction
cd q4-abstraction
javac *.java
java NotificationTest

OUTPUT

=== Dispatching ===
[SMS -> +233504779845] Lab reminder at 2 PM.
[Email ->  student@ug.edu.gh | DCIT 201] Assignment open.
[Push -> Rose (fwae_21)] New list done.

=== Status ===
SMS sent: true | Scheduled: 2026-12-23 14:20
Email sent: true | Scheduled: 2026-12-23 14:20
Push sent: true


##. "In Your README" answers

Q1-Encapsulation
Private fields (balance, pin, dailyLimit, etc.) are guarded behind validation, PIN checks, and transfer/limit rules so external code cannot corrupt wallet state.

Q2-Inheritance
Vehicle holds shared vehicle attributes and defaults, while Trotro, Taxi, IntercityBus, and VipBus extend it and override fare/summary logic using super.

Q3-Polymorphism
Payroll processes heterogeneous Employee subclasses through overridden pay and description methods without branching on concrete types.


Q4-Abstraction
Notification and Schedulable define the dispatch/scheduling contract while hiding channel-specific formatting and delivery details inside each subclass.



##. AI Usage
AI tools were used to explain OOP concepts, debug compiler/runtime errors, and structure documentation and verification steps. All submitted Java implementations were compiled, tested, and verified locally.
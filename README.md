# Online Banking System
A simple **Java 8 console-based Online Banking System** built using **Object-Oriented Programming (OOP)** concepts.  
This project allows users to manage bank accounts, perform deposits and withdrawals, and view transaction history through a console-based menu.


### Features

- **Create Account:** Add new bank accounts with Account Number, Name, and Initial Balance  
- **Deposit Money:** Deposit funds into any account  
- **Withdraw Money:** Withdraw funds if sufficient balance is available  
- **View Account:** Check account details and transaction history  
- **View All Accounts:** List all accounts in the system  
- **Transaction History:** Tracks all deposits, withdrawals, and account creation  
- Demonstrates Java 8 features like **Streams**, **Optional**, and **ArrayList**  



## Project Structure

OnlineBankingSystem/
├── Account.java # Represents a bank account
├── Transaction.java # Represents a transaction (Deposit/Withdrawal)
├── BankService.java # Handles all banking operations (CRUD + transactions)
├── Main.java # Runs the console menu and interacts with user
└── README.md # Project documentation

yaml
Copy code

---

## How to Run

### Step 1: Open Terminal in Project Folder
```bash
cd C:\OnlineBankingSystem
Step 2: Compile Java Files
bash
Copy code
javac Account.java Transaction.java BankService.java Main.java
Step 3: Run the Program
bash
Copy code
java Main
You will see a menu:
=== Online Banking System ===
1. Create Account
2. Deposit
3. Withdraw
4. View Account
5. View All Accounts
6. Exit

Enter choice:
Enter the number corresponding to the action you want
Add, deposit, withdraw, or view accounts easily

Example Usage
Create Account: Account No: 101, Name: Ansh, Balance: 5000
Deposit: Account No: 101, Amount: 2000
Withdraw: Account No: 101, Amount: 1500
View Account: Shows current balance and transaction history

Technologies Used
Java 8
Object-Oriented Programming (OOP)
Console-based UI
Java Collections (ArrayList)
Java 8 Streams & Optional

Why This Project?
This project demonstrates:
Practical application of OOP principles
Handling real-world banking operations
Using Java 8 features like Streams and Optional

Author
Ansh Kumar Singh




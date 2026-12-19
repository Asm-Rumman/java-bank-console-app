# Java Bank Console App

A menu-driven banking program for the terminal, written in plain Java with no libraries.

## Features
- Open accounts with an owner name and opening deposit (account numbers start at 1001)
- Deposit, withdraw and transfer between accounts
- Custom InsufficientFundsException plus validation of amounts and account numbers
- Invalid numeric input is caught and reported instead of crashing
- Data is kept in memory only; it is lost when the program exits

## How to run
Needs JDK 17 or newer (the code uses switch arrows).

~~~
javac BankApp.java
java BankApp
~~~

## Possible next steps
Save accounts to a file or database, add PIN login, and add transaction history.

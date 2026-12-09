# Java Bank Account System

A Java console application that features user setup, input validation, password management, and an interactive banking menu.

## Features

* **User Setup & Validation:** Prompts for a username, ensures a non-negative starting balance, and requires a non-empty password.
* **Interactive Transaction Menu:** Allows users to check account info (with masked passwords), change their password, deposit funds, and withdraw cash.
* **Safe Input Handling:** Uses `Scanner` helper methods to validate integer inputs and pause console transitions cleanly.

## How to Run

1. Compile the code using the Java compiler:

   ```bash
   javac Bankaccount.java
   ```
2. Run the compiled program:

   ```bash
   java Bankaccount
   ```

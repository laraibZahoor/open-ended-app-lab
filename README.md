# open-ended-app-lab
Smart Expense Tracker
Take control of your money, one transaction at a time.
A simple, offline-first Android application for recording income and expenses, reviewing transaction activity, and understanding monthly savings.
Built with Java · XML · SQLite · Android Studio

About the Project
Smart Expense Tracker is an Android application designed to help users keep track of their personal finances in one place. Users can record money they receive and spend, organize transactions by category, and view a summary of their financial activity.
The application stores transaction records locally using SQLite, so its core features work without an internet connection. Its straightforward interface makes everyday expense tracking easy and accessible.
Key Features
Feature
Description
Dashboard
View total income, total expenses, and available balance.
Add Transaction
Record an income or expense with an amount, category, date, and optional description.
Transaction History
Review saved transactions in a scrollable list using RecyclerView.
Delete Transaction
Long-press a transaction and confirm to delete it.
Monthly Report
See current-month income, expenses, and net savings.
Offline Database
Keep transaction data saved locally on the device using SQLite.
Screen Navigation
Move between app screens using Android Activities and Intents.
Screens in the App
Dashboard — An overview of balance, income, expenses, and recent transactions.
Add Transaction — A form for entering income or expense details.
Transaction History — A list of previously saved transactions.
Monthly Report — A summary of income, expenses, and savings for the current month.
Technology Stack
Language: Java
UI: XML layouts
Database: SQLite
List component: RecyclerView
Navigation: Android Activities and Intents
IDE: Android Studio
Minimum Android version: Android 6.0 (API 23)
How It Works
The user opens the dashboard to see their current financial summary.
The user adds an income or expense through the transaction form.
The app validates the entered amount and required date.
The transaction is saved in the local SQLite database.
The dashboard and history screen read the saved records from the database.
The monthly report calculates income, expenses, and net savings for the current month.
Balance calculation:
Available Balance = Total Income - Total Expenses
Net savings calculation:
Net Savings = Current-Month Income - Current-Month Expenses
Project Structure
ExpenseTracker/
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/expensetracker/
│           │   ├── MainActivity.java
│           │   ├── AddExpenseActivity.java
│           │   ├── HistoryActivity.java
│           │   ├── ReportActivity.java
│           │   ├── DatabaseHelper.java
│           │   ├── Transaction.java
│           │   └── TransactionAdapter.java
│           ├── res/
│           │   ├── drawable/
│           │   ├── layout/
│           │   └── values/
│           └── AndroidManifest.xml
├── build.gradle
├── settings.gradle
└── README.md
Getting Started
Requirements
Android Studio
Android SDK (API 35 compile SDK)
Android phone with USB debugging enabled, or an Android emulator
Internet connection for the initial Gradle dependency download
Open and Run
Clone or download this repository.
Open Android Studio.
Select File → Open and choose the ExpenseTracker project folder.
Wait for Gradle sync to complete.
Connect an Android device or start an emulator.
Press Run to install and launch the app.
Build the APK
In Android Studio, select:
Build → Build Bundle(s) / APK(s) → Build APK(s)
The debug APK is normally generated at:
app/build/outputs/apk/debug/app-debug.apk
Database Design
The app uses a local SQLite database named expense_tracker.db.
The transactions table stores:
Column
Description
id
Unique transaction ID
type
Income or Expense
amount
Transaction amount
category
Transaction category
date
Transaction date
description
Optional transaction details
Transaction data remains stored after the app is closed. Uninstalling the app or clearing its storage removes the local database.
Example Categories
Food
Shopping
Transport
Education
Bills
Health
Salary
Other
Future Enhancements
The following features can be added in future versions:
Edit existing transactions
Search and filter transactions
Monthly budget setting and budget alerts
Charts for visual spending analysis
Export financial reports
Optional cloud backup and synchronization
Academic Purpose
This project is developed for the Open Ended Android App Development Lab. It demonstrates practical use of Android Activities, Intent-based navigation, XML user interfaces, SQLite database operations, RecyclerView, and form validation.

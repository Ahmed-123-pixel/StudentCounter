Student Counter Android Application

Project Description

Student Counter is an Android application developed using Java and XML in Android Studio. It uses Firebase Cloud Firestore to store and retrieve student records.

The application allows users to enter a student's name and section, save the information to Firestore, and view all registered students.

Technologies Used

Android Studio

Java

XML

Firebase Cloud Firestore

Git and GitHub

Features

Add student records with name and section.

Automatically generate sequential student IDs (Student-01, Student-02, Student-03, etc.).

Store student records in Firebase Cloud Firestore.

Maintain the student counter after closing and reopening the application.

View all registered students.

Validate empty input fields.

Display student records with their document IDs, names, and sections.

Firestore Database Structure

Collection: students

Each student document contains:

name: Student name

section: Student section

Example document IDs:

Student-01

Student-02

Student-03

Collection: metadata

Document:

studentCounter

Field:

count: Stores the latest student number.

How to Run the Project

Clone or download this repository.

Open the project in Android Studio.

Create or select a Firebase project.

Enable Cloud Firestore.

Add your own google-services.json file inside the app folder.

Sync Gradle files.

Run the application on an Android emulator or device.

Security Note

The Firebase configuration file google-services.json and local machine configuration file local.properties are excluded from this repository. Add your own Firebase configuration before running the application.

Developer
Muhammad Ahmed Shahid
University of Lahore
Course: Mobile Application Development
Assignment: 04 - Android Student Counter

University of Lahore
Course: Mobile Application Development
Assignment: 04 - Android Student Counter

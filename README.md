# Smart Medicine Reminder System

A modern Android application developed using **Jetpack Compose**, **Room Database**, **MVVM Architecture**, **Finite State Machine (FSM)**, and **Threshold Logic Algorithm** to improve medication adherence.

## Features

* Add and manage medicine reminders
* Real-time medicine notifications using AlarmManager
* Dashboard with medication statistics
* Finite State Machine (FSM) based medicine tracking
* Threshold Logic for identifying high-risk patients
* Material Design 3 UI
* Time Picker for easy reminder scheduling
* Delete medicine records
* Local data storage using Room Database

## FSM States

* SCHEDULED
* REMINDER_SENT
* TAKEN
* MISSED
* HIGH_RISK

## Threshold Logic

If a medicine is missed 3 or more times:

MISSED COUNT ≥ 3 → HIGH_RISK

## Technology Stack

* Kotlin
* Jetpack Compose
* Room Database
* MVVM Architecture
* AlarmManager
* NotificationManager
* Material 3

## Project Objective

To design and develop a Smart Medicine Reminder System that helps patients take medicines on time, improves medication adherence, and identifies high-risk cases through FSM and Threshold Logic.



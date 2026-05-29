# Try to Schedule

> Offline-first productivity application for habit tracking, todo management, journaling, and notes — built to help users understand and improve how they spend their time.

## Overview

Try to Schedule is an Android productivity application focused on building habits, managing tasks, writing journals, and tracking daily activities in one place.

This project is designed with an **offline-first architecture**, meaning all core features work without an internet connection. Future versions will introduce online synchronization, authentication, cloud backup, analytics, and AI-powered insights.

The main vision of this application is not only organizing tasks, but also helping users understand their personal growth through time analytics and behavioral patterns.

---

# Features

## Current Features (MVP)

* Habit Tracker
* Todo List
* Notes
* Daily Journal
* Offline Local Storage
* Progress Tracking
* Streak System
* Clean Minimal UI
* Lottie Animations

---

# Planned Features

## Version 2.x

* Cloud Sync
* Authentication
* Multi-device synchronization
* Backup & Restore

## Version 3.x

* AI-based productivity insights
* Habit recommendations
* Time analytics engine
* Gamification system
* Productivity ranking system

---

# Tech Stack

## Android

* Kotlin
* Jetpack Compose
* Room Database

## Architecture

* MVVM (Model View ViewModel)
* Repository Pattern
* Clean Architecture

## Local Database

* Room Database

## UI & Animation

* RecyclerView
* Material Design
* Lottie Animation

---

# Project Structure

```text
app/
└── src/
    └── main/
        ├── java/com/trytoschedule/
        │
        ├── core/
        │   ├── constants/
        │   ├── helper/
        │   └── utils/
        │
        ├── data/
        │   ├── local/
        │   │   ├── dao/
        │   │   ├── database/
        │   │   └── entity/
        │   │
        │   └── repository/
        │
        ├── domain/
        │   ├── model/
        │   ├── repository/
        │   └── usecase/
        │
        ├── presentation/
        │   ├── habit/
        │   ├── todo/
        │   ├── note/
        │   └── journal/
        │
        └── di/
        │
        ├── res/
        │   ├── layout/
        │   ├── drawable/
        │   ├── values/
        │   └── raw/
        │
        └── AndroidManifest.xml
```

---

# Architecture

This project uses a combination of:

* Clean Architecture
* MVVM Pattern
* Repository Pattern

The goal is to keep the application:

* scalable
* maintainable
* modular
* easy to extend into online services

---

# Offline-First Approach

Try to Schedule is designed to work fully offline during the MVP phase.

Benefits:

* faster performance
* no internet dependency
* simpler development
* easier local testing
* lower infrastructure cost

Future online features will be added without changing the core architecture.

---

# Database

The application uses:

* Room Database
* SQLite (through Room abstraction)

Why Room?

* Official Android solution
* Type-safe queries
* Easier migration
* Better scalability
* Lifecycle aware

---

# Development Roadmap

## Phase 1 — MVP Offline

* Habit tracking
* Todo management (Jetpack Compose)
* Notes
* Journaling
* Local analytics

## Phase 2 — Cloud Features

* Login system
* Sync engine
* Cloud backup
* User accounts

## Phase 3 — Smart Productivity

* AI insights
* Time prediction
* Productivity analytics
* Behavioral tracking

---

# Philosophy

Try to Schedule is not just a todo application.

The core idea behind this project is:

> “Time is measurable, and personal growth can be analyzed.”

The application aims to help users:

* build better habits
* understand productivity patterns
* reduce wasted time
* improve consistency
* track personal progress

---

# Status

Currently under active development.

---

# Author

Developed by Arjun Nurdin.

---

# License

This project is currently private and under personal development.
Future licensing may change as the project evolves.

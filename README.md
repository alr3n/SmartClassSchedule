# SmartClassSchedule 📅

A smart Android class scheduler app that helps students manage their class schedules, track tasks and assignments, and receive timely notifications for upcoming classes.

---

## Features

- **Class Schedule Management** — Add, edit, and delete class schedules with subject, room, instructor, time, and weekday information
- **Task & Assignment Tracker** — Create tasks (assignments or exams) linked to specific subjects, with due dates and completion tracking
- **Dashboard View** — A tabbed dashboard giving a quick overview of your schedule and pending tasks
- **Smart Notifications & Alarms** — Get notified before your classes start using scheduled exact alarms
- **Notification History** — View a log of all past notifications in one place
- **Settings** — Toggle notifications and customize app preferences
- **Splash Screen** — Polished launch experience using the AndroidX SplashScreen API
- **Offline-first** — All data stored locally using Room database; no internet connection required

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| UI | XML Layouts + ViewBinding |
| Architecture | MVVM (ViewModel + LiveData) |
| Database | Room (SQLite) |
| Navigation | ViewPager2 + TabLayout |
| Notifications | AlarmManager + NotificationManager |
| Preferences | AndroidX Preference |
| Build System | Gradle with Version Catalog (TOML) |

---

## Requirements

- **Min SDK:** Android 6.0 (API 23)
- **Target SDK:** Android 14 (API 34)
- **Compile SDK:** 34
- **Java:** 17
- **Kotlin:** 1.9.22
- **Android Gradle Plugin:** 8.13.1

---

## Getting Started

### Prerequisites

- Android Studio Hedgehog or newer
- JDK 17+
- Android device or emulator running Android 6.0+

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/alr3n/SmartClassSchedule.git
   cd SmartClassSchedule
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select **Open** and navigate to the cloned folder

3. **Build & Run**
   - Let Gradle sync finish
   - Select your target device/emulator
   - Click **Run ▶**

---

## Project Structure

```
SmartClassSchedule/
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/smartclass/
│           │   ├── data/                  # Room entities, DAOs, repositories
│           │   │   ├── AppDatabase.kt
│           │   │   ├── Schedule.kt
│           │   │   ├── Task.kt
│           │   │   ├── ScheduleDao.kt
│           │   │   ├── TaskDao.kt
│           │   │   ├── ScheduleRepository.kt
│           │   │   └── TaskRepository.kt
│           │   ├── DashboardActivity.kt   # Main entry point with tabs
│           │   ├── ScheduleListFragment.kt
│           │   ├── AddEditScheduleActivity.kt
│           │   ├── TasksActivity.kt
│           │   ├── AddEditTaskActivity.kt
│           │   ├── NotificationsActivity.kt
│           │   ├── SettingsActivity.kt
│           │   ├── MainViewModel.kt
│           │   ├── AlarmHelper.kt         # Alarm scheduling logic
│           │   ├── AlarmReceiver.kt       # BroadcastReceiver for alarms
│           │   └── NotificationHelper.kt
│           ├── res/                       # Layouts, drawables, strings
│           └── AndroidManifest.xml
└── gradle/
    └── libs.versions.toml                 # Dependency version catalog
```

---

## Permissions

| Permission | Purpose |
|---|---|
| `POST_NOTIFICATIONS` | Show class reminder notifications (Android 13+) |
| `SCHEDULE_EXACT_ALARM` | Schedule precise alarm times for class reminders |

---

## Contributing

Contributions, issues, and feature requests are welcome! Feel free to open an issue or submit a pull request.

---

## License

This project is open source.

---

## Author

Developers: 
Grampon, Alren
| Delagado, Angel

# 📱 Technology Quiz App

An Android quiz application built with Java that tests knowledge across **Mobile Application Development (MAD)**, **Machine Learning (ML)**, and **Enterprise Jakarta (EJ)** topics.

> **Author:** Fiza Shaikh | **UID:** 20BIT055

---

## 📸 Screenshots

| Main Screen | Login | Quiz Categories | Quiz Screen | Score Popup |
|-------------|-------|-----------------|-------------|-------------|
| Login & Register buttons | Email/password validation | MAD, ML, EJ topics | Radio & checkbox questions | Score feedback popup |

---

## 🚀 Features

- **Login Screen** — Email and password validation (min 6 chars)
- **Register Screen** — User registration flow
- **Quiz Categories** — Choose between MAD, Machine Learning, or Enterprise Jakarta
- **Question Types** — Multiple choice (RadioButtons), multi-select (CheckBoxes), and free-text (EditText)
- **Score Calculation** — 10 questions per quiz, score displayed via Toast and popup
- **Floating Action Buttons (FAB)** — Submit quiz, reset answers, and share high score
- **Share High Score** — Share your score via any messaging app

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|------------|
| Language | Java |
| Min SDK | API 21 (Android 5.0 Lollipop) |
| Target SDK | API 28 |
| UI | XML Layouts + CardView + ConstraintLayout |
| Components | AppCompatActivity, FloatingActionButton, PopupWindow |
| Support Library | AndroidX / Android Support Library v28 |

---

## 📁 Project Structure

```
TechQuizApp/
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/android/quizapplication/
│           │   ├── MainActivity.java       # Entry point — Login/Register navigation
│           │   ├── Login.java              # Login with email & password validation
│           │   ├── Register.java           # Registration screen
│           │   ├── PlayActivity.java       # Quiz category selection
│           │   ├── MadActivity.java        # MAD quiz (10 questions)
│           │   ├── MlActivity.java         # Machine Learning quiz
│           │   └── EjActivity.java         # Enterprise Jakarta quiz
│           └── res/
│               ├── layout/
│               │   ├── activity_main.xml
│               │   ├── activity_login.xml
│               │   ├── activity_play.xml
│               │   ├── activity_mad.xml
│               │   ├── content_floating.xml
│               │   └── popup.xml
│               ├── values/
│               │   ├── strings.xml         # All quiz questions and answers
│               │   ├── colors.xml
│               │   ├── styles.xml
│               │   └── dimens.xml
│               └── anim/
│                   ├── fab_open.xml
│                   ├── fab_close.xml
│                   ├── rotate_forward.xml
│                   └── rotate_backward.xml
├── build.gradle
├── app/build.gradle
├── .gitignore
└── README.md
```

---

## ⚙️ Setup & Installation

### Prerequisites
- Android Studio **Hedgehog (2023.1.1)** or later
- Java **JDK 8** or above
- Android SDK with **API 21–28** installed
- A physical Android device or emulator running **Android 5.0+**

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/YOUR_USERNAME/TechQuizApp.git
   cd TechQuizApp
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select **File → Open**
   - Navigate to the cloned `TechQuizApp` folder and click **OK**

3. **Sync Gradle**
   - Android Studio will prompt to sync. Click **Sync Now**
   - Wait for dependencies to download

4. **Add drawable assets**
   - Add the following images to `app/src/main/res/drawable/`:
     - `tech_quiz.png` — App logo (used on main and login screens)
     - `firebaseiconjpg_removebg_preview.png` — Firebase logo (question 4)
     - `mlicon2jpg_removebg_p.png` — ML icon
     - `ejicon_removebg_preview.png` — EJ icon
     - `png_clipart_macos_app.png` — MAD icon
     - `ic_add.xml` / `ic_send.xml` / `ic_loop.xml` / `ic_share.xml` — FAB icons (can use Material Icons)

5. **Run the app**
   - Select your device/emulator from the toolbar
   - Click the **Run ▶** button or press `Shift + F10`

---

## 🎮 How to Use

1. Launch the app — you'll see the **main screen** with Login and Register buttons
2. Tap **Login**, enter any email and a password (6+ characters), tap **Submit**
3. After login, the **Play screen** shows 3 quiz categories
4. Select a category (e.g., **Mobile Application Development**)
5. Answer all 10 questions using radio buttons, checkboxes, or text fields
6. Tap the **+** FAB button, then:
   - ▶ **Submit** (arrow icon) — Submit quiz, see score popup
   - 🔄 **Reset** (loop icon) — Clear all answers
   - 📤 **Share** (share icon) — Share your high score

---

## 📝 Quiz Questions Overview

### MAD Quiz
| # | Type | Question |
|---|------|----------|
| 1 | Radio | Which is NOT an Android nickname? |
| 2 | Radio | Which is NOT a method of the Activity lifecycle? |
| 3 | Checkbox | The orientation attribute in LinearLayout can be? |
| 4 | Text | What does this logo represent? (Firebase) |
| 5 | Radio | Android is based on which kernel? |
| 6 | Text | What does ADB stand for? |
| 7 | Radio | Which is NOT a reserved keyword in Swift? |
| 8 | Text | Android was initially released in which year? |
| 9 | Radio | TimePicker has two modes: Clock and ___? |
| 10 | Radio | ___ are useful for displaying additional options not directly visible |

---

## 🔧 Known Issues & Improvements

- [ ] Register screen is a placeholder — actual registration logic not yet wired
- [ ] No backend/database; login accepts any valid email + 6-char password
- [ ] Score is reset when the quiz is re-submitted (by design)
- [ ] High score is stored in-memory only (lost on app restart)
- [ ] Add SharedPreferences to persist high scores
- [ ] Add Firebase Authentication for real login
- [ ] Add more quiz categories

---

## 📄 License

This project was created as part of a **Mobile Application Development (MAD) CA2 assignment**.

```
MIT License — feel free to use, modify, and distribute with attribution.
```

---

## 🙏 Acknowledgements

- Android Developer Documentation — https://developer.android.com
- Material Design Icons — https://fonts.google.com/icons
- Firebase — https://firebase.google.com

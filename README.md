#  QuoteAppHilt

An Android app built with **Jetpack Compose** that demonstrates modern Android development practices such as **Dependency Injection with Hilt**, **MVVM architecture**, and **state management in Compose**.  
It also includes a **Login screen with SharedPreferences** to showcase persistence of user preferences.

---

##  Features

### 🔑 Login Screen
- Username & Password input fields.
- "Remember Me" checkbox (stores credentials in SharedPreferences).
- Simple validation for login (`admin / 1234`).
- Persistent login info when "Remember Me" is checked.

### 📝 Quote Generator Screen
- Displays motivational/random quotes.
- Fetches quotes via a `QuoteRepository`.
- Uses Hilt for injecting the repository into `QuoteViewModel`.
- Clean **MVVM** design pattern.

---

## 🛠️ Tech Stack
- **Kotlin**
- **Jetpack Compose**
- **Material 3**
- **Hilt (Dagger) for Dependency Injection**
- **MVVM Architecture**
- **SharedPreferences** for data persistence

---



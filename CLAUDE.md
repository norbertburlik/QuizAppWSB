# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a bilingual educational quiz application for WSB Merito University in Gdańsk. It consists of:
- **Android app** (Kotlin + Jetpack Compose) - Quiz interface for students
- **Node.js backend** (Express.js) - REST API serving quiz data
- **PostgreSQL database** - Normalized relational database storing questions and answers

## Architecture

### Android App (MVVM + Repository Pattern)

The app follows a clean architecture pattern:

```
MainActivity (Compose)
    ↓
QuizViewModel (StateFlow)
    ↓
QuizRepository (suspend functions)
    ↓
RetrofitInstance → Backend API
```

**Critical Implementation Details:**

1. **ViewModel Initialization**: Always use `viewModel()` function from `androidx.lifecycle.viewmodel.compose`, NOT direct instantiation `QuizViewModel()`. Direct instantiation causes state loss on recomposition.

2. **Question Index Management**: `currentQuestionIndex` defaults to `-1` to prevent premature navigation to QuizScreen. When a category is selected, index remains `-1` until quiz starts. This prevents screen flickering.

3. **State Flow**: UI state is managed through `QuizUiState` data class with immutable updates via `MutableStateFlow.update {}`. All state changes must be performed within this pattern.

4. **API Configuration**: Backend runs on `localhost:3000`, but Android emulator requires `10.0.2.2:3000` (configured in RetrofitInstance.kt).

### Backend API (Express + PostgreSQL)

The backend uses connection pooling with the `pg` library (not MongoDB despite the README being outdated).

**Database Structure:**
- `categories` - Quiz categories (title, subtitle, icon)
- `questions` - Questions linked to categories via FK
- `answer_options` - Answer choices linked to questions via FK
- `quiz_attempts` - Quiz results (future use)

**Query Pattern**: The API performs nested queries to construct the JSON response expected by Android:
1. Query categories
2. For each category, query questions
3. For each question, query answer_options
4. Transform to match Android model structure

## Common Commands

### Android Development

**Build the app:**
```bash
cd /Users/norbertburlik/AndroidStudioProjects/MyApplication
JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home ./gradlew build
```

**Run on emulator:**
```bash
# Start emulator
/Users/norbertburlik/Library/Android/sdk/emulator/emulator -avd Medium_Phone_API_36.1 -no-snapshot-save &

# Install and launch app
./gradlew installDebug
/Users/norbertburlik/Library/Android/sdk/platform-tools/adb shell am start -n com.example.myapplication/.MainActivity
```

**View logs:**
```bash
/Users/norbertburlik/Library/Android/sdk/platform-tools/adb logcat -d
```

**Clear logs:**
```bash
/Users/norbertburlik/Library/Android/sdk/platform-tools/adb logcat -c
```

### Backend Development

**Setup and run backend:**
```bash
cd backend

# First time setup - Initialize database
/opt/homebrew/opt/postgresql@15/bin/createdb quiz_db
/opt/homebrew/opt/postgresql@15/bin/psql -d quiz_db -f database/schema.sql
/opt/homebrew/opt/postgresql@15/bin/psql -d quiz_db -f database/seed.sql

# Start backend in development mode (auto-restart)
npm run dev
```

**Database operations:**
```bash
# Connect to database
/opt/homebrew/opt/postgresql@15/bin/psql quiz_db

# Reset database
/opt/homebrew/opt/postgresql@15/bin/psql -d quiz_db -f database/schema.sql
/opt/homebrew/opt/postgresql@15/bin/psql -d quiz_db -f database/seed.sql
```

**API endpoints:**
- `GET /api/health` - Health check
- `GET /api/categories` - All categories with nested questions/options
- `GET /api/categories/:id` - Specific category with questions
- `GET /api/categories/:id/questions` - Questions only for category

### Full Development Workflow

**Start everything:**
```bash
# Terminal 1: Start PostgreSQL (if not running)
brew services start postgresql@15

# Terminal 2: Start backend
cd backend && npm run dev

# Terminal 3: Start emulator and run app
/Users/norbertburlik/Library/Android/sdk/emulator/emulator -avd Medium_Phone_API_36.1 -no-snapshot-save &
cd /Users/norbertburlik/AndroidStudioProjects/MyApplication
JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home ./gradlew installDebug
/Users/norbertburlik/Library/Android/sdk/platform-tools/adb shell am start -n com.example.myapplication/.MainActivity
```

## Critical Configuration Files

### Android Network Security
`app/src/main/res/xml/network_security_config.xml` allows HTTP cleartext traffic to localhost/emulator for development. This is required because Android API 28+ blocks HTTP by default.

### Database Schema
`backend/database/DATABASE_SCHEMA.md` contains the complete database structure with ERD diagram, table descriptions, and example queries. Refer to this when modifying the database structure.

### Environment Variables
Backend uses `.env` for database configuration (DB_HOST, DB_PORT, DB_NAME, DB_USER, DB_PASSWORD). Default values are configured in `server.js` for local development.

## Known Issues & Solutions

1. **Screen flickering on category selection**: Ensure `currentQuestionIndex` is initialized to `-1`, not `0`.

2. **ViewModel state loss**: Use `viewModel()` from androidx.lifecycle, not direct instantiation.

3. **API not reachable from emulator**: Use `10.0.2.2` instead of `localhost` in RetrofitInstance.kt.

4. **Gradle build fails**: Requires Java 17. Set `JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home` before running gradle commands.

5. **Database connection errors**: Ensure PostgreSQL 15 is running via `brew services list` and check credentials in backend/.env.

## Data Flow

**Category Selection → Quiz Completion:**

1. User taps category on StartScreen → `selectCategory(id)` called
2. User taps "Rozpocznij quiz" → `startQuiz()` sets `currentQuestionIndex = 0`
3. QuizScreen observes state change, navigates to first question
4. User selects answer → `selectAnswer(index)` updates state
5. User taps "Sprawdź" → `checkAnswer()` validates, updates score
6. User taps "Następne pytanie" → `nextQuestion()` increments index or completes quiz
7. Quiz complete → `isQuizComplete = true`, navigates to ResultScreen
8. User taps "Powrót" → `resetQuiz()` returns to StartScreen

## Testing

**Test API manually:**
```bash
curl http://localhost:3000/api/health
curl http://localhost:3000/api/categories
curl http://localhost:3000/api/categories/1
```

**Test from Android emulator:**
```bash
/Users/norbertburlik/Library/Android/sdk/platform-tools/adb shell am start -n com.example.myapplication/.MainActivity
/Users/norbertburlik/Library/Android/sdk/platform-tools/adb logcat | grep -i "retrofit\|okhttp\|quiz"
```

## Language Notes

- All user-facing text in the app is in Polish
- Database content (questions, answers) is in Polish
- Code comments and documentation can be in English or Polish
- Error messages shown to users should be in Polish (see QuizViewModel.kt line 44)

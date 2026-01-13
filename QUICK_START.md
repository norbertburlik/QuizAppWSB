# Quick Start - Uruchomienie Quiz App z MongoDB

## Szybki start (3 minuty)

### 1. Zainstaluj MongoDB

**macOS:**
```bash
brew tap mongodb/brew
brew install mongodb-community
brew services start mongodb-community
```

**Linux (Ubuntu):**
```bash
sudo apt-get install mongodb
sudo systemctl start mongod
```

**Windows:** Pobierz z https://www.mongodb.com/try/download/community

**Lub użyj MongoDB Atlas (darmowy w chmurze):**
- Załóż konto: https://www.mongodb.com/cloud/atlas
- Utwórz darmowy klaster (Free Tier)
- Skopiuj connection string

### 2. Uruchom Backend

```bash
cd backend
npm install
npm run seed    # Załaduj dane do bazy
npm run dev     # Uruchom serwer
```

Sprawdź czy działa: http://localhost:3000/api/health

### 3. Uruchom aplikację Android

**W Android Studio:**
- Otwórz projekt
- Wybierz emulator lub podłącz urządzenie
- Kliknij "Run"

**Lub z terminala:**
```bash
./gradlew installDebug
```

## Konfiguracja dla prawdziwego urządzenia

Jeśli używasz prawdziwego urządzenia (nie emulatora):

1. Sprawdź IP komputera:
```bash
ifconfig | grep "inet "  # macOS/Linux
ipconfig                  # Windows
```

2. Edytuj `app/src/main/java/com/example/myapplication/api/RetrofitInstance.kt`:
```kotlin
private const val BASE_URL = "http://[TWOJE_IP]:3000/"
```

3. Upewnij się, że telefon i komputer są w tej samej sieci WiFi

## Testowanie

```bash
# Test API
curl http://localhost:3000/api/categories

# Powinno zwrócić JSON z kategoriami i pytaniami
```

## Przydatne komendy

```bash
# Backend
cd backend
npm run dev          # Uruchom serwer (z auto-reload)
npm run seed         # Przeładuj dane do bazy
npm start            # Uruchom serwer (produkcja)

# Android
./gradlew clean      # Wyczyść projekt
./gradlew build      # Zbuduj projekt
./gradlew installDebug  # Zainstaluj na urządzeniu
```

## Rozwiązywanie problemów

**Problem:** Aplikacja nie łączy się z API
- Sprawdź czy backend działa: `curl http://localhost:3000/api/health`
- Sprawdź BASE_URL w RetrofitInstance.kt
- Dla emulatora użyj: `http://10.0.2.2:3000/`
- Dla urządzenia użyj: `http://[IP_KOMPUTERA]:3000/`

**Problem:** MongoDB connection error
- Sprawdź czy MongoDB działa: `brew services list` (macOS)
- Sprawdź MONGODB_URI w `backend/.env`

**Problem:** Puste pytania w aplikacji
- Uruchom: `cd backend && npm run seed`

## Struktura

```
MyApplication/
├── app/                          # Aplikacja Android
│   └── src/main/java/
│       ├── api/                  # Retrofit API
│       ├── data/                 # Repository
│       ├── model/                # Modele danych
│       └── viewmodel/            # ViewModel
├── backend/                      # Backend API
│   ├── models/                   # Modele MongoDB
│   ├── server.js                 # Express server
│   └── seed.js                   # Skrypt ładowania danych
└── README_INTEGRATION.md         # Pełna dokumentacja
```

## Endpoints API

- `GET /api/health` - Status API
- `GET /api/categories` - Wszystkie kategorie
- `GET /api/categories/:id` - Konkretna kategoria
- `GET /api/categories/:id/questions` - Pytania z kategorii

## MongoDB Atlas (opcjonalnie)

Jeśli wolisz bazę w chmurze:

1. Załóż konto na https://www.mongodb.com/cloud/atlas
2. Utwórz klaster (wybierz FREE tier)
3. Dodaj użytkownika (Database Access)
4. Dodaj IP do whitelist (Network Access - dodaj 0.0.0.0/0 dla testu)
5. Skopiuj connection string
6. Edytuj `backend/.env`:
```
MONGODB_URI=mongodb+srv://username:password@cluster.mongodb.net/quiz_db
```
7. Uruchom `npm run seed`

To wszystko! Aplikacja powinna działać.

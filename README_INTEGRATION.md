# Integracja MongoDB z aplikacją Quiz

## Przegląd

Aplikacja została zintegrowana z backendem MongoDB przez REST API. Dane pytań i kategorii są teraz pobierane z bazy danych zamiast być hardcodowane w aplikacji.

## Struktura projektu

### Backend (`/backend`)
- **server.js** - główny serwer Express.js
- **models/Category.js** - model Mongoose dla kategorii i pytań
- **seed.js** - skrypt do załadowania początkowych danych
- **package.json** - zależności Node.js

### Android App
- **api/QuizApiService.kt** - interfejs Retrofit do komunikacji z API
- **api/RetrofitInstance.kt** - konfiguracja Retrofit
- **data/QuizRepository.kt** - zaktualizowane repo pobierające dane z API
- **viewmodel/QuizViewModel.kt** - zaktualizowany ViewModel z obsługą coroutines

## Schemat MongoDB

```javascript
{
  id: Number,
  title: String,
  subtitle: String,
  icon: String,
  questions: [
    {
      id: Number,
      questionText: String,
      options: [String, String, String, String],
      correctAnswerIndex: Number (0-3)
    }
  ]
}
```

## Instrukcja uruchomienia

### 1. Uruchom MongoDB

#### Opcja A: MongoDB lokalnie
```bash
# macOS
brew services start mongodb-community

# Linux
sudo systemctl start mongod
```

#### Opcja B: MongoDB Atlas (w chmurze)
1. Załóż konto na https://www.mongodb.com/cloud/atlas
2. Utwórz darmowy klaster
3. Dodaj użytkownika bazy danych
4. Dodaj swój IP do whitelist
5. Skopiuj connection string

### 2. Skonfiguruj Backend

```bash
cd backend
npm install

# Stwórz plik .env
cp .env.example .env

# Edytuj .env i ustaw:
# - PORT=3000
# - MONGODB_URI=twój_connection_string
```

### 3. Załaduj dane do bazy

```bash
npm run seed
```

Powinien wyświetlić się komunikat:
```
Connected to MongoDB
Cleared existing categories
Successfully seeded 2 categories with questions
```

### 4. Uruchom serwer API

```bash
npm run dev
```

Serwer uruchomi się na `http://localhost:3000`

### 5. Testowanie API

```bash
# Test health check
curl http://localhost:3000/api/health

# Pobierz wszystkie kategorie
curl http://localhost:3000/api/categories

# Pobierz kategorię o ID 1
curl http://localhost:3000/api/categories/1
```

### 6. Skonfiguruj aplikację Android

#### Dla emulatora Android:
W pliku `app/src/main/java/com/example/myapplication/api/RetrofitInstance.kt`:
```kotlin
private const val BASE_URL = "http://10.0.2.2:3000/"
```
(Domyślnie już ustawione)

#### Dla prawdziwego urządzenia:
1. Sprawdź IP swojego komputera:
   ```bash
   # macOS/Linux
   ifconfig | grep "inet "

   # Windows
   ipconfig
   ```

2. Zmień BASE_URL w `RetrofitInstance.kt`:
   ```kotlin
   private const val BASE_URL = "http://[TWOJE_IP]:3000/"
   ```

3. Upewnij się, że urządzenie jest w tej samej sieci WiFi

### 7. Uruchom aplikację Android

```bash
./gradlew installDebug
```

lub uruchom z Android Studio.

## Funkcje

### Backend API Endpoints

| Endpoint | Metoda | Opis |
|----------|--------|------|
| `/api/health` | GET | Sprawdź status API |
| `/api/categories` | GET | Pobierz wszystkie kategorie z pytaniami |
| `/api/categories/:id` | GET | Pobierz konkretną kategorię |
| `/api/categories/:id/questions` | GET | Pobierz tylko pytania z kategorii |

### Obsługa błędów

Aplikacja Android ma mechanizm fallback:
- Jeśli API nie jest dostępne, aplikacja używa lokalnych danych
- Wyświetla komunikat o błędzie w UI
- Automatycznie próbuje ponownie przy ponownym uruchomieniu

### Stan ładowania

`QuizViewModel` zarządza stanem:
- `isLoading: Boolean` - czy dane są ładowane
- `errorMessage: String?` - komunikat błędu jeśli wystąpił
- `categories: List<QuizCategory>` - załadowane kategorie

## Rozszerzanie aplikacji

### Dodawanie nowych pytań

1. Przez MongoDB bezpośrednio:
```javascript
db.categories.updateOne(
  { id: 1 },
  {
    $push: {
      questions: {
        id: 11,
        questionText: "Nowe pytanie?",
        options: ["A", "B", "C", "D"],
        correctAnswerIndex: 0
      }
    }
  }
)
```

2. Przez edycję `seed.js` i ponowne uruchomienie:
```bash
npm run seed
```

### Dodawanie nowych kategorii

Edytuj `backend/seed.js` i dodaj nową kategorię do tablicy `categories`, następnie:
```bash
npm run seed
```

## Bezpieczeństwo

⚠️ **UWAGA**: Ta implementacja jest dla celów edukacyjnych/deweloperskich.

Dla produkcji dodaj:
- Autentykację (JWT)
- Rate limiting
- HTTPS
- Walidację danych wejściowych
- Error handling
- Logowanie

## Troubleshooting

### Problem: "Connection refused" w aplikacji Android

**Rozwiązanie:**
- Upewnij się, że serwer działa (`npm run dev`)
- Sprawdź czy używasz prawidłowego URL (10.0.2.2 dla emulatora)
- Sprawdź czy dodałeś `INTERNET` permission w AndroidManifest

### Problem: "MongoDB connection error"

**Rozwiązanie:**
- Sprawdź czy MongoDB działa (`brew services list` / `systemctl status mongod`)
- Sprawdź MONGODB_URI w pliku .env
- Dla Atlas: sprawdź whitelist IP

### Problem: Puste dane w aplikacji

**Rozwiązanie:**
- Sprawdź czy załadowałeś dane: `npm run seed`
- Sprawdź logi backendu
- Sprawdź Logcat w Android Studio dla błędów API

## Następne kroki

Możliwe rozszerzenia:
- [ ] Dodaj cache lokalny w aplikacji (Room Database)
- [ ] Dodaj obsługę offline-first
- [ ] Dodaj możliwość dodawania pytań przez aplikację
- [ ] Dodaj statystyki użytkowników
- [ ] Dodaj synchronizację w czasie rzeczywistym (WebSocket)
- [ ] Dodaj obsługę obrazków w pytaniach

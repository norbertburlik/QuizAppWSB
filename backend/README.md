# Quiz API - Backend

Backend API dla aplikacji quizowej wykorzystujący Node.js, Express i MongoDB.

## Wymagania

- Node.js (v14 lub nowszy)
- MongoDB (lokalnie lub MongoDB Atlas)
- npm lub yarn

## Instalacja

1. Przejdź do folderu backend:
```bash
cd backend
```

2. Zainstaluj zależności:
```bash
npm install
```

3. Stwórz plik `.env` na podstawie `.env.example`:
```bash
cp .env.example .env
```

4. Edytuj plik `.env` i ustaw swoje dane:
```
PORT=3000
MONGODB_URI=mongodb://localhost:27017/quiz_db
```

Dla MongoDB Atlas użyj:
```
MONGODB_URI=mongodb+srv://username:password@cluster.mongodb.net/quiz_db
```

## Uruchomienie

### 1. Załaduj dane do bazy (pierwsze uruchomienie):
```bash
npm run seed
```

### 2. Uruchom serwer:

Tryb deweloperski (z auto-restart):
```bash
npm run dev
```

Tryb produkcyjny:
```bash
npm start
```

Serwer będzie dostępny pod adresem: `http://localhost:3000`

## Endpoints API

### Health Check
```
GET /api/health
```
Sprawdza czy API działa poprawnie.

### Pobierz wszystkie kategorie
```
GET /api/categories
```
Zwraca listę wszystkich kategorii z pytaniami.

### Pobierz konkretną kategorię
```
GET /api/categories/:id
```
Zwraca kategorię o podanym ID z pytaniami.

### Pobierz pytania z kategorii
```
GET /api/categories/:id/questions
```
Zwraca tylko pytania z danej kategorii.

## Schemat danych MongoDB

### Category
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
      options: [String],
      correctAnswerIndex: Number
    }
  ],
  createdAt: Date,
  updatedAt: Date
}
```

## Testowanie API

Możesz użyć curl lub Postman:

```bash
# Health check
curl http://localhost:3000/api/health

# Pobierz wszystkie kategorie
curl http://localhost:3000/api/categories

# Pobierz kategorię o ID 1
curl http://localhost:3000/api/categories/1
```

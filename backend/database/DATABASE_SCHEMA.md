# Quiz Database Schema - PostgreSQL

## Diagram Struktury Bazy Danych

```mermaid
erDiagram
    CATEGORIES ||--o{ QUESTIONS : "has many"
    QUESTIONS ||--o{ ANSWER_OPTIONS : "has many"
    CATEGORIES ||--o{ QUIZ_ATTEMPTS : "has many"

    CATEGORIES {
        serial id PK
        varchar title
        varchar subtitle
        varchar icon
        timestamp created_at
        timestamp updated_at
    }

    QUESTIONS {
        serial id PK
        integer category_id FK
        text question_text
        integer question_order
        timestamp created_at
        timestamp updated_at
    }

    ANSWER_OPTIONS {
        serial id PK
        integer question_id FK
        text option_text
        integer option_order
        boolean is_correct
        timestamp created_at
    }

    QUIZ_ATTEMPTS {
        serial id PK
        integer category_id FK
        integer score
        integer total_questions
        timestamp completed_at
    }
```

## Szczegółowy Opis Tabel

### 📚 Table: `categories`
Przechowuje kategorie quizów (np. "Wiedza ogólna", "Kampus w Gdańsku")

| Kolumna | Typ | Nullable | Default | Opis |
|---------|-----|----------|---------|------|
| `id` | SERIAL | NO | AUTO | Unikalny identyfikator kategorii |
| `title` | VARCHAR(255) | NO | - | Tytuł kategorii |
| `subtitle` | VARCHAR(255) | NO | - | Podtytuł/opis kategorii |
| `icon` | VARCHAR(50) | NO | - | Nazwa ikony (np. "school", "location") |
| `created_at` | TIMESTAMP | NO | CURRENT_TIMESTAMP | Data utworzenia |
| `updated_at` | TIMESTAMP | NO | CURRENT_TIMESTAMP | Data ostatniej modyfikacji |

**Constraints:**
- PRIMARY KEY: `id`
- TRIGGER: `update_categories_updated_at` - automatycznie aktualizuje `updated_at`

**Relationships:**
- `1:N` → questions
- `1:N` → quiz_attempts

---

### ❓ Table: `questions`
Przechowuje pytania przypisane do kategorii

| Kolumna | Typ | Nullable | Default | Opis |
|---------|-----|----------|---------|------|
| `id` | SERIAL | NO | AUTO | Unikalny identyfikator pytania |
| `category_id` | INTEGER | NO | - | ID kategorii (FK) |
| `question_text` | TEXT | NO | - | Treść pytania |
| `question_order` | INTEGER | NO | - | Kolejność pytania w kategorii (1-10) |
| `created_at` | TIMESTAMP | NO | CURRENT_TIMESTAMP | Data utworzenia |
| `updated_at` | TIMESTAMP | NO | CURRENT_TIMESTAMP | Data ostatniej modyfikacji |

**Constraints:**
- PRIMARY KEY: `id`
- FOREIGN KEY: `category_id` REFERENCES `categories(id)` ON DELETE CASCADE
- UNIQUE: `(category_id, question_order)` - zapewnia unikalną kolejność w kategorii
- TRIGGER: `update_questions_updated_at` - automatycznie aktualizuje `updated_at`

**Indexes:**
- `idx_questions_category` ON `category_id` - szybkie wyszukiwanie pytań dla kategorii

**Relationships:**
- `N:1` → categories
- `1:N` → answer_options

---

### ✅ Table: `answer_options`
Przechowuje opcje odpowiedzi dla każdego pytania

| Kolumna | Typ | Nullable | Default | Opis |
|---------|-----|----------|---------|------|
| `id` | SERIAL | NO | AUTO | Unikalny identyfikator opcji |
| `question_id` | INTEGER | NO | - | ID pytania (FK) |
| `option_text` | TEXT | NO | - | Treść opcji odpowiedzi |
| `option_order` | INTEGER | NO | - | Kolejność opcji (0-3) |
| `is_correct` | BOOLEAN | NO | FALSE | Czy to poprawna odpowiedź |
| `created_at` | TIMESTAMP | NO | CURRENT_TIMESTAMP | Data utworzenia |

**Constraints:**
- PRIMARY KEY: `id`
- FOREIGN KEY: `question_id` REFERENCES `questions(id)` ON DELETE CASCADE
- UNIQUE: `(question_id, option_order)` - zapewnia unikalną kolejność opcji

**Indexes:**
- `idx_answer_options_question` ON `question_id` - szybkie wyszukiwanie opcji dla pytania

**Relationships:**
- `N:1` → questions

**Business Rules:**
- Każde pytanie powinno mieć dokładnie 4 opcje (order: 0, 1, 2, 3)
- Dokładnie jedna opcja powinna mieć `is_correct = TRUE`

---

### 📊 Table: `quiz_attempts`
Przechowuje wyniki prób rozwiązania quizu (dla przyszłego użycia)

| Kolumna | Typ | Nullable | Default | Opis |
|---------|-----|----------|---------|------|
| `id` | SERIAL | NO | AUTO | Unikalny identyfikator próby |
| `category_id` | INTEGER | NO | - | ID kategorii (FK) |
| `score` | INTEGER | NO | - | Liczba poprawnych odpowiedzi |
| `total_questions` | INTEGER | NO | - | Całkowita liczba pytań |
| `completed_at` | TIMESTAMP | NO | CURRENT_TIMESTAMP | Data zakończenia quizu |

**Constraints:**
- PRIMARY KEY: `id`
- FOREIGN KEY: `category_id` REFERENCES `categories(id)` ON DELETE CASCADE

**Indexes:**
- `idx_quiz_attempts_category` ON `category_id` - statystyki dla kategorii
- `idx_quiz_attempts_completed` ON `completed_at` - sortowanie chronologiczne

**Relationships:**
- `N:1` → categories

---

## Przykładowe Dane

### Categories
| id | title | subtitle | icon |
|----|-------|----------|------|
| 1 | Wiedza ogólna o uczelni | Historia, programy | school |
| 2 | Kampus w Gdańsku | Lokalizacja, pomieszczenia | location |

### Questions (przykład dla category_id = 1)
| id | category_id | question_text | question_order |
|----|-------------|---------------|----------------|
| 1 | 1 | W którym roku powstał Uniwersytet WSB Merito? | 1 |
| 2 | 1 | Ile wydziałów posiada Uniwersytet WSB Merito w Gdańsku? | 2 |

### Answer Options (przykład dla question_id = 1)
| id | question_id | option_text | option_order | is_correct |
|----|-------------|-------------|--------------|------------|
| 1 | 1 | 1998 | 0 | TRUE |
| 2 | 1 | 2001 | 1 | FALSE |
| 3 | 1 | 1995 | 2 | FALSE |
| 4 | 1 | 2005 | 3 | FALSE |

---

## Przykładowe Zapytania SQL

### 1. Pobranie wszystkich kategorii z liczbą pytań
```sql
SELECT
    c.id,
    c.title,
    c.subtitle,
    COUNT(q.id) as question_count
FROM categories c
LEFT JOIN questions q ON c.id = q.category_id
GROUP BY c.id, c.title, c.subtitle
ORDER BY c.id;
```

### 2. Pobranie pytania z wszystkimi opcjami
```sql
SELECT
    q.id as question_id,
    q.question_text,
    ao.option_text,
    ao.option_order,
    ao.is_correct
FROM questions q
JOIN answer_options ao ON q.id = ao.question_id
WHERE q.id = 1
ORDER BY ao.option_order;
```

### 3. Dodanie nowego pytania z opcjami (transakcja)
```sql
BEGIN;

-- Wstaw pytanie
INSERT INTO questions (category_id, question_text, question_order)
VALUES (1, 'Nowe pytanie testowe?', 11)
RETURNING id;

-- Wstaw opcje (załóżmy że id pytania = 21)
INSERT INTO answer_options (question_id, option_text, option_order, is_correct)
VALUES
    (21, 'Opcja A', 0, TRUE),
    (21, 'Opcja B', 1, FALSE),
    (21, 'Opcja C', 2, FALSE),
    (21, 'Opcja D', 3, FALSE);

COMMIT;
```

### 4. Statystyki quizu dla kategorii
```sql
SELECT
    c.title,
    COUNT(qa.id) as attempts_count,
    AVG(qa.score::float / qa.total_questions * 100) as avg_score_percentage,
    MAX(qa.score) as best_score
FROM categories c
LEFT JOIN quiz_attempts qa ON c.id = qa.category_id
GROUP BY c.id, c.title;
```

### 5. Pobranie pełnego quizu (jak w API)
```sql
-- Kategoria
SELECT id, title, subtitle, icon
FROM categories
WHERE id = 1;

-- Pytania dla kategorii
SELECT id, question_text, question_order
FROM questions
WHERE category_id = 1
ORDER BY question_order;

-- Opcje dla pytania
SELECT option_text, option_order, is_correct
FROM answer_options
WHERE question_id = ?
ORDER BY option_order;
```

---

## Normalizacja Bazy

Baza danych jest znormalizowana do **3NF (Third Normal Form)**:

### ✅ 1NF (First Normal Form)
- Każda kolumna zawiera wartości atomowe
- Brak powtarzających się grup
- Każdy wiersz jest unikalny (PRIMARY KEY)

### ✅ 2NF (Second Normal Form)
- Spełnia 1NF
- Wszystkie atrybuty nie-kluczowe są w pełni zależne od całego klucza głównego
- Brak częściowych zależności

### ✅ 3NF (Third Normal Form)
- Spełnia 2NF
- Brak zależności przechodnich
- Każdy atrybut nie-kluczowy zależy bezpośrednio od klucza głównego

**Korzyści:**
- Eliminacja redundancji danych
- Łatwość aktualizacji (jedna zmiana w jednym miejscu)
- Integralność danych przez foreign keys
- Elastyczność - łatwe dodawanie nowych kategorii/pytań

---

## Zalety Relacyjnej Struktury

### 🎯 vs MongoDB (poprzednia implementacja)

| Aspekt | PostgreSQL (teraz) | MongoDB (wcześniej) |
|--------|-------------------|---------------------|
| Struktura | Znormalizowana, relacyjna | Zagnieżdżone dokumenty |
| Integralność | Foreign keys, constraints | Brak wymuszonych relacji |
| Zapytania | SQL, JOINs | Aggregation pipeline |
| Redundancja | Minimalna | Duplikacja danych |
| Aktualizacje | Jeden rekord | Całe dokumenty |
| Transactions | ACID | Eventual consistency |

### 💡 Przyszłe Możliwości

Dzięki tej strukturze łatwo można dodać:

1. **Tabela Users** - użytkownicy aplikacji
2. **User Quiz History** - historia rozwiązanych quizów per użytkownik
3. **Categories Tags** - tagi dla kategorii
4. **Question Difficulty** - poziom trudności pytań
5. **User Favorites** - ulubione kategorie użytkowników
6. **Comments/Ratings** - komentarze do pytań
7. **Statistics** - szczegółowe statystyki per pytanie

---

## Komendy Zarządzania Bazą

### Połączenie z bazą
```bash
/opt/homebrew/opt/postgresql@15/bin/psql quiz_db
```

### Backup bazy
```bash
pg_dump quiz_db > backup_$(date +%Y%m%d).sql
```

### Restore bazy
```bash
psql quiz_db < backup_20260113.sql
```

### Zobacz strukturę tabeli
```sql
\d categories
\d questions
\d answer_options
\d quiz_attempts
```

### Zobacz wszystkie tabele
```sql
\dt
```

### Zobacz wszystkie indexy
```sql
\di
```

---

## Rozmiar Bazy Danych

```sql
-- Rozmiar całej bazy
SELECT pg_size_pretty(pg_database_size('quiz_db'));

-- Rozmiar każdej tabeli
SELECT
    tablename,
    pg_size_pretty(pg_total_relation_size(schemaname||'.'||tablename)) AS size
FROM pg_tables
WHERE schemaname = 'public'
ORDER BY pg_total_relation_size(schemaname||'.'||tablename) DESC;
```

---

## Performance Tips

1. **Używaj indexów** - już skonfigurowane dla foreign keys
2. **Connection pooling** - już używane w backencie (pg.Pool)
3. **Prepared statements** - używane w queries ($1, $2...)
4. **Batch operations** - dla wstawiania wielu rekordów
5. **EXPLAIN ANALYZE** - analiza wydajności zapytań

```sql
EXPLAIN ANALYZE
SELECT * FROM questions WHERE category_id = 1;
```

---

## Autorzy i Data
- **Created:** 2026-01-13
- **Database:** PostgreSQL 15
- **Schema Version:** 1.0
- **Last Updated:** 2026-01-13

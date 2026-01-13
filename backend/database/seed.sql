-- Seed data for Quiz Database

-- Insert categories
INSERT INTO categories (id, title, subtitle, icon) VALUES
(1, 'Wiedza ogólna o uczelni', 'Historia, programy', 'school'),
(2, 'Kampus w Gdańsku', 'Lokalizacja, pomieszczenia', 'location');

-- Reset sequence for categories
SELECT setval('categories_id_seq', (SELECT MAX(id) FROM categories));

-- Insert questions for Category 1: Wiedza ogólna o uczelni
INSERT INTO questions (category_id, question_text, question_order) VALUES
(1, 'W którym roku powstał Uniwersytet WSB Merito?', 1),
(1, 'Ile wydziałów posiada Uniwersytet WSB Merito w Gdańsku?', 2),
(1, 'Która z wymienionych jest główną dziedziną nauczania w WSB Merito?', 3),
(1, 'Uniwersytet WSB Merito oferuje studia:', 4),
(1, 'Który język obcy jest najpopularniejszy na kierunkach WSB Merito?', 5),
(1, 'WSB Merito jest uczelnią:', 6),
(1, 'Która z wymienionych specjalizacji jest dostępna w WSB Merito?', 7),
(1, 'Uniwersytet WSB Merito posiada kampusy w:', 8),
(1, 'Jaki tytuł otrzymują absolwenci studiów licencjackich WSB Merito?', 9),
(1, 'Czy WSB Merito oferuje programy MBA?', 10);

-- Insert questions for Category 2: Kampus w Gdańsku
INSERT INTO questions (category_id, question_text, question_order) VALUES
(2, 'Gdzie znajduje się główna siedziba Uniwersytetu WSB Merito w Gdańsku?', 1),
(2, 'W jakiej dzielnicy Gdańska znajduje się kampus WSB Merito?', 2),
(2, 'Jaki środek transportu publicznego dojeżdża bezpośrednio do kampusu?', 3),
(2, 'Co znajduje się w pobliżu kampusu WSB Merito?', 4),
(2, 'Ile pięter ma główny budynek kampusu w Gdańsku?', 5),
(2, 'Czy kampus posiada bibliotekę?', 6),
(2, 'Co oferuje kampus dla studentów oprócz sal wykładowych?', 7),
(2, 'Czy na terenie kampusu jest dostępne WiFi?', 8),
(2, 'Jaki kolor dominuje w logo Uniwersytetu WSB Merito?', 9),
(2, 'Czy kampus posiada parking dla studentów?', 10);

-- Insert answer options for Category 1 questions
-- Q1: W którym roku powstał Uniwersytet WSB Merito?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 1), '1998', 0, TRUE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 1), '2001', 1, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 1), '1995', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 1), '2005', 3, FALSE);

-- Q2: Ile wydziałów posiada Uniwersytet WSB Merito w Gdańsku?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 2), '3 wydziały', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 2), '5 wydziałów', 1, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 2), '4 wydziały', 2, TRUE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 2), '6 wydziałów', 3, FALSE);

-- Q3: Która z wymienionych jest główną dziedziną nauczania w WSB Merito?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 3), 'Medycyna', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 3), 'Biznes i zarządzanie', 1, TRUE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 3), 'Architektura', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 3), 'Biologia', 3, FALSE);

-- Q4: Uniwersytet WSB Merito oferuje studia:
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 4), 'Tylko stacjonarne', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 4), 'Tylko niestacjonarne', 1, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 4), 'Stacjonarne i niestacjonarne', 2, TRUE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 4), 'Tylko online', 3, FALSE);

-- Q5: Który język obcy jest najpopularniejszy na kierunkach WSB Merito?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 5), 'Niemiecki', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 5), 'Hiszpański', 1, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 5), 'Angielski', 2, TRUE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 5), 'Francuski', 3, FALSE);

-- Q6: WSB Merito jest uczelnią:
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 6), 'Publiczną', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 6), 'Prywatną', 1, TRUE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 6), 'Państwową', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 6), 'Międzynarodową', 3, FALSE);

-- Q7: Która z wymienionych specjalizacji jest dostępna w WSB Merito?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 7), 'Astronomia', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 7), 'Marketing i media społecznościowe', 1, TRUE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 7), 'Weterynaria', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 7), 'Geologia', 3, FALSE);

-- Q8: Uniwersytet WSB Merito posiada kampusy w:
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 8), 'Tylko w Gdańsku', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 8), 'W wielu miastach Polski', 1, TRUE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 8), 'Tylko w Warszawie', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 8), 'W krajach europejskich', 3, FALSE);

-- Q9: Jaki tytuł otrzymują absolwenci studiów licencjackich WSB Merito?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 9), 'Magister', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 9), 'Doktor', 1, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 9), 'Licencjat', 2, TRUE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 9), 'Inżynier', 3, FALSE);

-- Q10: Czy WSB Merito oferuje programy MBA?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 10), 'Tak', 0, TRUE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 10), 'Nie', 1, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 10), 'Tylko dla cudzoziemców', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 1 AND question_order = 10), 'Tylko online', 3, FALSE);

-- Insert answer options for Category 2 questions
-- Q1: Gdzie znajduje się główna siedziba Uniwersytetu WSB Merito w Gdańsku?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 1), 'al. Grunwaldzka 238A', 0, TRUE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 1), 'ul. Długa 5', 1, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 1), 'ul. Szeroka 12', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 1), 'al. Zwycięstwa 42', 3, FALSE);

-- Q2: W jakiej dzielnicy Gdańska znajduje się kampus WSB Merito?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 2), 'Śródmieście', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 2), 'Wrzeszcz', 1, TRUE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 2), 'Oliwa', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 2), 'Przymorze', 3, FALSE);

-- Q3: Jaki środek transportu publicznego dojeżdża bezpośrednio do kampusu?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 3), 'Tylko autobusy', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 3), 'Tramwaje i autobusy', 1, TRUE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 3), 'Metro', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 3), 'Tylko tramwaje', 3, FALSE);

-- Q4: Co znajduje się w pobliżu kampusu WSB Merito?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 4), 'Galeria handlowa Manhattan', 0, TRUE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 4), 'Dworzec główny', 1, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 4), 'Port morski', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 4), 'Lotnisko', 3, FALSE);

-- Q5: Ile pięter ma główny budynek kampusu w Gdańsku?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 5), '3 piętra', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 5), '5 pięter', 1, TRUE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 5), '7 pięter', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 5), '10 pięter', 3, FALSE);

-- Q6: Czy kampus posiada bibliotekę?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 6), 'Tak, z czytelnią', 0, TRUE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 6), 'Nie', 1, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 6), 'Tylko wypożyczalnię', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 6), 'Tylko cyfrową', 3, FALSE);

-- Q7: Co oferuje kampus dla studentów oprócz sal wykładowych?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 7), 'Tylko stołówkę', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 7), 'Strefę relaksu i kafeterię', 1, TRUE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 7), 'Basen', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 7), 'Siłownię olimpijską', 3, FALSE);

-- Q8: Czy na terenie kampusu jest dostępne WiFi?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 8), 'Tak, dla wszystkich studentów', 0, TRUE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 8), 'Nie', 1, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 8), 'Tylko w bibliotece', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 8), 'Tylko płatne', 3, FALSE);

-- Q9: Jaki kolor dominuje w logo Uniwersytetu WSB Merito?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 9), 'Czerwony', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 9), 'Zielony', 1, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 9), 'Niebieski', 2, TRUE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 9), 'Żółty', 3, FALSE);

-- Q10: Czy kampus posiada parking dla studentów?
INSERT INTO answer_options (question_id, option_text, option_order, is_correct) VALUES
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 10), 'Tak, bezpłatny', 0, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 10), 'Tak, płatny', 1, TRUE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 10), 'Nie', 2, FALSE),
((SELECT id FROM questions WHERE category_id = 2 AND question_order = 10), 'Tylko dla pracowników', 3, FALSE);

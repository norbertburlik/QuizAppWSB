package com.example.myapplication.data

import com.example.myapplication.api.RetrofitInstance
import com.example.myapplication.model.Question
import com.example.myapplication.model.QuizCategory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object QuizRepository {

    // Pobierz wszystkie kategorie z API
    suspend fun getAllCategories(): List<QuizCategory> {
        return withContext(Dispatchers.IO) {
            try {
                val response = RetrofitInstance.api.getAllCategories()
                if (response.isSuccessful) {
                    response.body() ?: getFallbackCategories()
                } else {
                    // W przypadku błędu API, użyj danych lokalnych
                    getFallbackCategories()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                // W przypadku błędu połączenia, użyj danych lokalnych
                getFallbackCategories()
            }
        }
    }

    // Dane lokalne jako backup (fallback)
    private fun getFallbackCategories(): List<QuizCategory> {
        return listOf(
            QuizCategory(
                id = 1,
                title = "Wiedza ogólna o uczelni",
                subtitle = "Historia, programy",
                icon = "school",
                questions = getGeneralKnowledgeQuestions()
            ),
            QuizCategory(
                id = 2,
                title = "Kampus w Gdańsku",
                subtitle = "Lokalizacja, pomieszczenia",
                icon = "location",
                questions = getCampusQuestions()
            )
        )
    }

    private fun getGeneralKnowledgeQuestions(): List<Question> {
        return listOf(
            Question(
                id = 1,
                questionText = "W którym roku powstał Uniwersytet WSB Merito?",
                options = listOf(
                    "1998",
                    "2001",
                    "1995",
                    "2005"
                ),
                correctAnswerIndex = 0
            ),
            Question(
                id = 2,
                questionText = "Ile wydziałów posiada Uniwersytet WSB Merito w Gdańsku?",
                options = listOf(
                    "3 wydziały",
                    "5 wydziałów",
                    "4 wydziały",
                    "6 wydziałów"
                ),
                correctAnswerIndex = 2
            ),
            Question(
                id = 3,
                questionText = "Która z wymienionych jest główną dziedziną nauczania w WSB Merito?",
                options = listOf(
                    "Medycyna",
                    "Biznes i zarządzanie",
                    "Architektura",
                    "Biologia"
                ),
                correctAnswerIndex = 1
            ),
            Question(
                id = 4,
                questionText = "Uniwersytet WSB Merito oferuje studia:",
                options = listOf(
                    "Tylko stacjonarne",
                    "Tylko niestacjonarne",
                    "Stacjonarne i niestacjonarne",
                    "Tylko online"
                ),
                correctAnswerIndex = 2
            ),
            Question(
                id = 5,
                questionText = "Który język obcy jest najpopularniejszy na kierunkach WSB Merito?",
                options = listOf(
                    "Niemiecki",
                    "Hiszpański",
                    "Angielski",
                    "Francuski"
                ),
                correctAnswerIndex = 2
            ),
            Question(
                id = 6,
                questionText = "WSB Merito jest uczelnią:",
                options = listOf(
                    "Publiczną",
                    "Prywatną",
                    "Państwową",
                    "Międzynarodową"
                ),
                correctAnswerIndex = 1
            ),
            Question(
                id = 7,
                questionText = "Która z wymienionych specjalizacji jest dostępna w WSB Merito?",
                options = listOf(
                    "Astronomia",
                    "Marketing i media społecznościowe",
                    "Weterynaria",
                    "Geologia"
                ),
                correctAnswerIndex = 1
            ),
            Question(
                id = 8,
                questionText = "Uniwersytet WSB Merito posiada kampusy w:",
                options = listOf(
                    "Tylko w Gdańsku",
                    "W wielu miastach Polski",
                    "Tylko w Warszawie",
                    "W krajach europejskich"
                ),
                correctAnswerIndex = 1
            ),
            Question(
                id = 9,
                questionText = "Jaki tytuł otrzymują absolwenci studiów licencjackich WSB Merito?",
                options = listOf(
                    "Magister",
                    "Doktor",
                    "Licencjat",
                    "Inżynier"
                ),
                correctAnswerIndex = 2
            ),
            Question(
                id = 10,
                questionText = "Czy WSB Merito oferuje programy MBA?",
                options = listOf(
                    "Tak",
                    "Nie",
                    "Tylko dla cudzoziemców",
                    "Tylko online"
                ),
                correctAnswerIndex = 0
            )
        )
    }

    private fun getCampusQuestions(): List<Question> {
        return listOf(
            Question(
                id = 1,
                questionText = "Gdzie znajduje się główna siedziba Uniwersytetu WSB Merito w Gdańsku?",
                options = listOf(
                    "al. Grunwaldzka 238A",
                    "ul. Długa 5",
                    "ul. Szeroka 12",
                    "al. Zwycięstwa 42"
                ),
                correctAnswerIndex = 0
            ),
            Question(
                id = 2,
                questionText = "W jakiej dzielnicy Gdańska znajduje się kampus WSB Merito?",
                options = listOf(
                    "Śródmieście",
                    "Wrzeszcz",
                    "Oliwa",
                    "Przymorze"
                ),
                correctAnswerIndex = 1
            ),
            Question(
                id = 3,
                questionText = "Jaki środek transportu publicznego dojeżdża bezpośrednio do kampusu?",
                options = listOf(
                    "Tylko autobusy",
                    "Tramwaje i autobusy",
                    "Metro",
                    "Tylko tramwaje"
                ),
                correctAnswerIndex = 1
            ),
            Question(
                id = 4,
                questionText = "Co znajduje się w pobliżu kampusu WSB Merito?",
                options = listOf(
                    "Galeria handlowa Manhattan",
                    "Dworzec główny",
                    "Port morski",
                    "Lotnisko"
                ),
                correctAnswerIndex = 0
            ),
            Question(
                id = 5,
                questionText = "Ile pięter ma główny budynek kampusu w Gdańsku?",
                options = listOf(
                    "3 piętra",
                    "5 pięter",
                    "7 pięter",
                    "10 pięter"
                ),
                correctAnswerIndex = 1
            ),
            Question(
                id = 6,
                questionText = "Czy kampus posiada bibliotekę?",
                options = listOf(
                    "Tak, z czytelnią",
                    "Nie",
                    "Tylko wypożyczalnię",
                    "Tylko cyfrową"
                ),
                correctAnswerIndex = 0
            ),
            Question(
                id = 7,
                questionText = "Co oferuje kampus dla studentów oprócz sal wykładowych?",
                options = listOf(
                    "Tylko stołówkę",
                    "Strefę relaksu i kafeterię",
                    "Basen",
                    "Siłownię olimpijską"
                ),
                correctAnswerIndex = 1
            ),
            Question(
                id = 8,
                questionText = "Czy na terenie kampusu jest dostępne WiFi?",
                options = listOf(
                    "Tak, dla wszystkich studentów",
                    "Nie",
                    "Tylko w bibliotece",
                    "Tylko płatne"
                ),
                correctAnswerIndex = 0
            ),
            Question(
                id = 9,
                questionText = "Jaki kolor dominuje w logo Uniwersytetu WSB Merito?",
                options = listOf(
                    "Czerwony",
                    "Zielony",
                    "Niebieski",
                    "Żółty"
                ),
                correctAnswerIndex = 2
            ),
            Question(
                id = 10,
                questionText = "Czy kampus posiada parking dla studentów?",
                options = listOf(
                    "Tak, bezpłatny",
                    "Tak, płatny",
                    "Nie",
                    "Tylko dla pracowników"
                ),
                correctAnswerIndex = 1
            )
        )
    }
}

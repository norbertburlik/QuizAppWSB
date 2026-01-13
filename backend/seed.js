const mongoose = require('mongoose');
require('dotenv').config();
const Category = require('./models/Category');

const MONGODB_URI = process.env.MONGODB_URI || 'mongodb://localhost:27017/quiz_db';

const categories = [
  {
    id: 1,
    title: "Wiedza ogólna o uczelni",
    subtitle: "Historia, programy",
    icon: "school",
    questions: [
      {
        id: 1,
        questionText: "W którym roku powstał Uniwersytet WSB Merito?",
        options: ["1998", "2001", "1995", "2005"],
        correctAnswerIndex: 0
      },
      {
        id: 2,
        questionText: "Ile wydziałów posiada Uniwersytet WSB Merito w Gdańsku?",
        options: ["3 wydziały", "5 wydziałów", "4 wydziały", "6 wydziałów"],
        correctAnswerIndex: 2
      },
      {
        id: 3,
        questionText: "Która z wymienionych jest główną dziedziną nauczania w WSB Merito?",
        options: ["Medycyna", "Biznes i zarządzanie", "Architektura", "Biologia"],
        correctAnswerIndex: 1
      },
      {
        id: 4,
        questionText: "Uniwersytet WSB Merito oferuje studia:",
        options: ["Tylko stacjonarne", "Tylko niestacjonarne", "Stacjonarne i niestacjonarne", "Tylko online"],
        correctAnswerIndex: 2
      },
      {
        id: 5,
        questionText: "Który język obcy jest najpopularniejszy na kierunkach WSB Merito?",
        options: ["Niemiecki", "Hiszpański", "Angielski", "Francuski"],
        correctAnswerIndex: 2
      },
      {
        id: 6,
        questionText: "WSB Merito jest uczelnią:",
        options: ["Publiczną", "Prywatną", "Państwową", "Międzynarodową"],
        correctAnswerIndex: 1
      },
      {
        id: 7,
        questionText: "Która z wymienionych specjalizacji jest dostępna w WSB Merito?",
        options: ["Astronomia", "Marketing i media społecznościowe", "Weterynaria", "Geologia"],
        correctAnswerIndex: 1
      },
      {
        id: 8,
        questionText: "Uniwersytet WSB Merito posiada kampusy w:",
        options: ["Tylko w Gdańsku", "W wielu miastach Polski", "Tylko w Warszawie", "W krajach europejskich"],
        correctAnswerIndex: 1
      },
      {
        id: 9,
        questionText: "Jaki tytuł otrzymują absolwenci studiów licencjackich WSB Merito?",
        options: ["Magister", "Doktor", "Licencjat", "Inżynier"],
        correctAnswerIndex: 2
      },
      {
        id: 10,
        questionText: "Czy WSB Merito oferuje programy MBA?",
        options: ["Tak", "Nie", "Tylko dla cudzoziemców", "Tylko online"],
        correctAnswerIndex: 0
      }
    ]
  },
  {
    id: 2,
    title: "Kampus w Gdańsku",
    subtitle: "Lokalizacja, pomieszczenia",
    icon: "location",
    questions: [
      {
        id: 1,
        questionText: "Gdzie znajduje się główna siedziba Uniwersytetu WSB Merito w Gdańsku?",
        options: ["al. Grunwaldzka 238A", "ul. Długa 5", "ul. Szeroka 12", "al. Zwycięstwa 42"],
        correctAnswerIndex: 0
      },
      {
        id: 2,
        questionText: "W jakiej dzielnicy Gdańska znajduje się kampus WSB Merito?",
        options: ["Śródmieście", "Wrzeszcz", "Oliwa", "Przymorze"],
        correctAnswerIndex: 1
      },
      {
        id: 3,
        questionText: "Jaki środek transportu publicznego dojeżdża bezpośrednio do kampusu?",
        options: ["Tylko autobusy", "Tramwaje i autobusy", "Metro", "Tylko tramwaje"],
        correctAnswerIndex: 1
      },
      {
        id: 4,
        questionText: "Co znajduje się w pobliżu kampusu WSB Merito?",
        options: ["Galeria handlowa Manhattan", "Dworzec główny", "Port morski", "Lotnisko"],
        correctAnswerIndex: 0
      },
      {
        id: 5,
        questionText: "Ile pięter ma główny budynek kampusu w Gdańsku?",
        options: ["3 piętra", "5 pięter", "7 pięter", "10 pięter"],
        correctAnswerIndex: 1
      },
      {
        id: 6,
        questionText: "Czy kampus posiada bibliotekę?",
        options: ["Tak, z czytelnią", "Nie", "Tylko wypożyczalnię", "Tylko cyfrową"],
        correctAnswerIndex: 0
      },
      {
        id: 7,
        questionText: "Co oferuje kampus dla studentów oprócz sal wykładowych?",
        options: ["Tylko stołówkę", "Strefę relaksu i kafeterię", "Basen", "Siłownię olimpijską"],
        correctAnswerIndex: 1
      },
      {
        id: 8,
        questionText: "Czy na terenie kampusu jest dostępne WiFi?",
        options: ["Tak, dla wszystkich studentów", "Nie", "Tylko w bibliotece", "Tylko płatne"],
        correctAnswerIndex: 0
      },
      {
        id: 9,
        questionText: "Jaki kolor dominuje w logo Uniwersytetu WSB Merito?",
        options: ["Czerwony", "Zielony", "Niebieski", "Żółty"],
        correctAnswerIndex: 2
      },
      {
        id: 10,
        questionText: "Czy kampus posiada parking dla studentów?",
        options: ["Tak, bezpłatny", "Tak, płatny", "Nie", "Tylko dla pracowników"],
        correctAnswerIndex: 1
      }
    ]
  }
];

async function seedDatabase() {
  try {
    await mongoose.connect(MONGODB_URI);
    console.log('Connected to MongoDB');

    // Clear existing data
    await Category.deleteMany({});
    console.log('Cleared existing categories');

    // Insert new data
    await Category.insertMany(categories);
    console.log(`Successfully seeded ${categories.length} categories with questions`);

    mongoose.connection.close();
    console.log('Database connection closed');
  } catch (error) {
    console.error('Error seeding database:', error);
    process.exit(1);
  }
}

seedDatabase();

const express = require('express');
const { Pool } = require('pg');
const cors = require('cors');
require('dotenv').config();

const app = express();
const PORT = process.env.PORT || 3000;

// PostgreSQL connection pool
const pool = new Pool({
  host: process.env.DB_HOST || 'localhost',
  port: process.env.DB_PORT || 5432,
  database: process.env.DB_NAME || 'quiz_db',
  user: process.env.DB_USER || process.env.USER,
  password: process.env.DB_PASSWORD || '',
});

// Test database connection
pool.connect((err, client, release) => {
  if (err) {
    console.error('Error connecting to PostgreSQL:', err.stack);
  } else {
    console.log('Connected to PostgreSQL database');
    release();
  }
});

// Middleware
app.use(cors());
app.use(express.json());

// Routes

// Health check endpoint
app.get('/api/health', (req, res) => {
  res.json({ status: 'OK', message: 'Quiz API is running with PostgreSQL' });
});

// Get all categories with questions and answer options
app.get('/api/categories', async (req, res) => {
  try {
    // Get categories
    const categoriesResult = await pool.query(
      'SELECT id, title, subtitle, icon FROM categories ORDER BY id'
    );

    // For each category, get questions with answer options
    const categories = await Promise.all(
      categoriesResult.rows.map(async (category) => {
        // Get questions for this category
        const questionsResult = await pool.query(
          `SELECT id, question_text, question_order
           FROM questions
           WHERE category_id = $1
           ORDER BY question_order`,
          [category.id]
        );

        // For each question, get answer options
        const questions = await Promise.all(
          questionsResult.rows.map(async (question) => {
            const optionsResult = await pool.query(
              `SELECT option_text, option_order, is_correct
               FROM answer_options
               WHERE question_id = $1
               ORDER BY option_order`,
              [question.id]
            );

            // Format to match Android app expectations
            return {
              id: question.question_order, // Use question_order as id for consistency
              questionText: question.question_text,
              options: optionsResult.rows.map(opt => opt.option_text),
              correctAnswerIndex: optionsResult.rows.findIndex(opt => opt.is_correct)
            };
          })
        );

        return {
          id: category.id,
          title: category.title,
          subtitle: category.subtitle,
          icon: category.icon,
          questions: questions
        };
      })
    );

    res.json(categories);
  } catch (error) {
    console.error('Error fetching categories:', error);
    res.status(500).json({ error: error.message });
  }
});

// Get specific category by id
app.get('/api/categories/:id', async (req, res) => {
  try {
    const categoryId = parseInt(req.params.id);

    // Get category
    const categoryResult = await pool.query(
      'SELECT id, title, subtitle, icon FROM categories WHERE id = $1',
      [categoryId]
    );

    if (categoryResult.rows.length === 0) {
      return res.status(404).json({ error: 'Category not found' });
    }

    const category = categoryResult.rows[0];

    // Get questions for this category
    const questionsResult = await pool.query(
      `SELECT id, question_text, question_order
       FROM questions
       WHERE category_id = $1
       ORDER BY question_order`,
      [categoryId]
    );

    // For each question, get answer options
    const questions = await Promise.all(
      questionsResult.rows.map(async (question) => {
        const optionsResult = await pool.query(
          `SELECT option_text, option_order, is_correct
           FROM answer_options
           WHERE question_id = $1
           ORDER BY option_order`,
          [question.id]
        );

        return {
          id: question.question_order,
          questionText: question.question_text,
          options: optionsResult.rows.map(opt => opt.option_text),
          correctAnswerIndex: optionsResult.rows.findIndex(opt => opt.is_correct)
        };
      })
    );

    res.json({
      id: category.id,
      title: category.title,
      subtitle: category.subtitle,
      icon: category.icon,
      questions: questions
    });
  } catch (error) {
    console.error('Error fetching category:', error);
    res.status(500).json({ error: error.message });
  }
});

// Get questions from a specific category
app.get('/api/categories/:id/questions', async (req, res) => {
  try {
    const categoryId = parseInt(req.params.id);

    // Check if category exists
    const categoryCheck = await pool.query(
      'SELECT id FROM categories WHERE id = $1',
      [categoryId]
    );

    if (categoryCheck.rows.length === 0) {
      return res.status(404).json({ error: 'Category not found' });
    }

    // Get questions
    const questionsResult = await pool.query(
      `SELECT id, question_text, question_order
       FROM questions
       WHERE category_id = $1
       ORDER BY question_order`,
      [categoryId]
    );

    // For each question, get answer options
    const questions = await Promise.all(
      questionsResult.rows.map(async (question) => {
        const optionsResult = await pool.query(
          `SELECT option_text, option_order, is_correct
           FROM answer_options
           WHERE question_id = $1
           ORDER BY option_order`,
          [question.id]
        );

        return {
          id: question.question_order,
          questionText: question.question_text,
          options: optionsResult.rows.map(opt => opt.option_text),
          correctAnswerIndex: optionsResult.rows.findIndex(opt => opt.is_correct)
        };
      })
    );

    res.json(questions);
  } catch (error) {
    console.error('Error fetching questions:', error);
    res.status(500).json({ error: error.message });
  }
});

// Start server
app.listen(PORT, () => {
  console.log(`Server is running on http://localhost:${PORT}`);
  console.log(`API endpoints:`);
  console.log(`  GET /api/health - Health check`);
  console.log(`  GET /api/categories - Get all categories`);
  console.log(`  GET /api/categories/:id - Get specific category`);
  console.log(`  GET /api/categories/:id/questions - Get questions from category`);
});

// Handle graceful shutdown
process.on('SIGINT', async () => {
  console.log('Shutting down gracefully...');
  await pool.end();
  process.exit(0);
});

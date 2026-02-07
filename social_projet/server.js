const express = require('express');
const cookieParser = require('cookie-parser');
const userRoutes = require('./routes/user.routes');
const postRoutes = require('./routes/post.routes');
const connectDB = require('./config/db');
const { checkUser, requireAuth } = require('./middleware/auth.middleware');
require('dotenv').config({ path: './config/.env' });
const cors =  require('cors');



const app = express();

const corsOptions = {
  origin: process.env.CLIENT_URL,
  credentials: true,
  allowedHeaders: ['sessionId', 'Content-Type'],
  exposedHeaders: ['sessionId'],
  methods : 'GET, HEAD,PUT,PATCH,POST,DELETE',
  preflightContinue: false
};



app.use(cors(corsOptions));
                         


app.use(express.json());
app.use(cookieParser());

// Middleware global qui va définir res.locals.user si token valide
app.use(checkUser);

// Route protégée qui nécessite authentification
app.get('/jwtid', requireAuth, (req, res) => {
  res.status(200).json({ id: req.userId });
});

// Routes API
app.use('/api/user', userRoutes);
app.use('/api/post', postRoutes);

// Connexion à la base de données
connectDB();

const PORT = process.env.PORT || 5000;
app.listen(PORT, () => console.log(`Serveur lancé sur le port ${PORT}`));

console.log('Lancement de server.js');

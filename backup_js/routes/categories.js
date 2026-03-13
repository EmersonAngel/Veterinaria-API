const express = require('express');
const router = express.Router();
const categoryController = require('../controllers/categories');

// Definir la ruta POST usando el método del controlador
router.post('/', categoryController.create);

// ESTA LÍNEA ES VITAL:
module.exports = router;

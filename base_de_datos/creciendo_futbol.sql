-- =====================================================================
-- Creciendo con el Fútbol · Script de base de datos (SQLite)
-- Estructura y datos de ejemplo de creciendo_futbol.db
--
-- La aplicación crea estas tablas sola mediante Room (AppDatabase,
-- versión 7). Este script reproduce esa estructura para consultarla
-- o probarla fuera de la app (por ejemplo, con DB Browser for SQLite).
-- No hace falta importarlo en el teléfono ni en el emulador.
--
-- Formatos: fecha dd/MM/yyyy, hora HH:mm, booleanos 0/1.
-- Usuarios de prueba: admin / admin123 y delegado / delegado123
-- (la contraseña se guarda como hash SHA-256, nunca en texto plano).
-- =====================================================================

PRAGMA foreign_keys = ON;

DROP TABLE IF EXISTS evento;
DROP TABLE IF EXISTS partido;
DROP TABLE IF EXISTS jugador;
DROP TABLE IF EXISTS equipo;
DROP TABLE IF EXISTS cancha;
DROP TABLE IF EXISTS campeonato;
DROP TABLE IF EXISTS usuario;

-- ---------------------------------------------------------------------
-- Estructura
-- ---------------------------------------------------------------------
CREATE TABLE campeonato (
    id          INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    nombre      TEXT NOT NULL,
    categoria   TEXT NOT NULL,
    formato     TEXT NOT NULL,
    fechaInicio TEXT NOT NULL
);

CREATE TABLE equipo (
    id        INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    nombre    TEXT NOT NULL,
    delegado  TEXT NOT NULL,
    categoria TEXT NOT NULL,
    jugadores INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE jugador (
    id       INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    equipoId INTEGER NOT NULL,
    nombre   TEXT NOT NULL,
    dorsal   INTEGER NOT NULL,
    edad     INTEGER NOT NULL,
    posicion TEXT NOT NULL,
    FOREIGN KEY (equipoId) REFERENCES equipo(id) ON DELETE CASCADE
);
CREATE INDEX index_jugador_equipoId ON jugador(equipoId);

CREATE TABLE cancha (
    id        INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    nombre    TEXT NOT NULL,
    direccion TEXT NOT NULL,
    tipo      TEXT NOT NULL,
    capacidad INTEGER NOT NULL
);

-- local, visitante y cancha se guardan por nombre (relación lógica)
CREATE TABLE partido (
    id             INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    local          TEXT NOT NULL,
    visitante      TEXT NOT NULL,
    cancha         TEXT NOT NULL,
    fecha          TEXT NOT NULL,
    hora           TEXT NOT NULL,
    notificar      INTEGER NOT NULL DEFAULT 0,
    jugado         INTEGER NOT NULL DEFAULT 0,
    golesLocal     INTEGER NOT NULL DEFAULT 0,
    golesVisitante INTEGER NOT NULL DEFAULT 0
);

-- tipo: GOL, AMARILLA o ROJA. partidoId y jugadorId son relaciones lógicas
CREATE TABLE evento (
    id        INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    partidoId INTEGER NOT NULL,
    jugadorId INTEGER NOT NULL,
    tipo      TEXT NOT NULL,
    minuto    INTEGER NOT NULL
);

-- rol: ADMIN o DELEGADO
CREATE TABLE usuario (
    id        INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    usuario   TEXT NOT NULL,
    claveHash TEXT NOT NULL,
    rol       TEXT NOT NULL
);

-- ---------------------------------------------------------------------
-- Datos de ejemplo
-- ---------------------------------------------------------------------
INSERT INTO usuario (usuario, claveHash, rol) VALUES
 ('admin',    '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'ADMIN'),
 ('delegado', 'bcf67886da1513f021a4badb348c1efc476026d7184f58932667257aab64d143', 'DELEGADO');

INSERT INTO campeonato (nombre, categoria, formato, fechaInicio) VALUES
 ('Copa Huanuco', 'Sub-15', 'Todos contra todos', '05/12/2026');

INSERT INTO cancha (nombre, direccion, tipo, capacidad) VALUES
 ('Complejo Deportivo Paucarbamba', 'Av. Universitaria 123', 'Césped sintético', 300),
 ('Campo La Colectora',             'Jr. Los Pinos 450',     'Loza deportiva',   150),
 ('Estadio Heraclio Tapia',         'Av. Los Incas 800',     'Césped natural',  5000);

INSERT INTO equipo (nombre, delegado, categoria, jugadores) VALUES
 ('Pavito Tarazona',  'Juan Ramirez Perez', 'Sub-15', 3),
 ('Juventud Pillco',  'Rosa Vega Salazar',  'Sub-15', 3),
 ('Nilfrens Sports',  'Luis Mejia Torres',  'Sub-15', 3);

INSERT INTO jugador (equipoId, nombre, dorsal, edad, posicion) VALUES
 (1, 'Andre Aguilar Aguirre',  2, 15, 'Defensa'),
 (1, 'Mateo Aguirre Alvarado', 9, 15, 'Delantero'),
 (1, 'Nilton Perez Gonzales', 10, 14, 'Mediocampista'),
 (2, 'Diego Rojas Calero',     1, 15, 'Arquero'),
 (2, 'Carlos Leon Huaman',     5, 15, 'Defensa'),
 (2, 'Bruno Cano Ortiz',       9, 14, 'Delantero'),
 (3, 'Gonzalo Fabian Villegas',11, 15, 'Mediocampista'),
 (3, 'Jeferson Guivara Morales',24, 15, 'Defensa'),
 (3, 'Piero Soto Lazaro',      7, 14, 'Delantero');

-- Partido 1 (jugado): Pavito Tarazona 2 - 1 Juventud Pillco
-- Partido 2 (jugado): Nilfrens Sports 0 - 0 Pavito Tarazona
-- Partido 3 (pendiente): Juventud Pillco vs Nilfrens Sports
INSERT INTO partido (local, visitante, cancha, fecha, hora, notificar, jugado, golesLocal, golesVisitante) VALUES
 ('Pavito Tarazona', 'Juventud Pillco',  'Complejo Deportivo Paucarbamba', '20/11/2026', '10:00', 0, 1, 2, 1),
 ('Nilfrens Sports', 'Pavito Tarazona',  'Campo La Colectora',             '25/11/2026', '10:00', 0, 1, 0, 0),
 ('Juventud Pillco', 'Nilfrens Sports',  'Estadio Heraclio Tapia',         '07/12/2026', '15:00', 1, 0, 0, 0);

-- Eventos del partido 1: dos goles de Pavito, un gol y una roja de Juventud
INSERT INTO evento (partidoId, jugadorId, tipo, minuto) VALUES
 (1, 2, 'GOL',   12),
 (1, 3, 'GOL',   55),
 (1, 6, 'GOL',   70),
 (1, 5, 'ROJA',  80);

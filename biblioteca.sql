-- SQLite: base de datos para practicar JDBC con Java 21.
-- Ejecutar sobre biblioteca.db. No elimina tablas ni datos existentes.
-- Los datos iniciales se insertan solo si no existe el mismo titulo y autor.
PRAGMA foreign_keys = ON;
BEGIN TRANSACTION;

CREATE TABLE IF NOT EXISTS libros (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    titulo TEXT NOT NULL,
    autor TEXT NOT NULL,
    anio INTEGER,
    disponible INTEGER NOT NULL DEFAULT 1 CHECK (disponible IN (0, 1))
);

CREATE TABLE IF NOT EXISTS prestamos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    libro_id INTEGER NOT NULL,
    lector TEXT NOT NULL,
    fecha TEXT NOT NULL,
    devuelto INTEGER NOT NULL DEFAULT 0,
    FOREIGN KEY (libro_id) REFERENCES libros(id)
);

WITH datos(titulo, autor, anio) AS (
    VALUES
        ('1984', 'George Orwell', 1949),
        ('El Quijote', 'Miguel de Cervantes', 1605),
        ('Fundación', 'Isaac Asimov', 1951),
        ('El Hobbit', 'J. R. R. Tolkien', 1937),
        ('Dune', 'Frank Herbert', 1965),
        ('Rebelión en la granja', 'George Orwell', 1945),
        ('Yo, robot', 'Isaac Asimov', 1950),
        ('El señor de los anillos', 'J. R. R. Tolkien', 1954),
        ('Fahrenheit 451', 'Ray Bradbury', 1953),
        ('Un mundo feliz', 'Aldous Huxley', 1932),
        ('La máquina del tiempo', 'H. G. Wells', 1895),
        ('Libro sin fecha', 'Autor desconocido', NULL)
)
INSERT INTO libros (titulo, autor, anio)
SELECT d.titulo, d.autor, d.anio FROM datos d
WHERE NOT EXISTS (
    SELECT 1 FROM libros l WHERE l.titulo = d.titulo AND l.autor = d.autor
);

COMMIT;

-- Consultas de comprobacion (opcionales):
SELECT * FROM libros ORDER BY id;
SELECT * FROM prestamos;
-- SELECT * FROM libros WHERE anio IS NULL;
-- SELECT autor, COUNT(*) FROM libros GROUP BY autor;
-- Para practicar transacciones, la tabla prestamos comienza vacia.
-- PRAGMA foreign_keys = ON debe ejecutarse en cada nueva conexion JDBC.

-- WARNING: running this again erases the table (including items added in the app) and reloads these rows
DROP TABLE IF EXISTS spots;

CREATE TABLE spots (
  id          INTEGER PRIMARY KEY AUTOINCREMENT,
  name        TEXT NOT NULL,
  town        TEXT NOT NULL,
  category    TEXT NOT NULL,
  description TEXT NOT NULL DEFAULT '',
  price       REAL NOT NULL DEFAULT 0,   -- parking fee in pesos
  image_url   TEXT NOT NULL DEFAULT ''
);

-- SAMPLE ROWS: replace every row with a REAL mall before submitting (name, town, category, description, parking fee)
INSERT INTO spots (name, town, category, description, price) VALUES
('Sample Mall 1',  'Town', 'Supermall',        'Replace me', 40),
('Sample Mall 2',  'Town', 'Community Mall',   'Replace me', 20),
('Sample Mall 3',  'Town', 'Department Store', 'Replace me', 0),
('Sample Mall 4',  'Town', 'Outlet',           'Replace me', 30),
('Sample Mall 5',  'Town', 'Supermall',        'Replace me', 50),
('Sample Mall 6',  'Town', 'Community Mall',   'Replace me', 20),
('Sample Mall 7',  'Town', 'Department Store', 'Replace me', 0),
('Sample Mall 8',  'Town', 'Outlet',           'Replace me', 30),
('Sample Mall 9',  'Town', 'Supermall',        'Replace me', 40),
('Sample Mall 10', 'Town', 'Community Mall',   'Replace me', 20);

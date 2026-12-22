-- WARNING: running this again erases the table and reloads these rows
DROP TABLE IF EXISTS spots;

CREATE TABLE spots (
  id          INTEGER PRIMARY KEY AUTOINCREMENT,
  name        TEXT NOT NULL,
  town        TEXT NOT NULL,
  category    TEXT NOT NULL,
  description TEXT NOT NULL DEFAULT '',
  price       REAL NOT NULL DEFAULT 0,
  image_url   TEXT NOT NULL DEFAULT ''
);

-- SAMPLE ROWS: replace every one with a real food spot before submitting
INSERT INTO spots (name, town, category, description, price) VALUES
('Sample Spot 1',  'Town', 'Supermall',      'Replace me', 80),
('Sample Spot 2',  'Town', 'Community Mall',        'Replace me', 120),
('Sample Spot 3',  'Town', 'Department Store', 'Replace me', 20),
('Sample Spot 4',  'Town', 'Outlet',     'Replace me', 60),
('Sample Spot 5',  'Town', 'Supermall',      'Replace me', 100),
('Sample Spot 6',  'Town', 'Community Mall',        'Replace me', 90),
('Sample Spot 7',  'Town', 'Department Store', 'Replace me', 25),
('Sample Spot 8',  'Town', 'Outlet',     'Replace me', 50),
('Sample Spot 9',  'Town', 'Supermall',      'Replace me', 150),
('Sample Spot 10', 'Town', 'Community Mall',        'Replace me', 110);

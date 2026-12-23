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
INSERT INTO spots (name, town, category, description, price, image_url) VALUES
('SM City Urdaneta Central', 'Urdaneta City', 'Supermall', 'Largest mall in Pangasinan featuring The SM Store, SM Supermarket, cinemas, Cyberzone, and frontline government services.', 30, 'https://upload.wikimedia.org/wikipedia/en/b/b6/SM_City_Urdaneta_%28McArthur_Highway%2C_Urdaneta%2C_Pangasinan%29%282018-11-27%29.jpg?utm_source=en.wikipedia.org&utm_campaign=index&utm_content=original'),
('Robinsons Place Pangasinan', 'Calasiao', 'Supermall', 'Full-service regional mall with Robinsons Department Store, Supermarket, Movieworld cinemas, and Lingkod Pinoy Center.', 0, 'https://upload.wikimedia.org/wikipedia/en/e/e5/RobinsonsPlaceCalasiaojf959.JPG?utm_source=en.wikipedia.org&utm_campaign=index&utm_content=original'),
('SM Center Dagupan', 'Dagupan City', 'Community Mall', 'Community mall anchored by SM Hypermarket, Cyberzone, Paw Park, and an integrated public transport terminal.', 20, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSF85W7cO69NGyQVD8xYfUJQQnkzx3EP04oit-qrGtOzl92l0JZsuqg_ilz&s=10'),
('SM City Rosales', 'Rosales', 'Supermall', 'Major eastern Pangasinan shopping hub near TPLEX with The SM Store, SM Hypermarket, cinemas, and a transport terminal.', 0, 'https://upload.wikimedia.org/wikipedia/en/e/e6/SM_City_Rosales_%28McArthur_Highway%2C_Carmen%2C_Rosales%2C_Pangasinan%29%282018-11-27%29.jpg?utm_source=en.wikipedia.org&utm_campaign=index&utm_content=original'),
('CSI Mall Dagupan', 'Dagupan City', 'Community Mall', 'Spacious local mall featuring CSI Supermarket, Department Store, cinema, bowling alley, and event atriums.', 0, 'https://lh3.googleusercontent.com/grass-cs/AL4_8WhriBWa4nRfo2OafuZQuPXCMmRp-5LyjKiltAtMrSDvNgOCPrVV_YXJVWchBLO_gJolVNsFkVMEf7AcB9u00D2j66gRUrJImNTNkQljWz8CDu26l1nELQr2n3zEwKOKajm8KA8R=s680-w680-h510-rw'),
('Magic Mall San Carlos', 'San Carlos City', 'Community Mall', 'Neighborhood shopping center along Roxas Blvd with supermarket, department store, arcade, and CineMagic theater.', 30, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT15lqu4cNvHK3d9w0yahShIEz0rsh4j0WgzMD6yLwGcZPFb3IBlr0NuOw&s=10'),
('Magic Mall Tayug', 'Tayug', 'Department Store', 'Practical eastern Pangasinan commercial stop offering grocery shopping, retail stalls, and staple fast-food dining.', 0, 'https://upload.wikimedia.org/wikipedia/commons/5/5c/FvfTayugPangasinan5367_25.JPG?utm_source=commons.wikimedia.org&utm_campaign=index&utm_content=original'),
('Nepo Mall Dagupan', 'Dagupan City', 'Community Mall', 'Long-running downtown Dagupan mall anchored by Robinsons Supermarket, cinemas, coworking spaces, and retail shops.', 0, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQmjSbZsKCTW4JM_vGh-vmEd_zImNfn4XjRsR5IzdaeNNT38wiGi4c-_o8p&s=10'),
('CB Mall Urdaneta', 'Urdaneta City', 'Community Mall', 'Supermarket-anchored mall along MacArthur Highway housing retail shops, dining, pickleball courts, and government offices.', 30, 'https://irs1.4sqi.net/img/general/original/1VDMHEX1VRCRWRTOLOUCGCGIRJVVKXDG3TQNBTZZ5QF0UV0A.jpg'),
('San Carlos Town Center', 'San Carlos City', 'Community Mall', 'Solar-powered two-level mall featuring Robinsons Supermarket, Lammart Department Store, and family amusement zones.', 30, 'https://www.sancarlostowncenter.com/img/home_aboutus.jpg');



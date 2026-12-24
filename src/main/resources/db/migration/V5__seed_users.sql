-- Comptes de test : bob (admin) et anna (membre), mot de passe 12345678
INSERT INTO users (login, password, firstname, lastname, email, langue, role, created_at) VALUES
('bob', '$2a$12$EyDxX5wWsrJGIyo2MFIRR.LqLmmqssUdPgwasMrG7TvZmjW9ECeLW', 'Bob', 'Sull', 'bob@sull.com', 'fr', 'ADMIN', NOW()),
('anna', '$2a$12$EyDxX5wWsrJGIyo2MFIRR.LqLmmqssUdPgwasMrG7TvZmjW9ECeLW', 'Anna', 'Lyse', 'anna.lyse@sull.com', 'en', 'MEMBER', NOW());

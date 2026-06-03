

USE fraudproject;

-- Données de test 

-- Insertion des clients
INSERT INTO clients (nom, pays, date_inscription) VALUES
('Dupont Martin', 'France', '2023-01-15'),
('Smith John', 'USA', '2023-02-20'),
('El Amrani Fatima', 'Maroc', '2023-03-10'),
('Rossi Luca', 'Italie', '2023-04-05'),
('Müller Hans', 'Allemagne', '2023-05-12');



--  Insertion des comptes
INSERT INTO compte (client_id, solde, devise) VALUES (1, 1250.75, 'EUR');
INSERT INTO compte (client_id, solde, devise) VALUES (1, 5000.00, 'EUR');
INSERT INTO compte (client_id, solde, devise) VALUES (2, 320.50, 'USD');
INSERT INTO compte (client_id, solde, devise) VALUES (2, 12000.00, 'USD');
INSERT INTO compte (client_id, solde, devise) VALUES (3, 850.00, 'MAD');
INSERT INTO compte (client_id, solde, devise) VALUES (3, 3000.00, 'MAD');
INSERT INTO compte (client_id, solde, devise) VALUES (4, 2100.30, 'EUR');
INSERT INTO compte (client_id, solde, devise) VALUES (4, 7500.00, 'EUR');
INSERT INTO compte (client_id, solde, devise) VALUES (5, 567.80, 'EUR');

-- Détails des comptes (courant / épargne)
INSERT INTO compte_courant (compte_id, decouvert) VALUES
(1, 500.00),   -- Dupont Martin
(3, 200.00),   -- Smith John
(5, 300.00),   -- El Amrani Fatima
(7, 400.00),   -- Rossi Luca
(9, 150.00);   -- Müller Hans


INSERT INTO compte_epargne (compte_id, taux_interet, limite_retrait) VALUES
(2, 1.5, 1000.00),   -- Dupont Martin
(4, 2.0, 2000.00),   -- Smith John
(6, 1.2, 800.00),    -- El Amrani Fatima
(8, 1.8, 1500.00),   -- Rossi Luca
(9, 2.2, 3000.00);  -- Müller Hans


-- Transactions (normales et suspectes)
INSERT INTO transactions (compte_id, montant, type_t, timestamp_t, pays_origine) VALUES
(1, 50.00, 'DEBIT', '2025-01-10 09:23:00', 'France'),
(1, 200.00, 'CREDIT', '2025-01-12 14:15:00', 'France'),
(1, 80.00, 'DEBIT', '2025-01-15 18:45:00', 'France'),
(1, 1500.00, 'DEBIT', '2025-01-20 22:10:00', 'Nigeria');  -- suspect : montant élevé + pays inhabituel

INSERT INTO transactions (compte_id, montant, type_t, timestamp_t, pays_origine) VALUES
(2, 300.00, 'DEBIT', '2025-01-05 10:00:00', 'France'),
(2, 1000.00, 'DEBIT', '2025-01-18 11:30:00', 'France');

INSERT INTO transactions (compte_id, montant, type_t, timestamp_t, pays_origine) VALUES
(3, 45.00, 'DEBIT', '2025-01-08 08:00:00', 'USA'),
(3, 120.00, 'CREDIT', '2025-01-09 12:00:00', 'Canada'),
(3, 2000.00, 'DEBIT', '2025-01-22 03:15:00', 'Russie');  -- suspect : heure inhabituelle + pays à risque

INSERT INTO transactions (compte_id, montant, type_t, timestamp_t, pays_origine) VALUES
(4, 500.00, 'DEBIT', '2025-01-14 09:00:00', 'USA');

INSERT INTO transactions (compte_id, montant, type_t, timestamp_t, pays_origine) VALUES
(5, 200.00, 'DEBIT', '2025-01-07 16:30:00', 'Maroc'),
(5, 350.00, 'CREDIT', '2025-01-11 20:00:00', 'France'),
(5, 600.00, 'DEBIT', '2025-01-19 14:45:00', 'Maroc');

INSERT INTO transactions (compte_id, montant, type_t, timestamp_t, pays_origine) VALUES
(6, 200.00, 'DEBIT', '2025-01-21 09:15:00', 'Maroc');

INSERT INTO transactions (compte_id, montant, type_t, timestamp_t, pays_origine) VALUES
(7, 30.00, 'DEBIT', '2025-01-06 11:10:00', 'Italie'),
(7, 5000.00, 'CREDIT', '2025-01-13 13:00:00', 'Luxembourg'), -- gros crédit, normal
(7, 1200.00, 'DEBIT', '2025-01-16 19:30:00', 'Italie'),
(7, 3000.00, 'DEBIT', '2025-01-23 01:20:00', 'Syrie'); -- suspect : pays sous sanctions

INSERT INTO transactions (compte_id, montant, type_t, timestamp_t, pays_origine) VALUES
(8, 1500.00, 'DEBIT', '2025-01-17 10:45:00', 'Italie');

INSERT INTO transactions (compte_id, montant, type_t, timestamp_t, pays_origine) VALUES
(9, 100.00, 'DEBIT', '2025-01-04 09:00:00', 'Allemagne'),
(9, 80.00, 'DEBIT', '2025-01-04 09:05:00', 'Allemagne'),
(9, 90.00, 'DEBIT', '2025-01-04 09:08:00', 'Allemagne'); -- suspect : rafale de petits débits

-- Alertes de fraude (liées aux transactions suspectes)
INSERT INTO alerts (transaction_id, reason, timestamp_a) VALUES
(4, 'Montant élevé et pays à risque (Nigeria)', '2025-01-20 22:15:00');

-- transaction id 7 (compte 3, Russie à 03:15)
INSERT INTO alerts (transaction_id, reason, timestamp_a) VALUES
(7, 'Heure inhabituelle (03:15) et pays sous surveillance (Russie)', '2025-01-22 03:20:00');

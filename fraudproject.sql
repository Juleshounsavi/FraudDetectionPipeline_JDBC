
CREATE DATABASE fraudproject;

USE fraudproject;

CREATE TABLE clients(
	id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(20) NOT NULL,
    pays VARCHAR(20) NOT NULL,
    date_inscription DATETIME
);

CREATE TABLE compte(
	id INT AUTO_INCREMENT PRIMARY KEY,
    client_id INT NOT NULL,
    solde DOUBLE,
    devise VARCHAR(20) NOT NULL
);


CREATE TABLE compte_courant(
	compte_id INT PRIMARY KEY,
    decouvert DOUBLE NOT NULL,
    FOREIGN KEY (compte_id) REFERENCES compte(id) ON DELETE CASCADE
);


CREATE TABLE compte_epargne(
	compte_id INT PRIMARY KEY,
    taux_interet DOUBLE NOT NULL,
    limite_retrait DOUBLE NOT NULL,
	FOREIGN KEY (compte_id) REFERENCES compte(id) ON DELETE CASCADE
);



CREATE TABLE transactions(
	id INT AUTO_INCREMENT PRIMARY KEY,
    compte_id INT NOT NULL,
    montant DOUBLE NOT NULL,
    type_t VARCHAR(20) CHECK(type_t IN ('DEBIT','CREDIT')),
    timestamp_t DATETIME  NOT NULL,
    pays_origine VARCHAR(20) NOT NULL,
	FOREIGN KEY (compte_id) REFERENCES compte(id) 
);

CREATE TABLE alerts(
	id INT AUTO_INCREMENT PRIMARY KEY,
    transaction_id INT,
    reason VARCHAR(255) NOT NULL,
    timestamp_a DATETIME NOT NULL,
	FOREIGN KEY (transaction_id) REFERENCES transactions(id)
);


SELECT * FROM alerts;
SELECT * FROM clients;
SELECT * FROM compte;
SELECT * FROM compte_courant;
SELECT * FROM compte_courant;
SELECT * FROM transactions;
















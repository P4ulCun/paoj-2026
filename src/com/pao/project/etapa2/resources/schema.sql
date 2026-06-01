-- drop pt fresh start
-- DROP TABLE IF EXISTS carduri;
-- DROP TABLE IF EXISTS tranzactii;
-- DROP TABLE IF EXISTS conturi;
-- DROP TABLE IF EXISTS clienti;

CREATE TABLE IF NOT EXISTS clienti (
    id         INTEGER PRIMARY KEY AUTOINCREMENT,
    cnp        TEXT    NOT NULL UNIQUE,
    nume       TEXT    NOT NULL,
    prenume    TEXT    NOT NULL
);

CREATE TABLE IF NOT EXISTS conturi (
    iban             TEXT    PRIMARY KEY,
    fonduri          REAL    NOT NULL DEFAULT 0.0,
    id_client        INTEGER NOT NULL,
    este_activ       INTEGER NOT NULL DEFAULT 1,
    tip_cont         TEXT    NOT NULL CHECK (tip_cont IN ('CURENT', 'ECONOMII')),
    dobanda_procent  REAL    DEFAULT NULL,
    FOREIGN KEY (id_client) REFERENCES clienti(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS carduri (
    numar          TEXT PRIMARY KEY,
    cnp_titular    TEXT NOT NULL,
    data_exp       TEXT NOT NULL,
    security_code  TEXT NOT NULL,
    iban           TEXT NOT NULL,
    pin            TEXT NOT NULL,
    este_blocat    INTEGER NOT NULL DEFAULT 0,
    FOREIGN KEY (iban) REFERENCES conturi(iban) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS tranzactii (
    id               INTEGER PRIMARY KEY AUTOINCREMENT,
    suma             REAL    NOT NULL,
    timp             TEXT    NOT NULL,
    giving           TEXT    DEFAULT NULL,
    receiving        TEXT    DEFAULT NULL,
    tip_tranzactie   TEXT    NOT NULL,
    FOREIGN KEY (giving)    REFERENCES conturi(iban) ON DELETE SET NULL,
    FOREIGN KEY (receiving) REFERENCES conturi(iban) ON DELETE SET NULL
);

-- ============================================================
-- Schema pentru Aplicatia Bancara — Proiect PAO Etapa II
-- Baza de date: SQLite (compatibil MySQL cu modificari minore)
-- ============================================================

-- Drop in ordinea inversa a dependentelor
DROP TABLE IF EXISTS carduri;
DROP TABLE IF EXISTS tranzactii;
DROP TABLE IF EXISTS conturi;
DROP TABLE IF EXISTS clienti;

-- Tabela clienti
CREATE TABLE clienti (
    id         INTEGER PRIMARY KEY AUTOINCREMENT,
    cnp        TEXT    NOT NULL UNIQUE,
    nume       TEXT    NOT NULL,
    prenume    TEXT    NOT NULL
);

-- Tabela conturi (single-table inheritance: CURENT / ECONOMII)
CREATE TABLE conturi (
    iban             TEXT    PRIMARY KEY,
    fonduri          REAL    NOT NULL DEFAULT 0.0,
    id_client        INTEGER NOT NULL,
    este_activ       INTEGER NOT NULL DEFAULT 1,
    tip_cont         TEXT    NOT NULL CHECK (tip_cont IN ('CURENT', 'ECONOMII')),
    dobanda_procent  REAL    DEFAULT NULL,
    FOREIGN KEY (id_client) REFERENCES clienti(id) ON DELETE CASCADE
);

-- Tabela carduri
CREATE TABLE carduri (
    numar          TEXT PRIMARY KEY,
    cnp_titular    TEXT NOT NULL,
    data_exp       TEXT NOT NULL,        -- format YYYY-MM
    security_code  TEXT NOT NULL,
    iban           TEXT NOT NULL,
    pin            TEXT NOT NULL,
    este_blocat    INTEGER NOT NULL DEFAULT 0,
    FOREIGN KEY (iban) REFERENCES conturi(iban) ON DELETE CASCADE
);

-- Tabela tranzactii
CREATE TABLE tranzactii (
    id               INTEGER PRIMARY KEY AUTOINCREMENT,
    suma             REAL    NOT NULL,
    timp             TEXT    NOT NULL,   -- ISO-8601 LocalDateTime
    giving           TEXT    DEFAULT NULL,
    receiving        TEXT    DEFAULT NULL,
    tip_tranzactie   TEXT    NOT NULL,
    FOREIGN KEY (giving)    REFERENCES conturi(iban) ON DELETE SET NULL,
    FOREIGN KEY (receiving) REFERENCES conturi(iban) ON DELETE SET NULL
);

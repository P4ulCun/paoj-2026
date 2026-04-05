# Proiect Java - Etapa 1: Aplicație Bancară

## 1. Definirea sistemului

Acest proiect modelează un sistem bancar simplificat, cuprinzând gestiunea clienților, conturilor bancare, cardurilor și a tranzacțiilor.

### 1.1 — Lista cu 10 acțiuni / interogări posibile în sistem

1. **Adaugă un client nou** - Se înregistrează un client nou pe baza numelui, prenumelui și CNP-ului.
2. **Deschide un cont bancar** - Deschide un cont (Curent sau de Economii) asociat unui client existent.
3. **Emite un card** - Generează un nou card de debit atașat unui anumit cont bancar.
4. **Efectuează o depunere** - Adaugă fonduri într-un cont specificat prin IBAN.
5. **Efectuează o retragere** - Retrage fonduri numerar dintr-un cont dat, dacă soldul este suficient.
6. **Transferă bani** - Transferă o sumă de bani între două conturi bancare diferite.
7. **Afișează toate conturile unui client** - Listează conturile bancare asociate unui anumit CNP.
8. **Generează extras de cont** - Formează un istoric al tuturor tranzacțiilor dintr-o anumită perioadă pentru un cont.
9. **Blochează un card** - Marchează un card ca fiind inactiv din motive de siguranță.
10. **Listează toți clienții** - Afișează toți clienții înregistrați în baza de date a băncii.
11. **Interogare sold** - Afiseaza cate fonduri are un cont, dupa iban.
### 1.2 — Lista cu cel puțin 8 tipuri de obiecte din domeniu

1. **Client** - Modelează informațiile persoanelor care accesează serviciile băncii.
2. **ContBancar** - Clasă abstractă de bază pentru conceptualizarea detaliilor financiare.
3. **ContCurent** - Tip de cont standard folosit pentru operațiuni uzuale.
4. **ContEconomii** - Tip de cont cu rată a dobânzii pentru păstrarea fondurilor pe termen lung.
5. **Card** - Entitate care reprezintă cardul fizic sau virtual emis pe numele unui titular.
6. **Tranzactie** - Modelează înregistrările transferurilor de bani/depunerilor/retragerilor într-un mod imutabil.
7. **ExtrasCont** - Entitate ce grupează colecția sortată a tranzacțiilor bancare pe o durată specificată.
8. **Banca** - (Dacă este extinsă ulterior) gestionează lista complexă a tuturor elementelor structurale.

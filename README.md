<img width="906" height="202" alt="image" src="https://github.com/user-attachments/assets/f37720cb-e90d-4708-b085-8f4c8a1bf961" />
Nel mio diagramma ho scelto di fare i dipendenti one to many a prenotazioni essendo che un utente può avere più prenotazioni ma una prenotazione può avere solo un utente.
Le prenotazioni sono inoltre many to one a viaggio siccome una prenotazione può contenere solo un viaggio ma un viaggio può avere più prenotazioni (esempio di più colleghi che prenotano per lo stesso viaggio).
Sulle prenotazioni ho aggiunto 2 campi nullable(quindi opzionali) ovvero note normali per le richieste speciali e note enum per le richieste che potrebbero essere classiche di default.

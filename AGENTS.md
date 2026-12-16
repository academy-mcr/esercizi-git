# Project context
Prima di intervenire sul codice vanno consultati i documenti presenti nella cartella `docs` e bisogna fare affidamento sulle due classi di test CourseServiceTest.java e CourseControllerTest.java.
## Stack tecnologico
Java 21, Spring Boot 3.5.13 con build effettuata tramite Maven e con tipo di archiviazione in memoria H2.

# Code style
Il codice deve rispettare le regole definite in `.editorconfig` e nei profili condivisi impostati tramite intellij.
Va usato l'inglese per tutto il codice, compresi nomi di classi, metodi e variabili.
Per quanto riguarda la formattazione, utilizzare code refactor e ottimizzazione degli import durante e alla fine dello sviluppo di una classe.

# Scope and data
Bisogna mantenere le responsabilità delle componenti del progetto, quindi CourseController si occuperà di gestire gli endpoint, il CourseService si occupa di implementare la parte di logica vera e propria e il mapper si occuperà di mappare Course nel DTO CourseResponse. Course.internalCost va mantenuto strettamente privato, quindi non va mai esposto in CourseResponse, nelle risposte HTTP, nei log.
Non vanno mai inseriti credenziali reali, token, segreti o dati personali reali nel codice sorgente, nei test o in configurazioni.


# Changes and permissions
Qualsiasi modifica che comporti l'aggiunta di nuove dipendenze, modifiche al POM, modifiche alle regole di Git, commit, push o apertura di Pull Request deve essere strettamente approvata dallo sviluppatore.

# Verification
I test esistenti vanno eseguiti prima e dopo la formattazione.
In caso di impossibilità a eseguire i test, va riportato il motivo e la soluzione da adottare per poi essere approvata e applicata.
Nel diff finale vanno riportati tutti i file modificati e le motivazioni per cui sono stati modificati.

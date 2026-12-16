# Course Catalog · Preparare il repository per un nuovo collega

> **Argomenti:** EditorConfig, Code Style e profili di ispezione IntelliJ condivisi, `.gitignore` selettivo, lettura del diff, istruzioni per agenti AI (`AGENTS.md`)
> **Consegna:** `<GIORNO E DATA>` alle `<HH:MM>` (ora di Roma)

---

## Traccia

Domani un nuovo collega entra nel team che gestisce il catalogo dei corsi. Oggi ogni sviluppatore usa impostazioni diverse: quando qualcuno riformatta un file, chi fa la review fatica a separare le modifiche importanti da quelle estetiche. In più il team usa assistenti AI senza aver concordato cosa possono fare.

Devi preparare il repository in modo che chi lo clona riceva **le stesse regole di formattazione, gli stessi controlli di IntelliJ e istruzioni chiare per gli agenti AI**. Dimostri che le regole funzionano applicandole a **un solo file** e valutando una proposta simulata di un agente.

**L'applicazione è già completa:** la ricerca dei corsi per titolo funziona e ci sono dieci test automatici. Non devi scrivere logica Java, nuovi test, API o documentazione tecnica dell'applicazione. Non servono database, server avviati, account AI, hook o template di Pull Request.

### Cosa trovi nel repository

| Elemento | A cosa serve |
|---|---|
| `README.md` | Versioni, build e comandi del progetto |
| `docs/Review.md` | Scheda già predisposta: la compili durante il lavoro sostituendo i campi tra parentesi quadre (puoi rispondere in italiano). La sezione 3 contiene le cinque azioni proposte da un agente immaginario |
| `src/main/java/it/academy/catalog/service/CourseService.java` | Unico file Java che puoi toccare: contiene apposta un import inutilizzato e righe disposte in modo irregolare |
| Dieci test già presenti | Servono solo come controllo prima e dopo la formattazione: devono restare 10 su 10 |

### Le regole del team da tradurre in `.editorconfig`

| Regola | Valore |
|---|---|
| La ricerca delle configurazioni si ferma alla radice del progetto | sì |
| Tutti i file | UTF-8, fine riga LF, riga finale presente, niente spazi a fine riga |
| Indentazione predefinita | 4 spazi, mai il carattere di tabulazione |
| JSON, YAML, YML e Markdown | 2 spazi |
| Script `.cmd` | fine riga CRLF |

### Le impostazioni IntelliJ da condividere

- Schema di formattazione **a livello di progetto**: Java con rientro di 4 spazi e senza tabulazione; soglie per gli import con asterisco (ordinari e statici) portate a 99; supporto EditorConfig attivo.
- Profilo di ispezione **a livello di progetto** chiamato `CourseCatalog`, con il controllo `Unused import` attivo e gravità `Warning`.
- In Git devono finire solo `.idea/codeStyles/` e `.idea/inspectionProfiles/`; il resto di `.idea`, `target/` e i file `.iml` restano esclusi.

### Cosa deve contenere `AGENTS.md`

Un titolo principale e cinque sezioni, con poche frasi precise e **verificabili** ciascuna (no "lavora bene", sì "riepiloga i file modificati e spiega il motivo di ogni modifica"). Non deve duplicare il README.

| Sezione | Cosa deve dire |
|---|---|
| Project context | Documenti e test da consultare prima di intervenire; versioni di Java e Spring Boot, strumento di build e tipo di archiviazione (sono nel README) |
| Code style | Rispetto di `.editorconfig` e dei profili condivisi; lingua dei nomi nel codice; come evitare modifiche di formattazione estranee alla richiesta |
| Scope and data | Il servizio fa la ricerca, il controller riceve i parametri HTTP, il mapper prepara i dati pubblici; i costi interni restano riservati; mai credenziali o dati personali reali negli esempi |
| Changes and permissions | Cosa richiede conferma: nuove dipendenze, POM, regole Git, commit, push, apertura di PR; quali file personali di IntelliJ restano locali |
| Verification | Come si eseguono i test esistenti; cosa riferire se non si possono eseguire; cosa riportare su diff e file modificati |

### Cosa NON fare

- Non modificare codice Java diverso da `CourseService.java`, e in quel file solo formattazione e ottimizzazione degli import (stringhe, condizioni, firme e risultati restano identici).
- Non modificare `.gitattributes`, gli script Maven o il POM.
- Non aggiungere tutta la cartella `.idea` per far comparire i file.
- Non applicare le proposte simulate dell'agente.
- Non fare il merge della Pull Request.

---

## Cosa deve fare

### AI e lavoro a mano

- **L'AI può:** spiegarti le proprietà di EditorConfig, i menu di IntelliJ e la sintassi delle eccezioni in `.gitignore`; rileggere il tuo `AGENTS.md` e segnalarti frasi generiche o non verificabili.
- **L'AI NON può:** scrivere al posto tuo `.editorconfig`, `.gitignore`, `AGENTS.md`, le risposte in `docs/Review.md` o il prompt della sezione 4; decidere per te se accettare o rifiutare le cinque azioni simulate.
- **Scrivi a mano:** tutti i file sopra, le impostazioni IntelliJ e le risposte della scheda. Nei commit fatti a mano scrivi `AI: no`.
- **Test:** non devi scrivere test nuovi. Devi eseguire i dieci test esistenti prima e dopo la formattazione e riportare l'esito reale in `docs/Review.md`.

### Prima di iniziare

Clona il repository, crea il tuo branch (vedi **Consegna**), apri la cartella con `pom.xml` usando JDK 21, attendi l'importazione Maven ed esegui **Maven → Lifecycle → test**: devono passare 10 test su 10. Leggi `README.md` e `docs/Review.md`. Apri `CourseService.java` e osservalo **senza modificarlo** (se l'IDE corregge qualcosa al salvataggio, recupera il testo iniziale dal confronto Git).

### Passi (uno per commit, in quest'ordine)

| Passo | Cosa fai | Cosa deve funzionare / cosa controllare |
|---|---|---|
| **P1** | Crei `.editorconfig` nella radice, accanto a `pom.xml`, con tutte le regole della tabella del team. | Il file si chiama esattamente `.editorconfig` (niente `.txt`). In `docs/Review.md` indichi il rientro di un file Java, quello di un file JSON e il fine riga di uno script `.cmd`, e spieghi quali proprietà restano valide quando una sezione specifica cambia solo il rientro. |
| **P2** | Imposti in IntelliJ lo schema di formattazione di progetto e il profilo di ispezione `CourseCatalog` con i valori indicati. | Lo schema e il profilo sono **di progetto**, non personali, e il profilo `CourseCatalog` è quello selezionato. Aprendo `CourseService.java` compare l'avviso sull'import inutilizzato: lo annoti nella scheda prima di correggere il file. |
| **P3** | Modifichi `.gitignore` perché Git includa `.idea/codeStyles/` e `.idea/inspectionProfiles/` e continui a ignorare il resto. | Nella finestra **Commit**, tra i file non versionati, compaiono lo schema, il profilo e i file che li selezionano (di solito `Project.xml`, `codeStyleConfig.xml` e l'XML del profilo). `workspace.xml`, `target/` e i file `.iml` restano esclusi. |
| **P4** | Su `CourseService.java` esegui **Code → Reformat Code** (solo file corrente) e poi **Code → Optimize Imports**. | Nel diff trascrivi in `docs/Review.md` una riga prima e dopo la formattazione e indichi quale import è stato rimosso. Stringhe, condizioni, firme e risultati non cambiano; rieseguendo i test ottieni ancora 10 su 10 e riporti l'esito reale. |
| **P5** | Scrivi `AGENTS.md` accanto al README con le cinque sezioni richieste. | Ogni istruzione è specifica del catalogo e verificabile da un collega, e il documento non copia il README. |
| **P6** | Nelle sezioni 3 e 4 di `docs/Review.md` valuti le cinque azioni dell'agente simulato, scrivi il prompt di revisione in sola lettura e rispondi alle due domande finali. | Per ogni azione: accetto/rifiuto, sezione di `AGENTS.md` che lo giustifica, effetto o correzione in una frase (se `AGENTS.md` non basta per decidere, lo migliori). Il prompt indica file, regole di riferimento, risultato atteso e operazioni vietate. Rispondi su differenza tra README e `AGENTS.md` e sui limiti delle istruzioni testuali. |

---

## Regole

**Tutta la nomenclatura deve essere in inglese altrimenti il task è fallito.** L'esercizio è **FALLITO** se:

1. anche **un solo requisito** di questa traccia non è rispettato;
2. la nomenclatura è sbagliata o **non in inglese** (file, classi, metodi, variabili, profili, branch, commit, titolo e target della PR). Fanno eccezione solo i nomi già presenti nello starter; le risposte in `docs/Review.md` possono essere in italiano;
3. i passi **non sono svolti tutti e in ordine**, uno per commit;
4. l'AI è usata **fuori dai limiti** indicati sopra o **non è dichiarata** nei commit;
5. la consegna è **in ritardo**. Il ritardo è ammesso **solo in caso di imprevisti**.

---

## Consegna

### Branch

- Branch di partenza: `lab/esercizio-course-catalog-team-setup`
- Il tuo branch: `consegna/esercizio-course-catalog-team-setup-<cognome>` (cognome minuscolo, senza spazi né accenti)

### Commit

Almeno **6 Conventional Commits**, uno per passo, con `(Pn)` nello scope. Esempi:

AI: no | sì (strumento)
Ha proposto: <cosa ha suggerito l'AI, oppure "niente">
Ho fatto io: <cosa hai scritto o deciso tu>
Verifica: <come hai controllato il risultato, es. "test 10/10", "file visibili in Commit">
```

Non committare mai credenziali, `.env`, `target/`, `workspace.xml`, file `.iml` o altre impostazioni personali di `.idea`.

### Pull Request

- Una sola PR dal tuo branch verso `lab/esercizio-course-catalog-team-setup`, assegnata al referente tecnico `<REFERENTE_TECNICO>`. Non fare il merge.
- Titolo: `Share project settings and agent instructions`.
- Descrizione: due righe su come hai testato, per esempio quali test hai eseguito prima e dopo la formattazione e con quale esito.
- In **Files changed** devono esserci solo: `.editorconfig`, `.gitignore`, i file sotto `.idea/codeStyles/` e `.idea/inspectionProfiles/`, `CourseService.java`, `AGENTS.md` e `docs/Review.md`. Se manca qualcosa, correggi sullo stesso branch e aggiorna la stessa PR.

---

## Se sei bloccato

Contatta **subito** il referente tecnico, **entro 15-20 minuti** dal blocco. Scuse come "non volevo disturbare" non sono ammesse.

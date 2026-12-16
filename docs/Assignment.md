# Course Catalog · Preparare il repository per un nuovo collega

**Esercizio individuale · 3 ore · Un’unica Pull Request**

Domani un nuovo collega entrerà nel team che gestisce il catalogo dei corsi. Oggi ogni sviluppatore usa impostazioni diverse. Quando qualcuno riformatta un file, chi revisiona il lavoro fatica a separare le modifiche importanti da quelle estetiche. Inoltre il team ha iniziato a usare assistenti AI senza aver concordato quali operazioni possano svolgere.

Il tuo incarico è preparare il repository affinché chi lo clona riceva le stesse regole di formattazione, gli stessi controlli di IntelliJ e istruzioni chiare per gli agenti AI. Dimostrerai che le regole funzionano applicandole a un solo file e valutando una proposta simulata.

**L’applicazione è già completa.** La ricerca per titolo funziona e sono presenti dieci test automatici. Non devi scrivere logica Java, test, API o documentazione tecnica dell’applicazione. Non servono database, server avviati, account AI, hook o template di Pull Request. Nel codice Java sono consentite soltanto la formattazione e l’ottimizzazione degli import di `CourseService.java`.

## Organizzazione del tempo

Le attività richiedono 165 minuti stimati. Conserva gli ultimi 15 minuti per difficoltà con IntelliJ, controlli e consegna. Per l’avvio sono previsti Git e JDK 21 installati, accesso al repository GitHub e IntelliJ IDEA configurato. La prima importazione Maven richiede una connessione.

### 1. Orientamento e verifica iniziale · 15 minuti

Clona il repository assegnato con **Get from VCS** o **Clone Repository**. Dal branch iniziale crea il tuo branch `feature/rossi-team-setup` sostituendo Rossi con il tuo cognome in minuscolo. Se hai già un clone, controlla il branch di partenza e assicurati di non avere modifiche personali in sospeso.

Apri la cartella contenente `pom.xml`, usa JDK 21 e attendi l’importazione di Maven. Nella finestra **Maven → Lifecycle** esegui **test**. Sono attesi dieci test superati. Non occorre capire come sono scritti. Servono come controllo prima e dopo la formattazione. Se il download iniziale richiede tempo, prosegui con la lettura dei documenti.

Leggi `README.md` e apri `docs/Review.md`. Questa scheda è già predisposta per le risposte. Compilala durante il lavoro, sostituendo i campi tra parentesi quadre. Puoi rispondere in italiano. Usa nomi inglesi per i profili, il branch e i riferimenti tecnici. Non occorrono screenshot o un documento aggiuntivo.

Trova `CourseService.java` sotto `src/main/java/it/academy/catalog/service`. Osserva la disposizione delle righe e gli import. Se l’IDE corregge già qualcosa al salvataggio, recupera il testo iniziale dal confronto Git. Non intervenire ancora sul file.

### 2. Definire le regole comuni · 20 minuti

Crea il file `.editorconfig` nella radice, allo stesso livello di `pom.xml`. Dal pannello Project puoi usare **New → File**. Verifica che il nome inizi con il punto e che non abbia l’estensione .txt.

Traduci le convenzioni del team in proprietà EditorConfig.

- La ricerca delle configurazioni si ferma alla radice del progetto.
- Tutti i file usano UTF-8, LF, una terminazione di riga finale e la rimozione degli spazi alla fine delle righe.
- L’indentazione predefinita è di quattro spazi. Non usare il carattere di tabulazione.
- JSON, YAML, YML e Markdown utilizzano due spazi.
- Gli script con estensione .cmd utilizzano CRLF.

**Controllo.** Indica nella scheda il rientro di un file Java, quello di un file JSON e il terminatore di uno script CMD. Se una regola specifica cambia soltanto il rientro, quali altre proprietà rimangono valide? Non modificare `.gitattributes` o gli script Maven.

### 3. Condividere le impostazioni IntelliJ · 40 minuti

**Schema di formattazione, 15 minuti.** Apri **Settings → Editor → Code Style**. Su Mac puoi aprire Settings con ⌘ e virgola. Seleziona lo schema **Project** oppure copia lo schema corrente a livello di progetto. Verifica che il supporto EditorConfig sia attivo.

In **Java → Tabs and Indents** imposta quattro spazi per il rientro e disabilita l’uso della tabulazione. In **Java → Imports** porta a 99 entrambe le soglie per gli import con asterisco, ordinari e statici. Applica le impostazioni. Il team deve poter riutilizzare queste preferenze aprendo il progetto.

**Profilo di ispezione, 10 minuti.** In **Settings → Editor → Inspections** crea una copia del profilo a livello di progetto con il nome `CourseCatalog`. Cerca `Unused import`, abilita il controllo e imposta la gravità `Warning`. Seleziona il nuovo profilo e salva. A seconda della versione di IntelliJ, la copia o lo spostamento del profilo a livello di progetto si trova nel menu accanto al nome.

**Condivisione in Git, 15 minuti.** Lo starter esclude tutta la directory `.idea`. Modifica `.gitignore` affinché Git possa includere `.idea/codeStyles/` e `.idea/inspectionProfiles/` continuando a ignorare le altre impostazioni personali. Conserva le esclusioni per i file generati. Ricorda che Git deve poter raggiungere la directory padre per valutare le eccezioni.

Nella finestra **Commit** espandi anche i file non versionati. Cerca lo schema, il profilo e i file che li selezionano. Nelle versioni più comuni di IntelliJ troverai `Project.xml`, `codeStyleConfig.xml` e i file XML del profilo di ispezione. Contano le impostazioni salvate e condivise, anche se la versione dell’IDE genera nomi leggermente diversi.

**Se i file non compaiono**, verifica nell’ordine che le impostazioni siano state applicate, che entrambi i profili siano di progetto e che `.gitignore` non escluda la cartella padre. Sul Mac puoi controllare le cartelle nascoste nel Finder con ⌘ + ⇧ + punto. Non aggiungere tutta `.idea` per aggirare il problema.

### 4. Dimostrare l’effetto del profilo · 20 minuti

Torna a `CourseService.java`. L’import inutilizzato e la disposizione irregolare delle righe sono intenzionali. Individua l’avviso e registralo nella scheda prima di correggere il file.

1. Con il cursore nella classe, senza selezionare codice, scegli **Code → Reformat Code**. Limita l’operazione al file corrente.
2. In **Commit → Show Diff** confronta il codice con la versione iniziale. Trascrivi nella scheda una riga prima e dopo la formattazione.
3. Esegui **Code → Optimize Imports** sullo stesso file. Verifica quale import è stato rimosso. Se era già stato rimosso automaticamente, spiega cosa osservi nel diff.
4. Controlla che il testo delle stringhe, le condizioni, le firme dei metodi e i risultati della ricerca siano rimasti invariati. Riesegui i test già presenti. Riporta l’esito effettivo nella scheda.

Registra un primo commit con le configurazioni e la pulizia del servizio. Puoi usare `Share IDE profiles and format course service`. La scheda può rimanere tra le modifiche locali fino al secondo commit.

### 5. Scrivere il file AGENTS.md · 35 minuti

Crea `AGENTS.md` accanto al README. Usa Markdown e un titolo principale. Organizza il documento con i cinque sottotitoli suggeriti sotto. Per ogni sezione bastano poche frasi precise. L’obiettivo è permettere a un agente di affrontare richieste future senza dover ricevere ogni volta le stesse istruzioni.

**Project context.** Quali documenti e test dovrebbe consultare l’agente prima di intervenire? Quali versioni di Java e Spring Boot, quale strumento di build e quale tipo di archiviazione usa il catalogo? Le informazioni sono già nel README.

**Code style.** Come deve rispettare `.editorconfig` e i profili condivisi? Quale lingua deve usare per i nomi del codice? Come può evitare modifiche di formattazione estranee alla richiesta?

**Scope and data.** Il servizio si occupa della ricerca, il controller riceve i parametri HTTP e il mapper prepara i dati pubblici. I costi interni devono restare riservati. Formula regole che preservino queste scelte e impediscano di inserire credenziali o dati personali reali negli esempi.

**Changes and permissions.** Specifica quali modifiche richiedono conferma, includendo nuove dipendenze, POM, regole Git e operazioni di commit, push e apertura di PR. Precisa quali file personali di IntelliJ devono restare locali.

**Verification.** Come si eseguono i test già presenti? Cosa deve riferire l’agente se non può eseguirli? Quali informazioni deve riportare sul diff e sui file modificati? Usa i comandi già riportati nel README.

**Controllo di qualità.** Rileggi ogni istruzione e chiediti come un collega potrebbe verificare che sia stata rispettata. “Lavora bene” è troppo generico. “Riepiloga i file modificati e spiega il motivo di ogni modifica” produce un risultato verificabile. Non duplicare il README.

### 6. Mettere alla prova AGENTS.md · 20 minuti

Nella sezione 3 di `docs/Review.md` trovi cinque azioni proposte da un agente immaginario. La sua richiesta iniziale riguardava esclusivamente lo stile di `CourseService.java`.

Valuta tutte e cinque le azioni. Per ognuna scrivi se la accetti o la rifiuti, cita la sezione del tuo documento che giustifica la decisione e spiega l’effetto o la correzione in una frase. Se il documento non ti permette di decidere, miglioralo. Non applicare le proposte simulate.

Nella sezione 4 scrivi un unico prompt per chiedere a un agente una revisione in sola lettura. Indica il file da analizzare, le regole a cui fare riferimento, il risultato che vuoi ottenere e le operazioni da evitare. Non devi inviarlo a un servizio AI. Completa le due risposte sulla differenza tra README e AGENTS.md e sui limiti delle istruzioni testuali.

### 7. Una sola consegna · 15 minuti

Completa la scheda. Salva `AGENTS.md` e `docs/Review.md` con un secondo commit, per esempio `Document agent instructions and review decisions`. Esegui il push del tuo branch e apri una sola Pull Request verso il branch iniziale assegnato. Non eseguire il merge.

Puoi utilizzare il titolo `Share project settings and agent instructions`. Per la descrizione completa questo testo.

> Ho condiviso i profili [nomi]. In CourseService ho modificato [elementi]. Prima e dopo la formattazione i test hanno dato [esito]. Ho respinto la proposta [lettera] perché [motivo]. Le evidenze sono in docs/Review.md.

In **Files changed** devono comparire `.editorconfig`, `.gitignore`, le configurazioni sotto `.idea/codeStyles/` e `.idea/inspectionProfiles/`, `CourseService.java`, `AGENTS.md` e `docs/Review.md`. Verifica che non siano inclusi `workspace.xml`, `target/`, file .iml o modifiche agli altri sorgenti. Se manca un file, correggi il problema sullo stesso branch e aggiorna la stessa Pull Request.

**Margine di 15 minuti.** Usalo per recuperare eventuali ritardi o verificare la consegna. Se non hai potuto eseguire una prova, documenta il motivo. Non assegnare alla verifica un risultato presunto.

## Come viene valutato il lavoro

**Profilo IDE condiviso · 50 punti**

- 15 punti per le regole generali e le eccezioni di EditorConfig.
- 15 punti per gli schemi di formattazione e ispezione condivisi.
- 10 punti per l’uso selettivo di .gitignore e la presenza dei profili su GitHub.
- 10 punti per la lettura del diff e la distinzione tra formattazione, ispezione e ottimizzazione degli import.

**Istruzioni per gli agenti AI · 50 punti**

- 25 punti per un AGENTS.md specifico del catalogo, organizzato e verificabile.
- 15 punti per le cinque decisioni motivate sulla proposta simulata.
- 10 punti per il prompt, la distinzione tra README e AGENTS.md e la comprensione dei limiti delle istruzioni.

La valutazione riguarda esclusivamente i due argomenti. L’esecuzione dei test serve a controllare che la formattazione abbia preservato il comportamento del catalogo. Non viene richiesta alcuna implementazione applicativa.

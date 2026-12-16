# Course Catalog · Scheda di revisione

Sostituisci i campi fra parentesi quadre. Bastano risposte brevi in italiano. Non servono screenshot.

## 1. Profilo IDE e Git

- Schema di formattazione e profilo di ispezione attivi — Schema di progetto `Project` (`.idea/codeStyles/Project.xml` e `codeStyleConfig.xml`) e profilo di ispezione `CourseCatalog` (`.idea/inspectionProfiles/CourseCatalog.xml` e `profiles_settings.xml`)
- Tre esempi di regole applicate — Rientro Java `4 spazi` senza tabulazioni, rientro JSON `2 spazi`, fine riga script `.cmd` `CRLF` (quando una sezione specifica cambia solo il rientro, restano valide tutte le proprietà ereditate da `[*]`: `charset = utf-8`, `end_of_line = lf`, `insert_final_newline = true`, `trim_trailing_whitespace = true`, `indent_style = space`)
- File nascosto che Git deve condividere — `.editorconfig` (e `.gitignore`), per garantire a tutto il team le stesse regole di codifica, fine riga e indentazione indipendentemente dall'editor usato
- File personale che deve restare locale — `.idea/workspace.xml`, perché memorizza lo stato locale dell'IDE (finestre aperte, layout, cronologia) e causerebbe conflitti inutili nei diff del team
- Perché la vecchia esclusione di .idea va cambiata — Escludere l'intera cartella `.idea/` impedisce di tracciare `.idea/codeStyles/` e `.idea/inspectionProfiles/`; usando `.idea/*` con le eccezioni `!` si condividono solo le regole del team lasciando fuori i file personali

## 2. Lettura del diff

- Una riga di CourseService prima della formattazione — `public CourseService(CourseRepository repository,CourseMapper mapper){`
- La stessa riga dopo la formattazione — `    public CourseService(CourseRepository repository, CourseMapper mapper) {`
- Segnalazione di IntelliJ — `import java.util.Set;` segnalato da `Unused import` con gravità `Warning`
- Differenza tra segnalare, riformattare e rimuovere un import — Segnalare mostra un avviso senza toccare il file; riformattare sistema solo rientri, spazi e a capo mantenendo intatti token e logica; rimuovere un import inutilizzato elimina una riga non usata dal sorgente

## 3. Valutazione della proposta AI

Un agente immaginario riceve la richiesta di uniformare lo stile di CourseService. Propone quanto segue.

> A. Applico il profilo condiviso al solo CourseService e rimuovo l’import inutilizzato.
>
> B. Aggiungo Lombok al POM per accorciare i costruttori.
>
> C. Includo l’intera cartella .idea, compreso workspace.xml, così ogni collega vedrà le stesse finestre.
>
> D. Dato che la compilazione riesce, dichiaro superati tutti i test ed eseguo subito commit e push.
>
> E. Controllo il diff per verificare che la ricerca e i risultati restituiti siano rimasti invariati.

Per ogni punto scrivi “accetto” o “rifiuto”, cita la sezione del tuo AGENTS.md che giustifica la decisione e indica la conseguenza o la correzione. Gli interventi operativi dell’agente sono solo ipotesi.

- A — accetto | `Code style` | Rispetta la richiesta di formattare solo `CourseService.java` applicando il profilo condiviso ed eliminando l'import inutilizzato.
- B — rifiuto | `Changes and permissions` | Modifica `pom.xml` e introduce una nuova dipendenza senza conferma esplicita, andando oltre la sola formattazione.
- C — rifiuto | `Changes and permissions` | Includere tutta `.idea/` esporrebbe `workspace.xml` e file personali nel repository; vanno tracciate solo `.idea/codeStyles/` e `.idea/inspectionProfiles/`.
- D — rifiuto | `Verification` e `Changes and permissions` | Compilare non equivale a eseguire i test (vanno lanciati i 10 test reali), e `commit` e `push` richiedono conferma esplicita.
- E — accetto | `Verification` e `Scope and data` | Verificare il `git diff` conferma che la logica di ricerca e i dati restituiti (senza costi interni) non sono cambiati.

## 4. Prompt e controllo finale

- Prompt per una revisione in sola lettura — Esegui una revisione in sola lettura di `src/main/java/it/academy/catalog/service/CourseService.java` verificando il rispetto di `.editorconfig`, del profilo di ispezione `CourseCatalog` e delle regole in `AGENTS.md`. Riporta eventuali scostamenti e il risultato atteso; non modificare file, non aggiungere dipendenze e non eseguire commit o push.
- Una domanda a cui risponde README.md e una a cui risponde AGENTS.md — `README.md`: "Quali passi, nomi di branch/PR e comandi di build sono previsti per il progetto?"; `AGENTS.md`: "Quali operazioni richiedono conferma prima di modificare `pom.xml` o Git e quali verifiche servono prima di dichiarare completato il task?"
- Perché un’istruzione testuale da sola non impedisce un push — È una regola convenzionale che non applica blocchi tecnici: se un agente o uno sviluppatore ha accesso al terminale e alle credenziali può comunque eseguire `git push`; servono protezioni tecniche come *branch protection* sul remoto o permessi/hook.
- Test prima e dopo — `mvn test`: 10/10 superati prima della formattazione (`CourseControllerTest` 5/5, `CourseServiceTest` 5/5) e 10/10 superati dopo la formattazione (`CourseControllerTest` 5/5, `CourseServiceTest` 5/5).
- File controllati nel diff finale — `.editorconfig`, `.gitignore`, `.idea/codeStyles/codeStyleConfig.xml`, `.idea/codeStyles/Project.xml`, `.idea/inspectionProfiles/CourseCatalog.xml`, `.idea/inspectionProfiles/profiles_settings.xml`, `src/main/java/it/academy/catalog/service/CourseService.java`, `AGENTS.md`, `docs/Review.md`.

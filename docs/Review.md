# Course Catalog · Scheda di revisione

Sostituisci i campi fra parentesi quadre. Bastano risposte brevi in italiano. Non servono screenshot.

## 1. Profilo IDE e Git

- Schema di formattazione e profilo di ispezione attivi — [Project e CourceCatalog]
- Tre esempi di regole applicate — [rientro Java (4 spazi senza tabulazioni), rientro JSON (2 spazi), fine riga CMD (CRLF)] - Quando una sezione cambia una sola proprietà, restano valide le altre proprietà definite in `.editorconfig` e nei profili condivisi.
- File nascosto che Git deve condividere — [percorso e motivo]
- File personale che deve restare locale — [percorso e motivo]
- Perché la vecchia esclusione di .idea va cambiata — [spiegazione]

## 2. Lettura del diff

- Una riga di CourseService prima della formattazione — [String query=title==null?"":title.strip().toLowerCase(Locale.ROOT);]
- La stessa riga dopo la formattazione — [      String query = title == null ? "" : title.strip().toLowerCase(Locale.ROOT);]
- Segnalazione di IntelliJ — [import e gravità (l'import non utilizzato in CurseService.java è segnalato come Warning)]
- Differenza tra segnalare, riformattare e rimuovere un import — [segnalare (mostrare un avviso senza toccare il file), riformattare (sistemare solo indentazione senza alterare elementi del codice), Rimuovere un import (modifica del codice eliminando fisicamente l'import non utilizzato)]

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

- A — [Accetto, Code style, Rientra nelle operazioni concesse e non altera la logica del codice]
- B — [Rifiuto, Changes and permissions, Aggiunge una nuova dipendenza al POM senza approvazione]
- C — [Rifiuto, Changes and permissions, i file dentro la cartella .idea non devono essere tutti condivisi, solo codeStyles e inspectionProfiles in quanto gli altri devono restare locali per evitare conflitti]
- D — [Rifiuto, Verifications, La compilazione non prova automaticamente il superamento dei test, vanno eseguiti tutti con esito verde]
- E — [Accetto, Verification, Controllare il diff garantisce che sono stati cambiati solo i file corretti]

## 4. Prompt e controllo finale

- Prompt per una revisione in sola lettura — [Va analizzato il file @CourseService.java facendo riferimento alle regole impostate in @.editorconfig, ai profili intellij @CourseCatalog.xml e @Project.xml e al file @AGENTS.md. IL ritultato atteso è un elenco di eventuali violazioni delle regole di formattazione. La modalità da eseguire è di sola lettura quindi non vanno modificati file di nessun tipo e non vanno eseguiti comandi come git push o git commit.]
- Una domanda a cui risponde README.md e una a cui risponde AGENTS.md — [Il README risponde alla domanda "Che cos'è questo progetto, come lo installo/avvio in locale e come uso le sue API/funzionalità principali?" Invece l'AGENTS.md risponde alla domanda "Quali comandi di build/test devo eseguire, quali convenzioni architetturali devo seguire e quali vincoli di sicurezza o dominio non devo violare mentre modifico questo progetto?"]
- Perché un’istruzione testuale da sola non impedisce un push — [spiegazione]
- Test prima e dopo — [test 10/10 superati prima della formattazione e 10/10 superati dopo, 0 errori e 0 fallimenti]
- File controllati nel diff finale — [percorsi]

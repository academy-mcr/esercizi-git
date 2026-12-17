# Rapporto di rilascio 1.1

Nome e cognome: Mattia Mercolino

Compila questo file fuori da catalogo. Per ogni prova incolla solo le righe pertinenti, senza percorsi personali.

## 0. Analisi del lavoro ricevuto

> Nota: il repository locale `catalogo` non era incluso nel materiale. Su indicazione del referente tecnico l'ho creato in locale: commit iniziale su `main` con tag `base` (catalogo senza le tre richieste del cliente) e quattro commit provvisori su `feature/catalogo` che portano ai file finali forniti nella repo del laboratorio.

Su `feature/catalogo` ci sono quattro commit provvisori successivi a `base`. Li ho esaminati con `git log --oneline base..feature/catalogo`, `git show <hash>` per ciascun commit e `git diff base feature/catalogo` per il risultato complessivo, senza modificare nulla.

| # | Hash | Messaggio originale | File | Contributo |
|---|---|---|---|---|
| 1 | `4e8baad` | added new course | `CourseController.java` | Aggiunge il corso *Git Stretch* all'elenco restituito da `/api/courses`, ma con durata **2 ore** (valore errato). |
| 2 | `b8bf04f` | edited title | `index.html` | Cambia il titolo della pagina (`<h1>`) da «Catalogo corsi» a «Corsi in programma». |
| 3 | `b6783e0` | edited link text | `index.html` | Cambia solo il testo del collegamento ai dati JSON da «Dati JSON» a «Apri i dati JSON →»; la destinazione `href="/api/courses"` resta invariata. |
| 4 | `f7f5eb0` | edited git stretch course | `CourseController.java` | Corregge la durata di *Git Stretch* da 2 a **3 ore**. |

Diff complessivo `base..feature/catalogo`: 2 file modificati (`CourseController.java`, `index.html`), 3 righe cambiate in tutto, una per ciascun requisito del cliente.

**Modifiche che riguardano lo stesso requisito.** I commit 1 e 4 riguardano entrambi il requisito «corso Git Stretch di tre ore»: il primo introduce il corso con una durata sbagliata, il quarto la corregge. Lo stato intermedio (2 ore) non è mai stato richiesto dal cliente: un collega che revisiona la cronologia vedrebbe prima un valore errato e solo tre commit dopo la correzione, dovendo ricostruire da solo che i due commit vanno letti insieme. Ha più senso che questo requisito sia un unico commit in cui il corso compare già con la durata corretta.

**Modifiche che meritano una revisione separata.** I commit 2 e 3 toccano lo stesso file (`index.html`) ma soddisfano due requisiti diversi: il titolo della pagina e il testo del collegamento. Tenendoli separati il revisore può verificare ciascuna richiesta del cliente da sola (in particolare, nel commit del link, che la destinazione non cambi) e, se una delle due venisse rifiutata, annullarla senza toccare l'altra.

**Messaggi originali.** I messaggi provvisori sono generici («edited title», «edited link text», «edited git stretch course»): non dicono quale valore è cambiato né perché, quindi per capire la modifica bisogna aprire i file. Il messaggio del commit 4 non fa capire che si tratta della correzione di un errore introdotto nel commit 1.

## 1. Revisione

Quali due commit hai unito e perché? Come sono cambiati i messaggi e gli identificativi?

Ho eseguito `git rebase -i base` su `feature/catalogo` con questa lista:

```
reword 4e8baad added new course
fixup f7f5eb0 edited git stretch course
reword b8bf04f edited title
reword b6783e0 edited link text
```

**Commit uniti.** Ho unito `4e8baad` (added new course) e `f7f5eb0` (edited git stretch course): riguardano lo stesso requisito, il corso Git Stretch di tre ore. Spostando la correzione subito sotto il commit che aggiunge il corso e usando `fixup`, il corso compare già con la durata corretta in un unico commit e lo stato intermedio errato (2 ore) sparisce dalla cronologia. I commit del titolo e del link sono rimasti separati perché rispondono a due richieste diverse del cliente.

**Messaggi.** Tutti e quattro i messaggi originali sono stati sostituiti: quello di `f7f5eb0` è stato scartato dal `fixup`; gli altri tre sono stati riscritti con `reword` in messaggi in inglese che descrivono la modifica senza dover aprire i file.

**Identificativi.** Tutti e tre i commit finali hanno hash nuovi, anche quelli del titolo e del link il cui diff è identico all'originale: l'hash dipende anche dal messaggio e dal commit genitore, che sono cambiati. I commit originali non sono stati cancellati: non sono più raggiungibili da `feature/catalogo`, ma restano nel reflog (vedi Recupero).

Incolla il Log finale di feature/catalogo con gli hash brevi.

```
$ git log --oneline base..feature/catalogo
58b4034 feat: clarify JSON data link text without changing its target
252a9f2 feat: change page heading to Corsi in programma
61e37ef feat: add Git Stretch course with 3-hour duration
```

| Ordine | Hash | Messaggio | Modifica |
|---|---|---|---|
| 1 | `61e37ef` | feat: add Git Stretch course with 3-hour duration | `CourseController.java`: aggiunge Git Stretch con 3 ore |
| 2 | `252a9f2` | feat: change page heading to Corsi in programma | `index.html`: cambia solo l'`<h1>` |
| 3 | `58b4034` | feat: clarify JSON data link text without changing its target | `index.html`: cambia solo il testo del link, `href="/api/courses"` invariato |

**Verifiche.** `git log --oneline base..feature/catalogo` mostra esattamente 3 commit; `git diff f7f5eb0 feature/catalogo` non produce output, quindi il contenuto finale è identico a quello dei quattro commit originali; `main` e `base` puntano ancora a `b32d8ce`.

## 2. Recupero

Incolla dal reflog la riga del rebase e quella della posizione originale. Spiega come hai scelto l’hash di recupero.

Quanti commit ci sono sopra base nei due branch? Riporta il risultato del confronto dei file. Un collega che clona il repository vedrebbe il tuo reflog? Perché?

## 3. Rilascio

Incolla il grafo dei due percorsi e l’esito del confronto dei tag. Descrivi le tre integrazioni sul trunk e le differenze rispetto alla base. Quali commit di merge riconosci? Quale branch hai usato per il collaudo?

## 4. Decisione tecnica

Proponi una strategia per un cliente con tre settimane di collaudo e sviluppo parallelo. Poi considera un servizio con rilasci quotidiani e test rapidi. Motiva ciascuna scelta con un vantaggio e un rischio. Come terresti disattivata una funzione ancora incompleta sul trunk?

## 5. Consegna

Riporta l’esito di git status e della verifica del bundle. Indica eventuali difficoltà e come le hai risolte.

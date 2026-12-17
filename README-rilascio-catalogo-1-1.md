# Il rilascio del catalogo 1.1

> **Argomenti:** lettura della cronologia Git, rebase interattivo, reflog e recupero di commit, strategie di rilascio GitFlow e trunk-based, tag, bundle Git
> **Consegna:** `<GIORNO E DATA>` alle `<HH:MM>` (ora di Roma)

---

## Traccia

Il team Academy ti affida la preparazione della versione 1.1 del catalogo. Il cliente ha chiesto tre modifiche: il corso *Git Stretch* con la durata corretta di tre ore, il titolo «Corsi in programma» e un testo più chiaro per il collegamento ai dati JSON.

Un collega ha già realizzato queste modifiche e ha lasciato **quattro commit provvisori** sul branch `feature/catalogo`. L'applicazione soddisfa già i requisiti. Il tuo compito è **rendere la cronologia comprensibile a chi dovrà revisionarla** e **confrontare due strategie di rilascio** (GitFlow e trunk-based) per aiutare il team a scegliere quella più adatta.

**Mantieni invariato il contenuto finale dell'applicazione.** Non devi scrivere o modificare codice, configurare o avviare Spring Boot.

### Dove lavori

Lavori in due posti separati, che non vanno mescolati.

| Dove | Cosa contiene |
|---|---|
| Repository locale `catalogo` (fornito con il materiale dell'esercizio, non è su GitHub) | Tutto il lavoro sulla cronologia: rebase, recupero, scenari GitFlow e trunk-based. **Qui non fai i commit dei passi P1–P6** e non cambi i messaggi dei commit provvisori. |
| Branch di consegna `consegna/esercizio-rilascio-catalogo-1-1-<cognome>` nella repo del laboratorio | I file da consegnare: `Risposte.md` e `Consegna.bundle`. **Qui fai i commit dei passi P1–P6** (vedi **Consegna**). |

### Cosa trovi nel repository `catalogo`

| Elemento | A cosa serve |
|---|---|
| `main` e tag `base` | Versione di partenza del catalogo. Devono **rimanere invariati**. |
| `feature/catalogo` | Branch con i quattro commit provvisori del collega, successivi a `base`. |
| `Risposte.md` (modello fornito) | Rapporto da compilare durante il lavoro. Puoi rispondere in italiano e ampliare le sezioni del modello. Lo copi nel branch di consegna. |

### Cosa deve contenere la cronologia finale di `catalogo`

| Riferimento | Risultato richiesto |
|---|---|
| `main`, `base` | Invariati rispetto all'inizio. |
| `feature/catalogo` | Dopo il rebase interattivo contiene **esattamente tre commit successivi a `base`**, in quest'ordine: (1) il corso Git Stretch compare già con la durata corretta di tre ore; (2) cambia soltanto il titolo della pagina; (3) cambia soltanto il testo del collegamento ai dati JSON, la destinazione resta invariata. |
| `recupero` | Punta alla cronologia **precedente al rebase**, recuperata tramite il reflog: il revisore deve ritrovare **tutti e quattro i commit originali** con i rispettivi identificativi e messaggi. |
| `gitflow/develop` | Contiene l'integrazione della funzionalità revisionata, con un proprio **commit di merge**. |
| `gitflow/release-1.1` | Branch dedicato al collaudo della versione 1.1. Il collaudo non richiede correzioni. |
| `gitflow/main` | Contiene il rilascio della versione collaudata, con un proprio **commit di merge**. |
| Tag `gitflow-v1.1` | Identifica la versione rilasciata con GitFlow. |
| `trunk/main` | Mostra i tre commit revisionati **in sequenza, senza commit di merge**. |
| Tag `trunk-v1.1` | Identifica la versione completa con trunk-based. |

Entrambi gli scenari partono da `base`, usano la funzionalità revisionata e soddisfano gli stessi requisiti del cliente. Tutti i branch e i tag restano disponibili per la valutazione. Alla fine il repository `catalogo` deve essere **privo di modifiche in sospeso**.

### Cosa deve contenere `Risposte.md`

| Parte | Cosa scrivi |
|---|---|
| Dati | Nome e cognome. |
| Analisi | Il contributo di ciascuno dei quattro commit originali; quali modifiche riguardano lo stesso requisito e quali meritano una revisione separata, motivando dal punto di vista di un collega che dovrà capire che cosa è cambiato. |
| Rebase | Identificativi e messaggi dei tre commit finali; quale effetto ha avuto la riorganizzazione sui messaggi originali. |
| Recupero | Le voci del reflog che giustificano la scelta del punto di recupero; confronto tra numero di commit e contenuto finale dei file in `feature/catalogo` e `recupero`; quali informazioni del tuo reflog sarebbero disponibili a un collega che clonasse il repository. |
| GitFlow | Dove proseguirebbe lo sviluppo e come eviteresti di perdere eventuali correzioni emerse durante il collaudo. |
| Trunk-based | Che cosa troverebbe un revisore dopo ciascuna integrazione; come il team potrebbe mantenere disattivata una funzionalità ancora incompleta. |
| Confronto | Il grafo dei due percorsi; l'esito del confronto tra i file dei due rilasci; quali file sono cambiati rispetto alla versione di partenza. |
| Raccomandazione | Quale strategia consiglieresti a un cliente che richiede tre settimane di collaudo mentre prosegue lo sviluppo, e quale per un servizio con rilasci quotidiani e test automatici rapidi; per ciascuna scelta un vantaggio e un rischio concreto. |
| Verifica finale | L'esito della verifica del bundle e gli eventuali requisiti rimasti incompleti. |

### Cosa NON fare

- Non modificare il contenuto dei file dell'applicazione: cambia solo la cronologia.
- Non spostare `main` o il tag `base`.
- Non riscrivere o cancellare la cronologia di `recupero` dopo averla recuperata.
- Non fare i commit dei passi P1–P6 dentro `catalogo` e non aggiungere `Risposte.md` o `Consegna.bundle` a `catalogo`.
- Non consegnare un archivio ZIP: la consegna è la Pull Request.
- Non fare il merge della Pull Request.

---

## Cosa deve fare

### AI e lavoro a mano

- **L'AI può:** spiegarti come funzionano il rebase interattivo, il reflog, i merge e i tag; chiarirti le differenze tra GitFlow e trunk-based in generale; rileggere le tue risposte e segnalarti parti mancanti o poco motivate.
- **L'AI NON può:** eseguire al posto tuo i comandi Git; scegliere per te quali commit unire nel rebase o quale punto del reflog recuperare; scrivere le risposte in `Risposte.md` o la raccomandazione finale.
- **Scrivi e fai a mano:** tutti i comandi Git in `catalogo`, i messaggi dei nuovi commit, le risposte del rapporto e la creazione del bundle. Nei commit fatti a mano scrivi `AI: no`.
- **Verifica:** non devi scrivere test. Per ogni passo controlli la cronologia (numero di commit, branch, tag) e i diff tra i riferimenti, e alla fine verifichi il bundle con `git bundle verify`.

### Prima di iniziare

Apri il repository locale `catalogo` e controlla che non ci siano modifiche in sospeso. Guarda la cronologia di `main`, `base` e `feature/catalogo` **senza modificarla** e apri il modello `Risposte.md`. Poi clona la repo del laboratorio, crea il tuo branch di consegna (vedi **Consegna**) e copia lì il modello `Risposte.md`.

### Passi (uno per commit, in quest'ordine)

| Passo | Cosa fai | Cosa deve funzionare / cosa controllare |
|---|---|---|
| **P1** | Esamini i quattro commit provvisori di `feature/catalogo` e il loro diff rispetto a `base`, senza modificare nulla. In `Risposte.md` descrivi il contributo di ciascuno e quali modifiche riguardano lo stesso requisito. | `catalogo` è ancora identico all'inizio. Nel commit del branch di consegna c'è solo la parte di analisi di `Risposte.md`. |
| **P2** | Fai il rebase interattivo di `feature/catalogo` e scegli per ogni commit un messaggio **in inglese** che permetta di capire la modifica senza aprire i file. Riporti nel rapporto identificativi e messaggi finali e l'effetto sui messaggi originali. | Dopo `base` ci sono esattamente tre commit, nell'ordine richiesto dalla tabella, e il contenuto finale è uguale a quello dei quattro commit originali. `main` e `base` sono invariati. |
| **P3** | Tramite il reflog recuperi la cronologia precedente al rebase e la rendi disponibile sul branch `recupero`. Completi nel rapporto la parte sul recupero. | `recupero` mostra i quattro commit originali con gli stessi identificativi e messaggi; `feature/catalogo` conserva i tre commit revisionati. |
| **P4** | Realizzi lo scenario GitFlow partendo da `base`: integrazione in `gitflow/develop`, collaudo su `gitflow/release-1.1`, rilascio su `gitflow/main`, tag `gitflow-v1.1`. Scrivi nel rapporto le risposte sullo scenario GitFlow. | Si riconoscono due momenti distinti, ciascuno con un proprio commit di merge. I file del rilascio sono uguali a quelli della funzionalità revisionata. |
| **P5** | Realizzi lo scenario trunk-based portando i tre commit revisionati, uno alla volta, su `trunk/main` e aggiungi il tag `trunk-v1.1`. Scrivi nel rapporto le risposte sullo scenario trunk-based. | `trunk/main` mostra i tre commit in sequenza senza commit di merge. Il tag punta alla versione completa. |
| **P6** | Completi confronto e raccomandazione in `Risposte.md`, crei `Consegna.bundle` con tutta la cronologia, tutti i branch locali e tutti i tag, e lo verifichi. | `git bundle verify` ha esito positivo; `catalogo` non ha modifiche in sospeso; nel branch di consegna ci sono `Risposte.md` completo e `Consegna.bundle`. |

---

## Regole

**Tutta la nomenclatura deve essere in inglese altrimenti il task è fallito.** L'esercizio è **FALLITO** se:

1. anche **un solo requisito** di questa traccia non è rispettato;
2. la nomenclatura è sbagliata o **non in inglese** (branch e tag che crei, messaggi dei nuovi commit in `catalogo` e nel branch di consegna, titolo e target della PR). Fanno eccezione solo i nomi richiesti dalla traccia (`catalogo`, `recupero`, `Risposte.md`, `Consegna.bundle`) e i messaggi dei quattro commit provvisori originali; le risposte in `Risposte.md` possono essere in italiano;
3. i passi **non sono svolti tutti e in ordine**, uno per commit;
4. l'AI è usata **fuori dai limiti** indicati sopra o **non è dichiarata** nei commit;
5. la consegna è **in ritardo**. Il ritardo è ammesso **solo in caso di imprevisti**.

---

## Consegna

### Branch

- Branch di partenza: `lab/esercizio-rilascio-catalogo-1-1`
- Il tuo branch: `consegna/esercizio-rilascio-catalogo-1-1-<cognome>` (cognome minuscolo, senza spazi né accenti)

### Commit

Almeno **6 Conventional Commits** sul branch di consegna, uno per passo, con `(Pn)` nello scope. I commit creati dentro `catalogo` (rebase, merge, scenari) non contano per questo minimo. Esempi:

```
docs(P1): analyze the four provisional commits
docs(P2): record the interactive rebase into three commits
docs(P3): record reflog recovery on recupero
docs(P4): record the GitFlow release scenario
docs(P5): record the trunk-based release scenario
chore(P6): add comparison, recommendation and verified bundle
```

In coda a **ogni** commit aggiungi la dichiarazione AI su 4 righe:

```
AI: no | sì (strumento)
Ha proposto: <cosa ha suggerito l'AI, oppure "niente">
Ho fatto io: <cosa hai fatto o deciso tu>
Verifica: <come hai controllato il risultato, es. "tre commit dopo base", "git bundle verify ok">
```

Non committare mai credenziali, `.env`, file personali o la cartella del repository `catalogo`: consegni solo `Risposte.md` e `Consegna.bundle`.

### Pull Request

- Una sola PR dal tuo branch verso `lab/esercizio-rilascio-catalogo-1-1`, assegnata al referente tecnico `<REFERENTE_TECNICO>`. Non fare il merge.
- Titolo: `Prepare catalog 1.1 history and compare release strategies`.
- Descrizione: due righe su come hai verificato il lavoro, per esempio il numero di commit su ciascun branch, il confronto dei file tra i due rilasci e l'esito di `git bundle verify`.
- In **Files changed** devono esserci solo `Risposte.md` e `Consegna.bundle`. Se manca qualcosa, correggi sullo stesso branch e aggiorna la stessa PR.

---

## Se sei bloccato

Contatta **subito** il referente tecnico, **entro 15-20 minuti** dal blocco. Scuse come "non volevo disturbare" non sono ammesse.

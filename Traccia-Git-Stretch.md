# Il rilascio del catalogo 1.1

**Esercitazione individuale di 3 ore**

Il team Academy ti affida la preparazione della versione 1.1 del catalogo. Il cliente ha richiesto il corso Git Stretch della durata di tre ore, il titolo «Corsi in programma» e un testo più chiaro per il collegamento ai dati JSON.

Il collega che ha realizzato queste modifiche ha lasciato quattro commit provvisori sul branch `feature/catalogo`. L’applicazione soddisfa già i requisiti. Il tuo compito è rendere il lavoro comprensibile a chi dovrà revisionarlo e confrontare due strategie di rilascio per aiutare il team a scegliere quella più adatta.

**Mantieni invariato il contenuto finale dell’applicazione.** Non sono richiesti sviluppo, configurazione o avvio di Spring Boot. Il lavoro si svolge nel repository locale `catalogo`. Il branch `main` e il tag `base` identificano la versione di partenza e devono rimanere invariati.

## 1. Analisi del lavoro ricevuto

Ricostruisci il contributo di ciascuno dei quattro commit originali. Nel rapporto spiega quali modifiche riguardano lo stesso requisito e quali meritano una revisione separata. Motiva la tua scelta dal punto di vista di un collega che dovrà capire che cosa è cambiato.

## 2. Revisione della cronologia

Il team richiede un rebase interattivo di `feature/catalogo`. La cronologia finale deve contenere esattamente **tre commit successivi a** `base`, in questo ordine.

| Commit | Risultato richiesto |
|---|---|
| Primo | Il corso Git Stretch compare già con la durata corretta di tre ore. |
| Secondo | Cambia soltanto il titolo della pagina. |
| Terzo | Cambia soltanto il testo del collegamento ai dati JSON. La destinazione rimane invariata. |

Scegli per ogni commit un messaggio che permetta di capire la modifica senza aprire i file. Nel rapporto riporta gli identificativi e i messaggi finali. Spiega quale effetto ha avuto la riorganizzazione sui messaggi originali.

## 3. Recupero della versione precedente

Dopo la revisione, il responsabile chiede di esaminare separatamente la correzione della durata del corso. Vuole conservare anche la cronologia appena approvata.

Recupera tramite il reflog la cronologia precedente al rebase e rendila disponibile sul branch `recupero`. Il revisore deve ritrovare tutti e quattro i commit originali con i rispettivi identificativi e messaggi. Il branch `feature/catalogo` deve conservare i tre commit revisionati.

Nel rapporto includi le voci del reflog che giustificano la scelta del punto di recupero. Confronta il numero di commit e il contenuto finale dei file nei due branch. Spiega quali informazioni del tuo reflog sarebbero disponibili a un collega che clonasse il repository.

## 4. Due strategie per la stessa versione

Il team vuole valutare GitFlow e trunk-based sullo stesso lavoro. Realizza entrambe le simulazioni nel repository fornito. Entrambe devono partire da `base`, utilizzare la funzionalità revisionata e soddisfare gli stessi requisiti del cliente.

### Scenario GitFlow

Il cliente richiede una fase di collaudo separata mentre il team continua a lavorare alla versione successiva. Nella cronologia devono essere riconoscibili due momenti distinti, ciascuno con un proprio commit di merge.

- L’integrazione della funzionalità in `gitflow/develop`.
- Il rilascio della versione collaudata su `gitflow/main`.

Il branch dedicato al collaudo deve chiamarsi `gitflow/release-1.1`. Il tag `gitflow-v1.1` deve identificare la versione rilasciata. Il collaudo non richiede correzioni. Spiega nel rapporto dove proseguirebbe lo sviluppo e come eviteresti di perdere eventuali correzioni emerse durante il collaudo.

### Scenario trunk-based

Il secondo team vuole rendere disponibili le modifiche una alla volta sul branch `trunk/main`. La cronologia deve mostrare i tre commit revisionati in sequenza, senza ulteriori commit di merge. Il tag `trunk-v1.1` deve identificare la versione completa.

Descrivi nel rapporto che cosa troverebbe un revisore dopo ciascuna integrazione. Spiega come il team potrebbe mantenere disattivata una funzionalità ancora incompleta.

### Confronto e raccomandazione

Presenta il grafo dei due percorsi e l’esito del confronto tra i file dei due rilasci. Dimostra anche quali file sono cambiati rispetto alla versione di partenza. Mantieni disponibili tutti i branch e i tag per la valutazione.

Quale strategia consiglieresti a un cliente che richiede tre settimane di collaudo mentre prosegue lo sviluppo? Quale proporresti per un servizio con rilasci quotidiani e test automatici rapidi? Motiva ciascuna scelta con un vantaggio e un rischio concreto.

## Consegna

Entro le tre ore consegna un unico archivio ZIP denominato `Cognome-Nome.zip`, contenente soltanto i seguenti file.

- **Risposte.md** con nome, cognome, risposte motivate ed evidenze richieste. Puoi ampliare le sezioni del modello fornito.
- **Consegna.bundle** con la cronologia completa, tutti i branch locali e tutti i tag necessari alla verifica.

Il repository finale deve essere privo di modifiche in sospeso. Nel rapporto indica l’esito della verifica del bundle e segnala eventuali requisiti rimasti incompleti. Non è richiesta la pubblicazione su GitHub.

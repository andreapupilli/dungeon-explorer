# Architettura e responsabilità

Questa sezione descrive l'organizzazione del progetto, i package principali e le responsabilità delle classi sviluppate.

L'applicazione è stata strutturata separando il modello di dominio, la logica applicativa, la persistenza e l'interfaccia grafica. Questa scelta permette di mantenere il codice più ordinato e facilita possibili estensioni future.

---

## Struttura generale del progetto

Il package principale richiesto dalla specifica è:

```text
it.unicam.cs.mpgc.rpg119072
```

La struttura del codice sorgente principale è la seguente:

```text
src/main/java/it/unicam/cs/mpgc/rpg119072
├── app
├── model
├── persistence
├── service
└── view
```

I test si trovano invece in:

```text
src/test/java/it/unicam/cs/mpgc/rpg119072
```

---

## Scelta architetturale generale

Il progetto segue una struttura a livelli:

- `model`: contiene le entità principali del dominio di gioco;
- `service`: contiene la logica applicativa;
- `persistence`: contiene l'astrazione e l'implementazione della persistenza;
- `view`: contiene l'interfaccia grafica JavaFX;
- `app`: contiene il punto di ingresso dell'applicazione.

Questa organizzazione evita di concentrare tutta la logica nella GUI e rende più semplice modificare o estendere singole parti del progetto.

---

## Package `app`

Il package `app` contiene il punto di ingresso dell'applicazione.

### `MainApp`

`MainApp` estende `Application` di JavaFX.

Responsabilità principali:

- avviare l'applicazione JavaFX;
- creare la scena principale;
- inizializzare la `GameView`;
- caricare il file CSS;
- configurare la finestra principale.

La classe `MainApp` non contiene logica di gioco. Il suo compito è limitato all'avvio dell'applicazione e alla configurazione iniziale dell'interfaccia.

---

## Package `model`

Il package `model` contiene le classi che rappresentano il dominio del gioco.

Queste classi descrivono gli oggetti fondamentali dell'applicazione: eroe, nemico, dungeon, statistiche, inventario, ricompense, eventi e stato della partita.

---

## `Hero`

La classe `Hero` rappresenta l'eroe controllato dal giocatore.

Responsabilità principali:

- conservare il nome dell'eroe;
- conservare la classe scelta;
- mantenere statistiche, inventario, livello, esperienza e oro;
- ricevere ricompense;
- gestire il passaggio di livello;
- verificare se l'eroe è ancora vivo;
- ripristinare la salute;
- aggiungere oro.

La classe `Hero` contiene solo logica strettamente legata allo stato dell'eroe. Non conosce la GUI, la persistenza o la gestione complessiva della partita.

---

## `HeroClassType`

`HeroClassType` è un enum che rappresenta le classi disponibili per l'eroe.

Valori attualmente presenti:

```text
WARRIOR
MAGE
RANGER
```

Questa enum permette di gestire in modo chiaro e controllato le tipologie di eroe disponibili.

---

## `Enemy`

La classe `Enemy` rappresenta un nemico incontrato durante l'esplorazione di un dungeon.

Responsabilità principali:

- conservare il nome del nemico;
- conservare le statistiche del nemico;
- verificare se il nemico è ancora vivo.

Il nemico è volutamente semplice nella prima versione, ma può essere esteso in futuro con abilità, tipologie, comportamento o ricompense specifiche.

---

## `Stats`

La classe `Stats` rappresenta le statistiche comuni a eroi e nemici.

Responsabilità principali:

- conservare salute massima;
- conservare salute corrente;
- conservare attacco;
- conservare difesa;
- applicare danni;
- applicare cure;
- verificare se il personaggio è vivo;
- incrementare salute massima, attacco e difesa.

Questa classe evita duplicazione tra `Hero` ed `Enemy`, perché entrambi possono usare la stessa struttura per rappresentare le proprie statistiche.

---

## `Inventory`

La classe `Inventory` rappresenta l'inventario dell'eroe.

Responsabilità principali:

- conservare il numero di pozioni curative;
- aggiungere pozioni;
- verificare se ci sono pozioni disponibili;
- usare una pozione sull'eroe.

Nella prima versione l'inventario gestisce solo pozioni curative. La classe è però un punto naturale di estensione per introdurre nuovi oggetti in futuro.

---

## `Dungeon`

La classe `Dungeon` rappresenta un dungeon esplorabile.

Responsabilità principali:

- conservare il nome del dungeon;
- conservare la descrizione;
- conservare il livello di difficoltà;
- associare un nemico;
- associare una ricompensa.

Ogni dungeon è quindi un'unità di gioco che contiene le informazioni necessarie per avviare un'esplorazione.

---

## `Reward`

La classe `Reward` rappresenta la ricompensa ottenuta dopo il completamento di un dungeon.

Responsabilità principali:

- conservare oro;
- conservare esperienza;
- conservare pozioni curative.

La classe separa il concetto di ricompensa dalla logica di combattimento e dalla classe `Hero`.

---

## `ExplorationEvent`

La classe `ExplorationEvent` rappresenta un evento casuale che può verificarsi durante l'esplorazione.

Responsabilità principali:

- conservare il tipo di evento;
- conservare una descrizione testuale;
- conservare l'eventuale modifica alla salute;
- conservare l'eventuale modifica all'oro;
- conservare l'eventuale modifica alle pozioni.

Questa classe permette di modellare eventi diversi con una struttura comune.

---

## `ExplorationEventType`

`ExplorationEventType` è un enum che rappresenta le tipologie di eventi casuali disponibili.

Valori attualmente presenti:

```text
HEALING_FOUNTAIN
HIDDEN_TREASURE
TRAP
ABANDONED_CAMP
NOTHING
```

L'uso di un enum rende espliciti i tipi di eventi gestiti dal sistema.

---

## `GameState`

La classe `GameState` rappresenta lo stato corrente della partita.

Responsabilità principali:

- conservare l'eroe corrente;
- conservare l'ultimo log significativo;
- verificare se esiste un eroe associato alla partita.

`GameState` è l'oggetto principale utilizzato dal sistema di persistenza. Viene serializzato e deserializzato in formato JSON.

---

## Package `service`

Il package `service` contiene la logica applicativa del gioco.

Le classi di questo package coordinano le operazioni principali senza dipendere direttamente dalla GUI.

---

## `HeroFactory`

La classe `HeroFactory` si occupa della creazione degli eroi.

Responsabilità principali:

- ricevere nome e classe scelta;
- assegnare statistiche iniziali diverse in base alla classe;
- restituire un oggetto `Hero` valido.

Questa classe evita di inserire la logica di creazione dell'eroe dentro la GUI o dentro `GameService`.

Esempio di responsabilità:

```text
WARRIOR -> più salute e difesa
MAGE    -> più attacco
RANGER  -> statistiche bilanciate
```

---

## `DungeonFactory`

La classe `DungeonFactory` crea i dungeon disponibili.

Responsabilità principali:

- costruire l'elenco dei dungeon predefiniti;
- associare a ogni dungeon un nemico;
- associare a ogni dungeon una ricompensa;
- centralizzare la configurazione iniziale dei dungeon.

Questa scelta rende più semplice aggiungere nuovi dungeon in futuro.

---

## `ExplorationEventService`

La classe `ExplorationEventService` gestisce gli eventi casuali di esplorazione.

Responsabilità principali:

- generare un evento casuale;
- applicare gli effetti dell'evento all'eroe;
- produrre un log testuale dell'evento;
- formattare il nome dell'evento in modo leggibile.

Questa classe separa la logica degli eventi casuali dal combattimento e dalla GUI.

---

## `BattleService`

La classe `BattleService` gestisce il combattimento tra eroe e nemico.

Responsabilità principali:

- risolvere il combattimento automatico;
- calcolare i danni;
- gestire i turni;
- verificare la sconfitta dell'eroe o del nemico;
- assegnare ricompense in caso di vittoria;
- generare un log testuale del combattimento.

Il combattimento non è implementato dentro la view, ma in un servizio dedicato.

Questa separazione permette di modificare il sistema di combattimento senza riscrivere l'interfaccia grafica.

---

## `GameService`

La classe `GameService` è il principale servizio applicativo.

Responsabilità principali:

- avviare una nuova partita;
- mantenere lo stato corrente;
- recuperare i dungeon disponibili;
- coordinare evento casuale e combattimento;
- usare una pozione;
- salvare la partita;
- caricare la partita;
- verificare se esiste una partita attiva.

`GameService` rappresenta il punto di collegamento tra:

- interfaccia grafica;
- modello di dominio;
- logica di combattimento;
- eventi casuali;
- persistenza.

La GUI interagisce principalmente con questa classe.

---

## Package `persistence`

Il package `persistence` contiene le classi dedicate al salvataggio e caricamento dello stato della partita.

---

## `GameRepository`

`GameRepository` è un'interfaccia che definisce le operazioni di persistenza.

Responsabilità principali:

- salvare uno stato di gioco;
- caricare uno stato di gioco;
- verificare se esiste un salvataggio.

Metodi principali:

```java
void save(GameState gameState) throws IOException;

GameState load() throws IOException;

boolean saveExists();
```

L'uso di un'interfaccia consente di separare la logica applicativa dal meccanismo concreto di salvataggio.

---

## `JsonGameRepository`

`JsonGameRepository` è l'implementazione concreta di `GameRepository` basata su file JSON.

Responsabilità principali:

- creare la cartella di salvataggio se necessario;
- scrivere lo stato della partita su file;
- leggere lo stato della partita da file;
- utilizzare Gson per serializzazione e deserializzazione.

La classe salva i dati nel percorso:

```text
saves/game-state.json
```

La cartella `saves/` è esclusa dal repository tramite `.gitignore`.

---

## Package `view`

Il package `view` contiene l'interfaccia grafica JavaFX.

---

## `GameView`

La classe `GameView` costruisce e gestisce la schermata principale dell'applicazione.

Responsabilità principali:

- creare i componenti JavaFX;
- gestire i pulsanti;
- raccogliere input dell'utente;
- mostrare statistiche e log;
- invocare i metodi di `GameService`;
- mostrare messaggi di errore o avviso.

La classe non implementa direttamente la logica di gioco. Quando l'utente compie un'azione, la view delega a `GameService`.

Esempi:

- creazione eroe;
- esplorazione dungeon;
- uso pozione;
- salvataggio;
- caricamento.

---

## Rispetto delle responsabilità

La struttura del progetto cerca di mantenere le responsabilità separate:

| Area | Responsabilità |
|---|---|
| `model` | rappresentazione degli oggetti del dominio |
| `service` | logica applicativa |
| `persistence` | salvataggio e caricamento |
| `view` | interfaccia grafica |
| `app` | avvio dell'applicazione |

Questa organizzazione riduce l'accoppiamento tra le parti e rende il progetto più semplice da comprendere e modificare.

---

## Principi SOLID considerati

Il progetto è stato sviluppato cercando di rispettare i principali principi SOLID.

### Single Responsibility Principle

Le classi hanno responsabilità circoscritte.

Esempi:

- `BattleService` gestisce il combattimento;
- `JsonGameRepository` gestisce la persistenza JSON;
- `HeroFactory` crea gli eroi;
- `GameView` costruisce l'interfaccia grafica;
- `Stats` gestisce le statistiche.

### Open/Closed Principle

Il progetto può essere esteso aggiungendo nuovi dungeon, eventi o classi eroe senza riscrivere completamente la struttura esistente.

### Dependency Inversion Principle

La persistenza viene gestita tramite l'interfaccia `GameRepository`, non direttamente tramite una classe concreta nella logica principale.

### Separation of Concerns

La GUI non contiene direttamente la logica di combattimento, persistenza o generazione eventi. Queste operazioni sono delegate ai service.

---

## Considerazioni finali

L'architettura scelta permette di ottenere una prima versione semplice ma ordinata del gioco.

La separazione tra package e classi rende il progetto più leggibile e consente di integrare nuove funzionalità in futuro senza dover modificare radicalmente il codice esistente.
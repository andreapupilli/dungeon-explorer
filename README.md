# Dungeon Explorer

**Dungeon Explorer** è un applicativo Java realizzato per il progetto di *Modellazione e Gestione della Conoscenza*.

L'applicazione implementa un mini gioco di ruolo con interfaccia grafica JavaFX. Il giocatore può creare un eroe, scegliere una classe, esplorare dungeon, affrontare eventi casuali, combattere nemici, ottenere ricompense e salvare o caricare lo stato della partita tramite persistenza JSON.

Il progetto è stato sviluppato cercando di separare le responsabilità tra modello di dominio, logica applicativa, persistenza e interfaccia grafica, in modo da facilitare possibili estensioni future.

## Funzionalità implementate

* Creazione di un eroe con nome e classe.
* Classi disponibili: `WARRIOR`, `MAGE`, `RANGER`.
* Statistiche diverse per ogni classe.
* Esplorazione di dungeon predefiniti.
* Generazione di eventi casuali durante l'esplorazione.
* Effetti degli eventi sullo stato dell'eroe, come danni, cura, oro extra o pozioni.
* Combattimento automatico tra eroe e nemico.
* Sistema di ricompense con oro, esperienza e pozioni.
* Avanzamento di livello tramite esperienza.
* Inventario minimale con pozioni curative.
* Salvataggio e caricamento dello stato della partita in formato JSON.
* Interfaccia grafica realizzata con JavaFX.
* Stile grafico personalizzato tramite CSS.
* Test unitari di base con JUnit.

## Requisiti

* Java 21
* Gradle Wrapper incluso nel repository
* Connessione Internet al primo avvio per scaricare le dipendenze Gradle, JavaFX, Gson e JUnit

## Come eseguire il progetto

Il progetto è predisposto per essere compilato ed eseguito tramite Gradle Wrapper.

### Clonare il repository

```bash
git clone https://github.com/andreapupilli/dungeon-explorer.git
cd dungeon-explorer
```

### Build

```bash
./gradlew build
```

Su Windows:

```bash
.\gradlew.bat build
```

### Esecuzione

```bash
./gradlew run
```

Su Windows:

```bash
.\gradlew.bat run
```

## Struttura del progetto

```text
src/main/java/it/unicam/cs/mpgc/rpg119072
├── app
│   └── MainApp.java
├── model
│   ├── Dungeon.java
│   ├── Enemy.java
│   ├── ExplorationEvent.java
│   ├── ExplorationEventType.java
│   ├── GameState.java
│   ├── Hero.java
│   ├── HeroClassType.java
│   ├── Inventory.java
│   ├── Reward.java
│   └── Stats.java
├── persistence
│   ├── GameRepository.java
│   └── JsonGameRepository.java
├── service
│   ├── BattleService.java
│   ├── DungeonFactory.java
│   ├── ExplorationEventService.java
│   ├── GameService.java
│   └── HeroFactory.java
└── view
    └── GameView.java
```

I test si trovano in:

```text
src/test/java/it/unicam/cs/mpgc/rpg119072
```

Le risorse grafiche si trovano in:

```text
src/main/resources
└── style.css
```

## Persistenza

La persistenza è gestita tramite file JSON.

Lo stato della partita viene salvato localmente nella cartella:

```text
saves/
```

La cartella `saves/` è esclusa dal repository tramite `.gitignore`, perché contiene dati generati localmente durante l'esecuzione dell'applicazione.

L'accesso alla persistenza avviene tramite l'interfaccia `GameRepository`, mentre l'implementazione concreta è `JsonGameRepository`. Questa scelta consente di sostituire in futuro il meccanismo di salvataggio, ad esempio con un database o con un servizio remoto, senza modificare la logica principale del gioco.

## Estendibilità

Il progetto è stato organizzato per facilitare possibili estensioni future, tra cui:

* aggiunta di nuove classi eroe;
* aggiunta di nuovi dungeon;
* aggiunta di nuovi nemici;
* aggiunta di nuovi eventi casuali;
* introduzione di nuovi oggetti;
* miglioramento del sistema di combattimento;
* sostituzione della persistenza JSON con un diverso meccanismo;
* realizzazione di una diversa interfaccia utente mantenendo separata la logica applicativa.

## Uso di strumenti di AI

Durante lo sviluppo del progetto sono stati utilizzati strumenti di intelligenza artificiale come supporto alla progettazione, alla revisione di alcune soluzioni implementative, al debugging e alla redazione della documentazione.

Una dichiarazione più dettagliata sull'uso di strumenti di AI è riportata nella Wiki del repository.

## Documentazione

La documentazione completa del progetto, comprendente funzionalità implementate, responsabilità delle classi, organizzazione dei dati, persistenza, principi progettuali ed estendibilità, è disponibile nella Wiki associata al repository GitHub.

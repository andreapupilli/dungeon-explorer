# Dichiarazione sull'uso di strumenti di AI

Questa sezione descrive l'utilizzo di strumenti di intelligenza artificiale durante la realizzazione del progetto **Dungeon Explorer**.

La dichiarazione è inserita nella documentazione del progetto in coerenza con quanto richiesto dalla specifica, che prevede di indicare l'uso di strumenti di AI e lo scopo per cui sono stati impiegati.

---

## Strumenti utilizzati

Durante lo sviluppo del progetto sono stati utilizzati strumenti di intelligenza artificiale come supporto tecnico e organizzativo.

L'utilizzo ha riguardato principalmente:

- confronto sulla struttura generale del progetto;
- supporto alla definizione delle responsabilità delle classi;
- revisione di alcune scelte architetturali;
- supporto al debugging;
- generazione di esempi preliminari da rielaborare;
- supporto alla scrittura della documentazione;
- supporto alla revisione del README e della Wiki.

---

## Modalità di utilizzo

Gli strumenti di AI sono stati utilizzati come supporto alla progettazione e allo sviluppo, non come sostituzione della comprensione del progetto.

Le indicazioni ricevute sono state valutate, adattate e integrate nel progetto in base alla specifica richiesta.

In particolare, le parti inserite nel repository sono state:

- controllate rispetto al package obbligatorio;
- integrate nella struttura Gradle;
- eseguite localmente;
- verificate tramite build;
- testate manualmente tramite l'interfaccia grafica;
- controllate tramite test unitari di base.

---

## Ambiti di supporto

L'AI è stata utilizzata soprattutto nei seguenti ambiti.

### Progettazione iniziale

È stata usata per confrontare possibili idee di gioco e scegliere una soluzione coerente con la traccia.

La scelta finale è stata quella di realizzare un mini RPG basato sull'esplorazione di dungeon, con creazione dell'eroe, eventi casuali, combattimento, ricompense e persistenza.

---

### Organizzazione del progetto

L'AI è stata usata come supporto per individuare una possibile organizzazione dei package.

La struttura finale è stata organizzata in:

```text
app
model
service
persistence
view
```

Questa divisione è stata adottata per separare:

- avvio dell'applicazione;
- oggetti del dominio;
- logica applicativa;
- salvataggio e caricamento;
- interfaccia grafica.

---

### Responsabilità delle classi

L'AI è stata usata per ragionare sulle responsabilità delle classi e per evitare di concentrare troppa logica in una sola parte del progetto.

In particolare, è stata posta attenzione alla separazione tra:

- `GameView`, che gestisce la GUI;
- `GameService`, che coordina le operazioni principali;
- `BattleService`, che gestisce il combattimento;
- `ExplorationEventService`, che gestisce gli eventi casuali;
- `JsonGameRepository`, che gestisce la persistenza.

---

### Debugging e revisione

Durante lo sviluppo, l'AI è stata utilizzata anche come supporto al debugging.

Gli errori e i problemi riscontrati sono stati analizzati e corretti tramite prove locali, build Gradle ed esecuzione dell'applicazione.

Tra le attività di revisione rientrano:

- controllo della configurazione Gradle;
- verifica del corretto package delle classi;
- controllo della corretta esecuzione con JavaFX;
- verifica del funzionamento del salvataggio JSON;
- controllo della struttura Git;
- revisione del log di gioco;
- miglioramento della GUI tramite CSS.

---

### Test

L'AI è stata utilizzata come supporto per impostare test unitari di base.

I test sono stati poi inseriti nel progetto, eseguiti localmente e verificati tramite il comando:

```bash
./gradlew build
```

I test riguardano principalmente:

- creazione degli eroi;
- risoluzione del combattimento;
- salvataggio e caricamento JSON.

---

### Documentazione

L'AI è stata utilizzata anche come supporto alla stesura e revisione della documentazione.

In particolare, ha supportato la preparazione di:

- README;
- pagine Wiki;
- descrizione delle funzionalità;
- descrizione delle responsabilità delle classi;
- descrizione della persistenza;
- descrizione delle possibilità di estensione.

---

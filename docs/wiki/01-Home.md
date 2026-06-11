# Dungeon Explorer

**Dungeon Explorer** è un applicativo Java sviluppato per il progetto di *Metodologie di Programmazione / Modellazione e Gestione della Conoscenza*.

L'applicazione implementa un mini gioco di ruolo con interfaccia grafica JavaFX. Il giocatore può creare un eroe, scegliere una classe, esplorare dungeon, affrontare eventi casuali, combattere nemici, ottenere ricompense e salvare o caricare lo stato della partita tramite persistenza JSON.

L'obiettivo principale del progetto non è realizzare un gioco complesso dal punto di vista grafico, ma costruire una base applicativa ordinata, estendibile e coerente con i principi della programmazione orientata agli oggetti.

---

## Obiettivi del progetto

Il progetto è stato sviluppato con attenzione ai seguenti aspetti:

- separazione delle responsabilità tra le classi;
- distinzione tra modello di dominio, logica applicativa, persistenza e interfaccia grafica;
- estendibilità del sistema;
- uso di Gradle per build ed esecuzione;
- gestione della persistenza dello stato della partita;
- presenza di un'interfaccia grafica JavaFX;
- presenza di test unitari di base;
- organizzazione del codice in package coerenti.

---

## Descrizione generale del gioco

Nel gioco il giocatore crea un eroe scegliendo tra diverse classi disponibili.

L'eroe può poi esplorare dungeon predefiniti. Durante l'esplorazione possono verificarsi eventi casuali, come trappole, tesori nascosti, fontane curative o accampamenti abbandonati.

Dopo l'evento di esplorazione, l'eroe affronta un nemico associato al dungeon scelto. Il combattimento viene risolto automaticamente e produce un log testuale visualizzato nell'interfaccia grafica.

In caso di vittoria, l'eroe ottiene ricompense come oro, esperienza e pozioni curative. L'esperienza accumulata può portare all'aumento di livello del personaggio.

---

## Funzionalità principali

Le funzionalità principali implementate sono:

- creazione di un eroe;
- scelta della classe dell'eroe;
- gestione delle statistiche del personaggio;
- esplorazione di dungeon;
- generazione di eventi casuali;
- combattimento automatico;
- assegnazione di ricompense;
- gestione dell'inventario;
- uso di pozioni curative;
- salvataggio della partita;
- caricamento della partita;
- interfaccia grafica JavaFX;
- stile grafico personalizzato tramite CSS;
- test unitari di base con JUnit.

---

## Tecnologie utilizzate

Il progetto utilizza le seguenti tecnologie:

- **Java 21**;
- **Gradle**;
- **JavaFX**;
- **Gson** per la serializzazione JSON;
- **JUnit** per i test;
- **Git** e **GitHub** per il versionamento e la consegna.

---

## Package principale

Tutte le classi sviluppate fanno parte del package richiesto dalla specifica del progetto:

```text
it.unicam.cs.mpgc.rpg119072
```

La struttura interna è stata divisa in sottopackage per separare le responsabilità:

```text
it.unicam.cs.mpgc.rpg119072.app
it.unicam.cs.mpgc.rpg119072.model
it.unicam.cs.mpgc.rpg119072.service
it.unicam.cs.mpgc.rpg119072.persistence
it.unicam.cs.mpgc.rpg119072.view
```

---

## Comandi principali

Il progetto è predisposto per essere compilato ed eseguito tramite Gradle Wrapper.

Per compilare il progetto ed eseguire i test:

```bash
./gradlew build
```

Per avviare l'applicazione:

```bash
./gradlew run
```

Su Windows è possibile usare:

```bash
.\gradlew.bat build
.\gradlew.bat run
```

---

## Documentazione

La Wiki contiene le seguenti sezioni:

1. **Home**  
   Descrizione generale del progetto.

2. **Funzionalità**  
   Descrizione delle funzionalità implementate.

3. **Architettura e responsabilità**  
   Descrizione dei package, delle classi e delle relative responsabilità.

4. **Persistenza**  
   Descrizione dell'organizzazione dei dati e del meccanismo di salvataggio/caricamento.

5. **Estendibilità**  
   Descrizione dei meccanismi previsti per integrare nuove funzionalità.

6. **Dichiarazione uso AI**  
   Dichiarazione sull'utilizzo di strumenti di intelligenza artificiale durante lo sviluppo.
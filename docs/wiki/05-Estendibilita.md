# Estendibilità del progetto

Questa sezione descrive in che modo **Dungeon Explorer** è stato progettato per facilitare l'integrazione di nuove funzionalità.

La specifica richiede che l'applicazione sia pensata per possibili estensioni future e per l'utilizzo su più dispositivi o interfacce. Per questo motivo il progetto separa la logica di gioco dall'interfaccia grafica e dalla persistenza.

---

## Obiettivo dell'estendibilità

L'obiettivo non è implementare tutte le funzionalità possibili nella prima versione, ma costruire una struttura che renda chiaro come nuove funzionalità possano essere integrate in futuro.

Il progetto è quindi pensato come una base applicativa espandibile.

Le estensioni principali previste riguardano:

- nuove classi eroe;
- nuovi dungeon;
- nuovi nemici;
- nuovi eventi casuali;
- nuovi oggetti;
- sistema di combattimento più avanzato;
- persistenza alternativa;
- interfacce diverse da JavaFX.

---

## Separazione tra logica e interfaccia

Una scelta importante è la separazione tra:

- modello di dominio;
- logica applicativa;
- persistenza;
- interfaccia grafica.

La GUI JavaFX non contiene direttamente la logica principale del gioco. La view invoca i metodi di `GameService`, che coordina le operazioni principali.

Questa separazione permette, in futuro, di sostituire o affiancare la GUI JavaFX con un'altra interfaccia senza dover riscrivere tutta la logica del gioco.

Esempi di possibili interfacce future:

- interfaccia testuale da terminale;
- nuova interfaccia desktop;
- interfaccia web;
- interfaccia mobile.

---

## Nuove classi eroe

Le classi eroe sono rappresentate dall'enum:

```text
HeroClassType
```

Attualmente sono disponibili:

```text
WARRIOR
MAGE
RANGER
```

La creazione dell'eroe è centralizzata in:

```text
HeroFactory
```

Per aggiungere una nuova classe, ad esempio `PALADIN`, sarebbe possibile:

1. aggiungere il nuovo valore nell'enum `HeroClassType`;
2. definire le statistiche iniziali in `HeroFactory`;
3. aggiornare eventuali testi mostrati nella GUI.

Esempio concettuale:

```text
case PALADIN -> new Stats(110, 15, 8);
```

Questa modifica non richiederebbe cambiamenti nel sistema di persistenza o nella logica di combattimento principale.

---

## Nuovi dungeon

I dungeon disponibili vengono creati nella classe:

```text
DungeonFactory
```

Ogni dungeon contiene:

- nome;
- descrizione;
- difficoltà;
- nemico;
- ricompensa.

Per aggiungere un nuovo dungeon è sufficiente creare una nuova istanza di `Dungeon` e inserirla nell'elenco restituito da `createDefaultDungeons()`.

Esempio concettuale:

```text
private Dungeon createFrozenRuins() {
    Enemy enemy = new Enemy("Ice Guardian", new Stats(110, 20, 6));
    Reward reward = new Reward(120, 150, 2);

    return new Dungeon(
            "Frozen Ruins",
            "Ancient ruins covered by ice and guarded by a dangerous creature.",
            4,
            enemy,
            reward
    );
}
```

La GUI recupera i dungeon tramite `GameService`, quindi l'aggiunta di nuovi dungeon non richiede modifiche strutturali alla view.

---

## Nuovi nemici

I nemici sono rappresentati dalla classe:

```text
Enemy
```

Ogni nemico possiede:

- nome;
- statistiche.

Nella versione attuale i nemici sono creati insieme ai dungeon.

In futuro si potrebbe introdurre una factory dedicata, ad esempio:

```text
EnemyFactory
```

Questo permetterebbe di centralizzare la creazione dei nemici e di introdurre categorie diverse, come:

- nemici comuni;
- boss;
- nemici rari;
- nemici con abilità speciali.

---

## Nuovi eventi casuali

Gli eventi casuali sono gestiti da:

```text
ExplorationEvent
ExplorationEventType
ExplorationEventService
```

Attualmente gli eventi possono modificare:

- salute;
- oro;
- pozioni.

Per aggiungere un nuovo evento, ad esempio `MYSTERIOUS_SHRINE`, sarebbe possibile:

1. aggiungere il valore nell'enum `ExplorationEventType`;
2. creare un nuovo `ExplorationEvent` in `ExplorationEventService`;
3. definire gli effetti sull'eroe;
4. aggiornare la formattazione del nome evento nel metodo dedicato.

Esempio concettuale:

```text
new ExplorationEvent(
        ExplorationEventType.MYSTERIOUS_SHRINE,
        "The hero finds a mysterious shrine and gains strength.",
        0,
        0,
        0
)
```

Questa struttura consente di aumentare la varietà dell'esplorazione senza modificare il sistema di combattimento.

---

## Nuovi oggetti

L'inventario attuale è volutamente semplice e gestisce soltanto pozioni curative.

La classe interessata è:

```text
Inventory
```

In futuro si potrebbero introdurre nuovi oggetti, ad esempio:

- pozioni di attacco;
- pozioni di difesa;
- equipaggiamenti;
- chiavi;
- artefatti;
- oggetti consumabili;
- ricompense speciali.

Una possibile evoluzione sarebbe introdurre un'interfaccia:

```text
Item
```

con implementazioni concrete come:

```text
HealthPotion
AttackPotion
DefensePotion
KeyItem
Equipment
```

In questo modo l'inventario potrebbe gestire una lista di oggetti diversi invece di un semplice contatore di pozioni.

---

## Combattimento più avanzato

Il combattimento attuale è automatico ed è gestito da:

```text
BattleService
```

Questa scelta rende la prima versione semplice e funzionante.

In futuro il sistema di combattimento potrebbe essere esteso introducendo un combattimento a turni interattivo.

Possibili azioni del giocatore:

- attacco base;
- difesa;
- uso oggetto;
- abilità speciale;
- fuga;
- incantesimo.

Poiché il combattimento è isolato in `BattleService`, questa modifica potrebbe essere sviluppata senza concentrare la logica nella GUI.

Una possibile evoluzione sarebbe introdurre classi o interfacce come:

```text
CombatAction
AttackAction
DefendAction
UseItemAction
SkillAction
```

---

## Abilità speciali

Ogni classe eroe potrebbe avere abilità specifiche.

Esempi:

- `WARRIOR`: colpo pesante;
- `MAGE`: incantesimo offensivo;
- `RANGER`: attacco preciso;
- `PALADIN`: cura o protezione.

Per implementare questa estensione si potrebbe introdurre un sistema basato su interfacce, ad esempio:

```text
Skill
```

con implementazioni diverse per ogni abilità.

Questo permetterebbe di aggiungere nuove abilità senza modificare direttamente il combattimento in modo rigido.

---

## Nuovi sistemi di progressione

Attualmente la progressione è gestita in modo semplice tramite livello ed esperienza.

Quando l'eroe ottiene abbastanza esperienza, aumenta di livello e migliora alcune statistiche.

Possibili estensioni future:

- curva di esperienza più complessa;
- scelta manuale delle statistiche da migliorare;
- talenti;
- abilità sbloccabili;
- classi avanzate;
- equipaggiamento che modifica le statistiche.

La logica attuale è contenuta principalmente nella classe `Hero`, quindi potrebbe essere estesa mantenendo separata la GUI.

---

## Persistenza alternativa

La persistenza è gestita tramite l'interfaccia:

```text
GameRepository
```

L'implementazione attuale è:

```text
JsonGameRepository
```

Questa scelta rende possibile sostituire il meccanismo concreto di salvataggio senza modificare la logica principale del gioco.

Possibili implementazioni future:

```text
DatabaseGameRepository
XmlGameRepository
RemoteGameRepository
MultipleSlotGameRepository
```

Esempi di estensioni:

- salvataggio su database;
- più slot di salvataggio;
- salvataggio automatico;
- salvataggio remoto;
- profili giocatore diversi.

---

## Caricamento dei dati da file esterni

Nella versione attuale dungeon, nemici ed eventi sono definiti nel codice.

In futuro sarebbe possibile caricare questi dati da file esterni, ad esempio JSON.

Possibili file:

```text
dungeons.json
enemies.json
events.json
items.json
```

Questo renderebbe il progetto ancora più estendibile, perché permetterebbe di aggiungere contenuti senza modificare il codice Java.

---

## Interfaccia web o mobile

La specifica richiede di progettare l'applicazione considerando possibili future estensioni verso più dispositivi.

Nel progetto attuale l'interfaccia è realizzata con JavaFX, ma la logica principale è contenuta in `model` e `service`.

Questo significa che, in futuro, sarebbe possibile creare una nuova interfaccia che utilizzi la stessa logica applicativa.

Esempi:

- una CLI testuale;
- una web app;
- una mobile app;
- una diversa applicazione desktop.

L'elemento centrale da riutilizzare sarebbe:

```text
GameService
```

che rappresenta il punto di accesso alle operazioni principali del gioco.

---

## Vantaggi della struttura attuale

La struttura attuale offre diversi vantaggi:

- il modello non dipende dalla GUI;
- la GUI non gestisce direttamente la persistenza;
- il combattimento è isolato in un service dedicato;
- gli eventi casuali sono separati dal combattimento;
- il salvataggio è gestito tramite interfaccia;
- la creazione di eroi e dungeon è centralizzata in factory;
- il progetto è più semplice da modificare e documentare.

---

## Limiti della prima versione

La prima versione del progetto è volutamente contenuta.

Alcuni limiti attuali sono:

- combattimento automatico;
- inventario minimale;
- dungeon predefiniti nel codice;
- un solo file di salvataggio;
- assenza di una mappa grafica;
- assenza di animazioni;
- numero limitato di classi e nemici.

Questi limiti sono coerenti con l'obiettivo della prima release: fornire una base funzionante, chiara ed estendibile.

---

## Sintesi

**Dungeon Explorer** è stato progettato come una base RPG modulare.

La struttura attuale permette di aggiungere nuove funzionalità senza riscrivere completamente il progetto.

Le principali aree di estensione sono:

- contenuti di gioco;
- sistema di combattimento;
- inventario;
- persistenza;
- interfaccia utente;
- progressione del personaggio.

Questa impostazione risponde alla richiesta della specifica di realizzare un'applicazione non necessariamente completa in ogni funzionalità, ma progettata in modo da poter essere estesa in futuro.
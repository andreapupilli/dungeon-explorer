# Funzionalità implementate

Questa sezione descrive le principali funzionalità implementate in **Dungeon Explorer**.

Il progetto realizza un mini gioco di ruolo in cui il giocatore crea un eroe, esplora dungeon, affronta eventi casuali, combatte nemici e gestisce lo stato della partita tramite salvataggio e caricamento.

---

## Creazione dell'eroe

All'avvio dell'applicazione il giocatore può creare un nuovo eroe inserendo un nome e scegliendo una classe.

Le classi disponibili sono:

- `WARRIOR`;
- `MAGE`;
- `RANGER`.

Ogni classe possiede statistiche iniziali differenti. Questo rende la scelta della classe significativa, perché modifica il modo in cui l'eroe affronta i dungeon.

---

## Classi dell'eroe

Le classi dell'eroe sono rappresentate dall'enum `HeroClassType`.

Le statistiche iniziali vengono assegnate tramite `HeroFactory`.

### Warrior

Il `WARRIOR` è una classe resistente, con molti punti vita e buona difesa.

Caratteristiche principali:

- salute alta;
- attacco medio;
- difesa alta.

### Mage

Il `MAGE` è una classe offensiva, con attacco elevato ma minore resistenza.

Caratteristiche principali:

- salute bassa;
- attacco alto;
- difesa bassa.

### Ranger

Il `RANGER` è una classe bilanciata.

Caratteristiche principali:

- salute media;
- attacco buono;
- difesa media.

---

## Gestione delle statistiche

Le statistiche sono rappresentate dalla classe `Stats`.

Ogni personaggio possiede:

- salute massima;
- salute corrente;
- attacco;
- difesa.

La classe `Stats` permette di:

- applicare danni;
- curare il personaggio;
- verificare se il personaggio è ancora vivo;
- aumentare salute massima, attacco e difesa.

Il danno effettivo tiene conto della difesa del personaggio. In questo modo, un attacco o un evento dannoso può produrre effetti diversi a seconda delle statistiche dell'eroe o del nemico.

---

## Dungeon esplorabili

Il giocatore può selezionare un dungeon da esplorare.

Ogni dungeon contiene:

- nome;
- descrizione;
- livello di difficoltà;
- nemico associato;
- ricompensa.

I dungeon disponibili sono creati da `DungeonFactory`.

Nella versione attuale sono presenti dungeon predefiniti, ma la struttura consente di aggiungerne altri in modo semplice.

---

## Eventi casuali di esplorazione

Prima del combattimento può verificarsi un evento casuale.

Gli eventi casuali sono stati introdotti per rendere l'esplorazione più dinamica e meno limitata al solo combattimento.

Gli eventi sono rappresentati dalle classi:

- `ExplorationEvent`;
- `ExplorationEventType`.

La loro generazione e applicazione è gestita da `ExplorationEventService`.

---

## Tipi di eventi disponibili

Gli eventi attualmente implementati sono:

### Healing Fountain

L'eroe trova una fontana curativa e recupera salute.

Effetto:

- aumento della salute corrente.

### Hidden Treasure

L'eroe trova un tesoro nascosto.

Effetto:

- aumento dell'oro posseduto.

### Trap

L'eroe attiva una trappola.

Effetto:

- riduzione della salute corrente.

### Abandoned Camp

L'eroe trova un accampamento abbandonato.

Effetto:

- aggiunta di una pozione curativa all'inventario.

### Silent Corridor

Non accade nulla durante l'esplorazione.

Effetto:

- nessuna modifica allo stato dell'eroe.

---

## Combattimento automatico

Dopo l'evento casuale, l'eroe affronta il nemico associato al dungeon.

Il combattimento è gestito da `BattleService`.

Il sistema di combattimento è automatico:

1. l'eroe attacca il nemico;
2. se il nemico è ancora vivo, risponde con un attacco;
3. il danno viene calcolato considerando attacco e difesa;
4. il combattimento continua fino alla sconfitta dell'eroe o del nemico.

Il risultato del combattimento viene mostrato nell'area di log dell'interfaccia grafica.

---

## Log dell'avventura

Ogni esplorazione produce un log testuale.

Il log mostra:

- evento casuale generato;
- effetti dell'evento;
- dungeon esplorato;
- nemico incontrato;
- turni del combattimento;
- danni inflitti;
- punti vita rimanenti;
- risultato finale;
- ricompensa ottenuta.

Esempio di log:

```text
Event: Trap
A hidden trap is triggered and damages the hero.
Damage taken: 9

Exploration started: Dark Forest
A dangerous forest where hostile creatures attack travelers.

Enemy encountered: Orc Warrior

Turn 1
Hero attacks and deals 12 damage.
Orc Warrior attacks and deals 10 damage.
Hero HP: 90/120
```

---

## Ricompense

In caso di vittoria, l'eroe ottiene una ricompensa.

La ricompensa è rappresentata dalla classe `Reward`.

Una ricompensa può contenere:

- oro;
- esperienza;
- pozioni curative.

L'eroe riceve la ricompensa tramite il metodo `gainReward`.

---

## Esperienza e livello

L'eroe possiede un livello e un valore di esperienza.

Quando ottiene abbastanza esperienza, l'eroe aumenta di livello.

Il passaggio di livello migliora alcune statistiche:

- aumento della salute massima;
- aumento dell'attacco;
- aumento della difesa.

Questa funzionalità introduce una semplice progressione del personaggio.

---

## Inventario e pozioni

L'inventario è rappresentato dalla classe `Inventory`.

Nella versione attuale l'inventario gestisce le pozioni curative.

Il giocatore può usare una pozione per recuperare salute.

La scelta di mantenere l'inventario minimale è coerente con l'obiettivo della prima release: implementare una base semplice ma estendibile.

---

## Salvataggio della partita

Il giocatore può salvare lo stato corrente della partita.

Il salvataggio comprende:

- eroe;
- classe;
- statistiche;
- livello;
- esperienza;
- oro;
- inventario;
- ultimo log evento.

Il salvataggio viene effettuato tramite `GameRepository` e `JsonGameRepository`.

---

## Caricamento della partita

Il giocatore può caricare una partita salvata in precedenza.

Il caricamento ripristina lo stato dell'eroe e permette di continuare la partita.

Se non esiste un salvataggio valido, l'applicazione mostra un messaggio di errore.

---

## Interfaccia grafica

L'interfaccia grafica è realizzata con JavaFX.

La schermata principale permette di:

- inserire il nome dell'eroe;
- scegliere la classe;
- creare una nuova partita;
- selezionare un dungeon;
- avviare l'esplorazione;
- usare una pozione;
- salvare la partita;
- caricare la partita;
- visualizzare statistiche e log.

Lo stile grafico è personalizzato tramite il file:

```text
src/main/resources/style.css
```

---

## Test unitari

Sono stati aggiunti test unitari di base con JUnit.

I test riguardano:

- creazione degli eroi tramite `HeroFactory`;
- risoluzione del combattimento tramite `BattleService`;
- salvataggio e caricamento tramite `JsonGameRepository`.

I test si trovano in:

```text
src/test/java/it/unicam/cs/mpgc/rpg119072
```

Il comando:

```bash
./gradlew build
```

compila il progetto ed esegue anche i test.

---

## Sintesi

Le funzionalità implementate coprono i requisiti principali della specifica:

- applicazione Java;
- interfaccia grafica;
- gioco di ruolo;
- gestione della persistenza;
- struttura estendibile;
- separazione delle responsabilità;
- uso di Gradle;
- test di base;
- documentazione tramite README e Wiki.
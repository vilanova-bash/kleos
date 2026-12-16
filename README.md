# Kleos

*The Iliad: Duels Before Troy*

A small turn-based terminal game in Java, inspired by Homer's *Iliad*. In Ancient Greek, *kleos* is the undying glory a hero wins in battle, and in this game it is the honor you earn with every victory. Choose a hero from the Achaean or Trojan army and face every champion of the enemy army in a row.

## How to play

1. Pick one of six heroes. Each one has different **strength** (maximum damage per attack) and **defense** (damage blocked while defending).
2. Your opponents are the three heroes of the **enemy army**, in random order.
3. Each turn, choose to **attack** or **defend**. The enemy decides on its own.
4. Every duel you win gives you **50 kleos**, and your health is restored before the next one. If you fall, the campaign ends.

| Hero | Army | Strength | Defense |
| --- | --- | --- | --- |
| Achilles | Achaean | 30 | 10 |
| Ajax | Achaean | 22 | 16 |
| Odysseus | Achaean | 24 | 12 |
| Hector | Trojan | 26 | 14 |
| Paris | Trojan | 20 | 8 |
| Aeneas | Trojan | 23 | 13 |

## How to run

```bash
javac Warrior.java Game.java
java Game
```

## Example

```
--- Duel 1 of 3: Achilles vs Hector ---

Achilles: 100 HP | Hector: 100 HP
1 - attack
2 - defend
> 1
Hector raises the shield.
Hector blocks part of the blow!
Achilles attacks Hector and deals 0 damage.
```

## Project structure

- `Warrior.java`: the warrior class, with attributes, attack, defense and honor.
- `Game.java`: hero selection, the duel loop and the campaign.

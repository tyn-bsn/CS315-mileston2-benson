# Citation Manager (Notes + Type-Grouped Queues)

This project extends a simple citation system with:

1. **User notes per citation**, stored in a linked list (`LList`).
2. A **CitationManager** that groups citations by type using three queues (`LQueue`) and prints a bibliography grouped **Journals -> Conferences -> Websites**, preserving arrival order within each group.

## What’s Here

- `Lists/` — Custom data structures used by the project
  - `List.java`, `LList.java`, `Queue.java`, `LQueue.java`, `Link.java`
- Citation types and helpers
  - `Citation.java` (interface)
  - `AbstractCitation.java` (**now holds** `toString()` and a `notes` `LList`)
  - `Journal.java`, `Conference.java`, `Website.java` (each implements `getCitation()` and `clone()`)
  - `CitationHelper.java` (author formatting, author list → string)
- `CitationManager.java` — Three queues (journal, conference, website) + grouped printing

## Notes Feature (Task 1)

- Each citation has an internal `LList notes`.
- Use `addNote(String note)` to append a note.
- `AbstractCitation.toString()` prints:
  - the formatted citation (`getCitation()`), then
  - each note on **its own line** (in insertion order).
- **Remove** `toString()` from `Journal`, `Conference`, and `Website` (they inherit it now).

## Grouped Printing (Task 2)

`CitationManager` maintains three `LQueue`s (one per type).  
`printAllCitations()` prints:
=== JOURNAL ARTICLES ===

=== CONFERENCE PAPERS ===

=== WEBSITES ===

## Quick Build & Run

'''bash

# macOS/Linux

mkdir -p out
javac -d out Lists/_.java _.java

# Run individual per-class demos (each has a small main)

java -cp out Journal
java -cp out Conference
java -cp out Website

# Run grouped manager demo

java -cp out CitationManager

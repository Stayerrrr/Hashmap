# Kamus Mini (Inggris - Indonesia)

A simple desktop English-to-Indonesian mini dictionary application built with Java Swing and `HashMap`.

## Features

- **GUI Interface:** Built with Java Swing (`JFrame`), featuring a text input field, a **Cari** button, `Enter` key support, and a live vocabulary count footer.
- **Fast Lookup:** Stores word pairs in a `HashMap<String, String>` for case-insensitive English-to-Indonesian translation.
- **Built-in Vocabulary:** Includes over 100 words across categories such as greetings, nature, home & school, people, fantasy, feelings, adjectives, colors, verbs, food, time & places, and animals.
- **Error Handling:** Validates empty input and throws a custom `KataTidakDitemukanException` with a `JOptionPane` warning dialog when a word is not found.

## Requirements

- **Java Development Kit (JDK):** JDK 8 or higher (JDK 11+ required for direct single-file execution).

## How to Run

### Option 1: Direct Execution (JDK 11+)
```powershell
java KamusMini.java
```

### Option 2: Compile and Run
```powershell
javac KamusMini.java
java KamusMini
```

## Project Structure

- `KamusMini.java` — Contains the `KamusMini` Swing `JFrame` class, dictionary initialization (`isiKamus`), search logic (`cariArti`, `prosesPencarian`), custom `KataTidakDitemukanException`, and GUI setup (`buatGUI`).

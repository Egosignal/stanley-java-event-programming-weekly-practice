# Java Event Programming Weekly Practice

**Student / repository owner:** Stanley Odino Nakitari  
**Purpose:** Fresh examples for weekly Swing, listener, event-source, and observer-pattern exercises.

The examples use separate source files and packages so each concept can be studied on its own. They were rebuilt as new implementations from weekly learning topics; this repo does not include copied `.class` outputs. The topic inventory was informed by [Event-prog](https://github.com/redlyne-dev/Event-prog); implementations here were rebuilt independently.

## Folders

- `week04/`: buttons, event sources, listeners, live text events, keyboard input, and form validation
- `week05/`: windows and common Swing controls
- `calculators/`: console and GUI calculator examples
- `debugging/`: safe background work, event wiring, and Swing timer examples
- `weather/`: observer pattern with current conditions, statistics, and forecast displays

## Run

From the repository root, compile a file with `javac -d out path/to/FileName.java`, then run its fully qualified class name, such as `java -cp out week04.FirstButtonDemo`. These examples use Java 8 or later. Swing programs need a desktop session. They do not transmit or save form data.

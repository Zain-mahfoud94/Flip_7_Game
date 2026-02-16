# Flip 7 Kartenspiel - Projektzusammenfassung

Diese umfassende Java-Implementierung des Kartenspiels „Flip 7“ umfasst alle erforderlichen Komponenten mit einer sauberen Architektur, OOP-Prinzipien und mehreren Entwurfsmustern.

### Basisanforderungen
- ✅ **3-18 Spieler**: Konfigurierbare Spieleranzahl mit Validierung
- ✅ **88 Karten**: Ich habe die Serie wie folgt implementiert: <font color="red"> **"0 _> *1 , 1 -> *1, 2-> *2, ... , 11-> *11 und 12 -> * 12"**</font> Die Gesamtzahl der Zahlenkarten beträgt (79) + 3 Karten für jeden Aktionstyp, also insgesamt (9)
- ✅ **Rundenbasiertes Gameplay**: Vollständiges Rundenmanagement mit Überprüfung der Siegbedingungen
- ✅ **Keine GUI erforderlich**: Konsolenbasiert mit klarer Protokollierung (Logging)
- ✅ **Dealer-Logik**: Vollständige Implementierung der Kartenausgabe und der Verwaltung des Spielzustands
- ✅ **Wahrscheinlichkeitsberechnung**: Präzise Berechnung der Erfolgswahrscheinlichkeit
- ✅ **Spielablauf**: Vollständige Implementierung von Spielzügen, Aktionen <font color="red"> **(Freeze, Flip Three und Second Chance)** </font> und der Punkteverteilung

### Technische Anforderungen
- ✅ **Saubere Datenstrukturen**: Klar definierte Klassen mit Einzelverantwortung (Single Responsibility)
- ✅ **Sinnvolle Schnittstellen**: Card, PlayerStrategy, ProbabilityCalculator
- ✅ **Korrekte Spiellogik**: Vollständige Implementierung aller Spielregeln
- ✅ **Wahrscheinlichkeitslogik**: Mathematische Genauigkeit bei den Berechnungen
- ✅ **Freie Sprachwahl**: Java 11+ mit modernen Best Practices

### Implementierte Entwurfsmuster

- ✅ **Strategy Pattern** - Strategien für die Entscheidungsfindung der Spieler
- ✅ **Builder Pattern** - Konstruktion des GameState
- ✅ **Factory Pattern** - Initialisierung des Kartendecks
- ✅ **Facade Pattern** - Dealer vereinfacht komplexe Interaktionen
- ✅ **Template Method Pattern** - GameEngine definiert den Spielablauf


### Investierte Zeit für die Implementierung
- **Gesamter Entwicklungsaufwand**: ~7 Stunden sorgfältiges Design und Implementierung
- **Sprache**: Java 11+
- **Paradigma**: Objektorientiert mit Entwurfsmustern
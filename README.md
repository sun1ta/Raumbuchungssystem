
# Raumbuchungssystem

## Projektbeschreibung

Das Raumbuchungssystem ist eine webbasierte Full-Stack-Anwendung, die im Rahmen meines IHK-Abschlussprojekts zur Ausbildung als Fachinformatikerin für Anwendungsentwicklung eigenständig entwickelt wurde.

Ziel des Projekts war die Digitalisierung der internen Raumreservierung. Mitarbeitende sollen Besprechungsräume selbstständig suchen, buchen und verwalten können. Eine automatisierte Konfliktprüfung verhindert dabei Doppelbuchungen.

## Screenshots

### Raumübersicht
![Raumübersicht](screenshots/Raumübersicht.jpg)

### Buchungsformular
![Buchungsformular](screenshots/Buchungsformular.jpg)

## Technologien

**Backend**
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- REST API

**Frontend**
- Angular
- TypeScript
- Angular Material
- HTML5 / CSS

**Datenbank & Tools**
- MariaDB
- Docker
- Git
- JUnit 5
- Visual Studio Code

**KI-gestützte Entwicklungsunterstützung:**
Claude Code

## Funktionen

- Übersicht aller Besprechungsräume mit Kapazität und Ausstattung
- Erstellung, Bearbeitung und Löschung von Buchungen
- Tagesbezogene Kalenderansicht
- Anzeige eigener Buchungen
- Such- und Filterfunktion für Räume
- Automatische Konfliktprüfung zur Vermeidung von Doppelbuchungen
- Formularvalidierung und Benutzerbenachrichtigungen

## Technische Umsetzung

### Backend

Das Backend wurde mit Java und Spring Boot entwickelt und folgt einer geschichteten Architektur:

- **Controller:** Verarbeitung eingehender HTTP-Anfragen
- **Service:** Umsetzung der Geschäftslogik
- **Repository:** Datenbankzugriffe mit Spring Data JPA

Die Kommunikation mit dem Frontend erfolgt über REST-Schnittstellen. Die Buchungsverwaltung unterstützt die HTTP-Methoden GET, POST, PUT und DELETE.

Eine zentrale Herausforderung war die Entwicklung der automatisierten Konfliktprüfung. Dabei werden zeitliche Überschneidungen bestehender und neuer Buchungen erkannt. Auch bei der Bearbeitung bestehender Buchungen wird die aktuelle Buchung von der Prüfung ausgeschlossen.

### Frontend

Das Frontend wurde mit Angular und TypeScript als Single-Page-Application umgesetzt.

Die Anwendung ist in wiederverwendbare Komponenten unterteilt. Angular Services kapseln die Kommunikation mit dem Backend.

Für die Benutzeroberfläche wurde Angular Material verwendet. Zusätzlich wurden Formularvalidierungen und visuelle Rückmeldungen bei erfolgreichen Aktionen oder Buchungskonflikten implementiert.

### Datenbank

Als relationale Datenbank kommt MariaDB zum Einsatz.

Die Datenbankstruktur basiert auf einem relationalen Datenmodell mit den zentralen Entitäten Room, Booking, User, Building und Equipment.

Die Datenbank wird in einem Docker-Container betrieben. Ein persistentes Speichervolumen gewährleistet den Erhalt der Daten bei Container-Neustarts.

## Qualitätssicherung

Zur Überprüfung der Geschäftslogik wurden automatisierte Tests mit JUnit 5 implementiert.

Der Schwerpunkt lag auf der Buchungs- und Konfliktlogik. Dabei wurden unter anderem folgende Szenarien getestet:

- Buchung in einem freien Zeitraum
- Erkennung zeitlicher Überschneidungen
- Bearbeitung bestehender Buchungen
- Prüfung direkt aufeinanderfolgender Buchungszeiten

Ergänzend wurden manuelle Funktionstests für die zentralen Anwendungsfunktionen durchgeführt.

## Projektstruktur

- backend/ – Java- und Spring-Boot-Anwendung
- frontend/ – Angular-Anwendung

## Projektumfang

Das Projekt wurde innerhalb des vorgegebenen Zeitrahmens von 80 Stunden erfolgreich umgesetzt und abgeschlossen.

Die Anwendung stellt eine funktionsfähige Projektumsetzung dar. Eine produktive Unternehmensintegration, insbesondere die Anbindung an Microsoft Entra ID und ein rollenbasiertes Berechtigungskonzept, waren nicht Bestandteil des Projektumfangs.

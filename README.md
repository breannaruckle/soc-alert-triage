# SOC Alert Triage

![Java](https://img.shields.io/badge/Java-25-803D59) ![JavaFX](https://img.shields.io/badge/JavaFX-25-B76E8C) ![Project](https://img.shields.io/badge/CS_265-Final_Project-30343B)

**Developed by Bre | CS 265: Computer Science II | December 2026**

## Overview

SOC Alert Triage is a Java desktop application that simulates a basic Security Operations Center (SOC) alert-triage workflow. It imports sample authentication and malware alerts from a CSV file, allows an analyst to change their statuses through a graphical interface, and records successful status changes with timestamps. The project connects object-oriented programming and data structures with a cybersecurity use case.

## Features

- Import authentication and malware alerts at startup.
- Display alert IDs, severity levels (1–4), statuses, and type-specific descriptions.
- Acknowledge, escalate, resolve, or dismiss alerts by ID.
- Update total alerts, pending queue count, and recorded action count after successful operations.
- Maintain an in-memory action history and export it to CSV.
- Reject invalid status transitions, duplicate IDs, malformed records, and invalid input through exception handling.

## Getting started

### Requirements

- JDK 25
- Apache Maven (or Maven through Apache NetBeans)
- JavaFX 25, configured through the project's Maven dependencies

Open the existing Maven project in NetBeans. Keep `alerts.csv` in the project root alongside `pom.xml`. From that directory, run:

```bash
mvn clean compile
mvn javafx:run
```

Alternatively, in NetBeans, right-click the project, choose **Run Maven → Other Goals**, and enter `javafx:run`.

The application entry point is `com.socalerttriage.SOCAlertTriage`.

## Using the application

1. Launch the application. The sample alerts load automatically.
2. Enter a numeric alert ID in the input field.
3. Choose a valid triage action.
4. Review the updated alert status, counters, action history, and feedback message.
5. Select **Export History** to write `triage_history.csv` in the working directory.

### Valid status transitions

| Current status | Allowed next status |
| --- | --- |
| PENDING | ACKNOWLEDGED |
| ACKNOWLEDGED | ESCALATED, RESOLVED, DISMISSED |
| ESCALATED | RESOLVED, DISMISSED |
| RESOLVED | None |
| DISMISSED | None |

## Application screenshots

### Startup dashboard

![Startup dashboard: four pending alerts and no recorded actions](docs/startup.jpg)

Four sample alerts are loaded, all pending, with an empty action history.

### Successful triage workflow

![Resolved alert 2001, dismissed alert 2002, and five recorded actions](docs/triage.jpg)

Alert 2001 has been acknowledged, escalated, and resolved. Alert 2002 has been acknowledged and dismissed. The pending count is two and the action count is five.

### Exception handling

![Invalid acknowledgement rejected for escalated alert 2003](docs/exception.jpg)

After two additional valid actions on alert 2003, attempting to acknowledge it again produces an error message. The application displays seven successful actions and one pending alert; the invalid operation does not add a history entry.

## System architecture

[View the full UML class diagram (PDF)](docs/SOC_Alert_Triage_UML_Final.pdf)

| Type | Responsibility |
| --- | --- |
| `SecurityAlert` | Base alert model, severity validation, and status-transition rules |
| `AuthenticationAlert` | Username and source IP details |
| `MalwareAlert` | Malware name, affected host, and file path |
| `AlertStatus` | Enumeration of supported alert states |
| `Triagable` | Contract for the four triage operations |
| `AlertRepository<T extends SecurityAlert>` | Generic repository contract |
| `AlertManager<T extends SecurityAlert>` | Alert collections, lookup, triage coordination, and recursive counting |
| `AlertHistory` | Stack-backed action history |
| `AlertAction` | Immutable record of a status change and timestamp |
| `AlertReport` | Console summary using a bounded wildcard |
| `AlertFileHandler` | CSV import and history export |
| `SOCAlertTriage` | JavaFX interface and event handling |

## Java concepts demonstrated

| Concept | Implementation |
| --- | --- |
| Encapsulation | Private fields and validated methods in the alert model |
| Inheritance and polymorphism | Authentication and malware subclasses override `getDescription()` |
| Interfaces | `Triagable` and `AlertRepository` define behavioral contracts |
| Bounded generics | `AlertManager<T extends SecurityAlert>` restricts stored types |
| Wildcards | `AlertReport.printPendingSummary` accepts `AlertRepository<? extends SecurityAlert>` |
| Queue | `Queue<T>` backed by `LinkedList` maintains pending alerts; acknowledgement removes the corresponding alert |
| Linked list | `LinkedList<T>` retains all alerts for lookup and display |
| Stack | `Stack<AlertAction>` supports latest-action access and removal |
| Recursion | `countAlertsBySeverity` recursively counts matching alerts; implemented in the backend, not exposed as a GUI control |
| File I/O | `Scanner`, `FileWriter`, and try-with-resources |
| Exception handling | Input validation, illegal state transitions, and file exceptions |
| Event-driven programming | JavaFX anonymous event handler and lambda event handlers |

## CSV formats

The input file is headerless, with one alert per line. The supported layouts are:

```text
AUTHENTICATION,severity,alertID,username,sourceIP
MALWARE,severity,alertID,malwareName,affectedHost,filePath
```

Example sample records:

```csv
AUTHENTICATION,3,2001,admin,192.0.2.15
MALWARE,4,2002,Emotet,WORKSTATION-07,C:\Users\Public\suspicious.exe
AUTHENTICATION,2,2003,jsmith,192.0.2.25
MALWARE,1,2004,TestMalware,WORKSTATION-12,C:\Temp\test.exe
```

The exported history has the following header:

```csv
AlertID,PreviousStatus,NewStatus,Timestamp
```

Timestamps are generated using `Instant.now()` and written in ISO-8601 UTC format. Blank input lines are skipped; invalid records are reported to the console and processing continues. The exporter returns a success/failure result to the GUI.

## Testing

Separate Java test drivers exercise alert constructors, status transitions, polymorphism, repository operations, history operations, recursive severity counting, and file handling. Manual GUI testing covered valid operations, repeated or invalid transitions, nonexistent alert IDs, nonnumeric input, and successful and unsuccessful history exports. The final integrated GUI test passed according to the developer's recorded test results.

## Scope and limitations

This is an educational simulation using sample data, not a production SOC or SIEM system. It does not collect live telemetry, detect attacks, authenticate analysts, or integrate with external systems. Pending counts reflect the queue rather than every unresolved alert. The CSV parser uses simple comma separation and does not support quoted fields containing commas. Alert state and history are maintained in memory; restarting reloads the original sample alerts. Exporting history overwrites the previous CSV snapshot and does not restore prior sessions. The action history records successful changes, not rejected attempts. The stack removal operation is a backend operation, not a GUI undo feature.

---

*Developed by Bre · December 2026*

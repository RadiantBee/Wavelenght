# SCRUM-20 — Main class diagram implementation

Based on Figure 3.3, page 20 of Wavelength documentation v1.0.8.

## Structure

- `models`: Annotation, View, Signals, AxisRange, Point, Unit, and common StorageItem.
- `storage`: IStorageItem, IPersistentStorage and PersistentStorageLocal.
- `viewers`: IInterfaceItem, IInterfaceView, common InterfaceItem, and the three concrete interface items.

All original source files and build configuration are unchanged.

## Design decisions

- `UUID` is used for the UML `uuid` type. `StorageItem` shares the identity, owner, update timestamp and restore logic; `InterfaceItem` shares viewer state.
- Corrected UML inconsistencies: position setters return `void`, `getAnnotation()` returns `Annotation`, and `getSignals()` returns `Signals`. `IInterfaceItem` is the authoritative setter contract.
- `update()` on a model records its modification time. Persistence is performed by `PersistentStorageLocal.write()` or `update()`; `restoreFrom()` is an extra method used by `read()` and `getSnapshot()`.
- Storage uses local Java serialization with an input allowlist, UUID-named folders, and numbered snapshots. Use a private, trusted server storage directory, not client uploads. Every write/update creates a snapshot; `snapshot()` explicitly saves the supplied object's state as another version. `getSnapshot()` loads a version into the supplied object without overwriting the current saved version until `update()` is called. `delete()` soft-deletes and `restore()` restores the last saved current version. Snapshot IDs are not reused after deletion.
- The diagram does not specify the `Unit` enum constants; common example telemetry units were selected. `AxisRange` filters signal points by inclusive x-coordinate bounds.
- Viewer classes implement state only (size, position, anchor, view association, z-index and visibility); they are not React components. `IInterfaceView` remains an interface as in the diagram.

## Verification

The new dependency-free classes and `Scrum20SmokeTest` were compiled with `javac --release 17` using JDK 21. The smoke test passed, including signal filtering, viewer state, persistence for all three model types, snapshot operations and soft deletion/restore.

On Windows with the repository's required JDK 25 and dependencies available, run:

```powershell
.\gradlew.bat test --tests "com.backend.wavelenght.Scrum20Test"
.\gradlew.bat build
```

Full Gradle/Spring/React integration was not tested in the preparation environment (JDK 25 and network access to dependencies were unavailable).

## Scope

This is the core Figure 3.3 implementation, not a finished application. The local storage is a standalone implementation, not yet connected to controllers, authorization, quotas, team membership, CSV import, React, deletion retention or production-grade transactional/concurrent storage. Annotation interval/channel metadata, multi-channel file representation, highlights and complete saved-view settings from the broader functional requirements are not part of this diagram-level implementation. The team should review these design choices before integrating with its other tasks.

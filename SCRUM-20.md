# SCRUM-20 — Main class diagram implementation

Based on Figure 3.3, page 20 of Wavelength documentation v1.0.8. This revision addresses the visible review feedback on PR #3.

## Design decisions

- Mutating model, storage and viewer methods return their receiver for method chaining; getters retain their original result types.
- Concrete storage models have typed copy constructors. Copies retain UUID, owner and modification time; they represent the same logical item, not a new identity. `Signals` defensively copies its array. `Point` and `AxisRange` are immutable value objects in the current design.
- `IStorageItem` exposes `getType()`, identity and metadata. `restoreFrom()` restores the supplied state into the existing object and returns that object. Each concrete model validates the exact type and UUID and uses its copy constructor; the base class only handles metadata. No `copyData()` hook or unchecked model downcasts remain.
- `IPersistentStorage` exposes `restore()` and returns the storage receiver from mutating and load operations. `read()` and `getSnapshot()` still populate the supplied object. `getSnapshotList()` returns snapshot IDs.
- `InterfaceView` owns its item collection; `InterfaceItem` keeps no view reference. `associateInterfaceView()` delegates registration to the view. Duplicate registrations in a view are ignored, and callers cannot mutate its collection directly. Membership is not exclusive across different views. View visibility does not overwrite individual item visibility.
- Local storage retains the existing serialized file layout, numbered snapshots, soft deletion and input allowlist. Writes save a snapshot before replacing current data and attempt cleanup if the current write fails. Individual file replacement uses an atomic move when supported. This is not a crash-safe multi-file transaction, and simultaneous storage instances are not coordinated.
- `update()` records the modification time; setters do not persist data automatically. Example telemetry units and inclusive axis range filtering are unchanged.

## Verification

The full Gradle build and the SCRUM-20 automated test passed successfully before the tests were removed from this pull request.
The test files were removed following the code review feedback to keep the implementation within the requested scope.
Run `./gradlew build` (Windows: `gradlew.bat build`) to verify the project.
## Scope

This is the core diagram implementation, not a finished application. Authentication/authorization, quotas, React integration, CSV import, deletion retention, database migration and production-grade transactional/concurrent persistence remain integration tasks. The file store must use a private trusted directory. Owner metadata alone is not an authorization mechanism. The team should confirm the proposed restore and view-membership semantics against the original UML.

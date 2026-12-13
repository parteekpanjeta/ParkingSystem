# Smart Campus Parking System — CE-2 Concept Mapping

## Verification summary

The application and both test programs compiled against Java 8 APIs with `javac --release 8`.
`CollectionsFrameworkTest` and `SmartCampusParkingIntegrationTest` passed.

The suites cover collection behavior, legacy console and service workflows, background
processing, lifecycle tracing, duplicate registrations, full lots, waiting-list processing,
80 simultaneous parking requests, simultaneous exits, and two vehicles contending for
one remaining slot.

## Fully implemented and tested

| CE-2 concept | Project implementation | Test evidence |
|---|---|---|
| `ArrayList`, `HashSet`, `LinkedHashSet`, `TreeSet` | Registered vehicle storage and duplicate, insertion-order, and sorted-number indexes in `VehicleService` | Registration, duplicate, order, and sorted-number checks |
| `HashMap` and `TreeMap` | Registration-number lookup and sorted parking-visit reports | Lookup, empty-report, sorted-key, and visit-count checks |
| `LinkedList`, `Queue`, `ArrayDeque`, `PriorityQueue` | FIFO overflow waiting list, queue processing, double-ended activity history, and priority requests (higher priority first; FIFO ties) | Empty queues, waiting after a full lot, processing after release, both deque ends, and priority tie-order checks |
| `Iterator` and `ListIterator` | Parking-history traversal and safe vehicle removal | History display and unregister/index-consistency checks |
| `Comparable` and `Comparator` | Natural registration ordering; reusable comparators for registration, owner, and type | Sample data checks for every ordering |
| `Collections` utilities | Sorting, reversing, min/max, frequency, and binary search | Ordering, extrema, frequency, normalized search, and absent-search checks |
| Thread and `Runnable` | `ParkingRequestProcessor` extends `Thread`; `ParkingStatusMonitor` implements `Runnable` | Background request is submitted and processed |
| `start()`, `run()`, `join()`, `interrupt()`, `sleep()` | Background lifecycle, controlled lifecycle trace, and direct `run()` versus threaded execution demo | Lifecycle output, task-thread names, daemon shutdown, and background-task stop checks |
| Thread states | Lifecycle demo observes `NEW`, `RUNNABLE`, `BLOCKED`, `WAITING`, `TIMED_WAITING`, and `TERMINATED` | State trace assertions |
| Daemon threads and priorities | Periodic monitor is daemon/min-priority; parking worker is normal priority | Runtime properties and task shutdown checks |
| Synchronization and visibility | `ParkingService` intrinsic lock protects allocation/records; per-slot intrinsic lock protects slot claims; slot methods are synchronized; parking exit time is `volatile` | Concurrent allocation, slot uniqueness, capacity, and exit checks |
| Existing parking flows | Admin login, registration/search, slot management, vehicle-type allocation, park/find/release, reports, and waiting queue | Service integration cases and a scripted console workflow |

## Partially demonstrated / runtime-dependent

| Concept | Status and limitation |
|---|---|
| Concurrency versus parallelism | Concurrent execution is exercised with separate threads and contrasted with direct sequential `run()` calls. Whether work executes simultaneously on multiple CPU cores depends on the JVM scheduler and available hardware; the sleep-based demo does not guarantee or measure CPU parallelism. |
| Thread priorities | The worker and monitor priorities are set and tested, but Java thread priority is only a scheduling hint and does not guarantee execution order or time allocation. |
| Race conditions | The tests demonstrate prevention by releasing simultaneous callers against shared resources and checking the invariant. They do not intentionally run an unsafe implementation to reproduce a nondeterministic failure. |

## Test programs

- `CollectionsFrameworkTest.java` — collections, sorting, utilities, reports, thread behavior, and concurrent parking-capacity stress.
- `SmartCampusParkingIntegrationTest.java` — existing application flows, concurrent duplicate registration, single-slot contention, not-found/empty cases, and scripted console usage.
- `WebServerSmokeTest.java` — JSON parsing/writing, static file safety, login and sessions, validation and error responses of the web layer (no database).
- `FixesRegressionTest.java` — database write-through and rollback (with a fake store), waiting-list order, restart restoration, unregister cleanup, closed-input handling, staff registration, and vehicle-type database codes.

Sources now live in `src/main/java` and `src/test/java`. Compile both trees, then run the four
test main classes (see README.md). No database or frontend is required.

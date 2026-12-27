# Cinema Ticket & Seat Management System

A Java console-based cinema booking and seat-mapping project built around custom data structures, matrix seat validation, and ANSI-styled terminal output.

## Data Structures & Architecture

- **`TicketList` (Singly Linked List):** Stores active tickets; handles insertion/removal, first-available seat lookup (`findFirstAvailableSeat`), `"Movie @ Time"` session key parsing, chronological sorting, and matrix-based seat map rendering.
- **`SeatQueue` (FIFO Queue):** Linked-node queue (`front` / `rear`) that processes incoming seat requests in arrival order via `enqueue` and `dequeue`.
- **`CancellationStack` (LIFO Stack):** Tracks cancelled ticket records while removing cancelled tickets from the active list.
- **`CinemaSystem`:** Coordinates `TicketList`, `SeatQueue`, `CancellationStack`, and a shared `ConsoleView` instance (`confirmNewTicket`, `addCancellationRecord`, `printCurrentSystem`, and seat-mapping methods).
- **`ConsoleView`:** Handles ANSI color wrapping, ASCII lantern/flower dividers and banners, occupancy bars (`occupancyBar`), and the intro animation (`playLanternIntro`).
- **`Test4Scenario`:** End-to-end demo runner covering initial tickets, queued requests, cancellations, ticket confirmations, chronological seat maps, and single-session checks.

## Highlights

- **Matrix Seat Mapping:** Parses seat codes (`A1`, `B12`, etc.) into row/column indices, builds a `boolean[][]` occupancy grid, draws a center aisle (`|`), and prints occupancy percentages alongside an ASCII bar.
- **Session-Level Views:** Groups and sorts sessions using `"Movie @ Time"` keys for both full chronological maps and targeted single-session checks.
- **Toggleable ANSI Output:** Supports colored terminal output or plain text via `new ConsoleView(true/false)`.






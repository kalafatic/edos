# BitTorrent-Based AI Swarm Architecture

This document describes the architecture of the distributed AI coordination layer, built strictly on BitTorrent protocol concepts and mechanisms.

## 1. System Model

The AI Swarm treats AI computation as a data exchange problem within a peer-to-peer swarm.

| AI Concept | BitTorrent Mapping | Description |
| :--- | :--- | :--- |
| **AI Node** | Peer | A local instance running LLMs and participating in the swarm. |
| **Distributed AI Task** | Torrent | A set of work defined by a `.torrent` file. |
| **Task Chunks** | Pieces | Deterministic sub-tasks that can be processed independently. |
| **Task Results** | Downloaded Pieces | The output of a processed chunk (e.g., code, text, analysis). |
| **Completed Task** | Fully Assembled Torrent | When all pieces are computed and verified. |
| **Node Capability** | Extension Protocol | Handshake fields describing what models/tools a node has. |
| **Load Management** | Choke/Unchoke | Mechanisms to manage concurrent task processing. |

## 2. Peer Discovery

Peer discovery follows BitTorrent tracker-like behavior:
- **Announce**: Nodes announce their availability and the tasks (torrents) they are working on to a conceptual tracker.
- **Peer Lists**: Nodes maintain a list of active peers for each swarm they belong to.
- **Swarm Membership**: Joining a swarm is equivalent to loading a torrent file and seeking peers with the same info-hash.

## 3. Piece-Based Task Splitting

Large AI tasks are split into deterministic pieces:
- **Deterministic Chunks**: Tasks are partitioned based on structural or semantic boundaries (e.g., classes in a package, layers in an architecture).
- **Verifiable Results**: Each piece result is hashed (SHA-256) and verified against the piece list in the torrent metadata.
- **Independent Processing**: Peers can request and process pieces in any order, enabling massive parallelism.

## 4. Seeding and Leeching

- **Leechers**: Nodes that have a task but haven't computed all pieces yet. They request work from others.
- **Seeders**: Nodes that have completed piece computations and make them available to the swarm.
- **Persistent Knowledge**: Completed results remain in the swarm, allowing other nodes to "download" (retrieve) knowledge without re-computing.

## 5. Resilience

- **No Central Coordinator**: The swarm operates autonomously. If the task initiator goes offline, the swarm continues until all pieces are distributed.
- **Redundancy**: Pieces can be requested from multiple peers. If a peer fails to provide a valid result, the piece is re-requested from another.
- **Swarm Healing**: New nodes joining the swarm help distribute pieces, increasing the overall "availability" of the AI task results.

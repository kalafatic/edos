# AI Task Torrent Lifecycle

This document outlines the lifecycle of a distributed AI task from creation to completion within the BitTorrent-based swarm.

## 1. Creation (The Seed)
1. **Task Definition**: A complex AI goal is defined (e.g., "Implement a new microservice").
2. **Piece Splitting**: The `PieceManager` breaks the goal into deterministic chunks (e.g., Piece 0: API Spec, Piece 1: Persistence Layer, Piece 2: Business Logic).
3. **Torrent Generation**: A `.torrent` file is created containing:
   - Metadata about the task.
   - A list of piece definitions (prompts/contexts).
   - Expected result hashes (if pre-calculable) or placeholders.
4. **Initial Seeding**: The initiating node becomes the first "leecher" (it has the task but no results) or "seeder" (if it already has some results).

## 2. Peer Discovery & Handshake
1. **Announce**: The node announces the task's `info_hash` to the swarm/tracker.
2. **Peer Exchange**: It receives a list of peers working on or capable of working on the same task.
3. **Handshake**: Peers connect and exchange capabilities (e.g., "I can do java-analysis").
4. **Bitfield Exchange**: Peers tell each other which pieces they have already computed.

## 3. Piece Distribution & Execution
1. **Interest Signaling**: A node signals `INTERESTED` to a peer that has a piece it needs, or a peer that has capabilities it requires for its own pieces.
2. **Unchoking**: Peers `UNCHOKE` each other based on resource availability.
3. **Request**: A node sends a `REQUEST` for a specific piece index.
4. **Execution**: If the piece isn't already computed, the peer executes its local LLM to generate the result.
5. **Piece Transfer**: The computed result is sent back via a `PIECE` message.
6. **Have Announcement**: Once a node completes a piece, it sends `HAVE` to all connected peers.

## 4. Recombination (Assembling the Artifact)
1. **Verification**: As pieces arrive, the `PieceManager` verifies them (integrity check).
2. **Storage**: Completed pieces are stored as "downloaded" data.
3. **Assembly**: Once all pieces (100%) are present, the `ArtifactAssembler` merges the pieces into the final deliverable (e.g., a ZIP of the new microservice).
4. **Final Seeding**: The node now has the full artifact and continues to `SEED` it to other nodes that are still working on it.

## 5. Swarm Completion
- The task is considered complete when enough nodes have the full artifact.
- The results remain available in the swarm for future reference or as context for subsequent tasks.

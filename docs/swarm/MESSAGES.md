# AI Swarm Message Format Specification

The AI Swarm uses BitTorrent-style messages adapted for AI workloads. All messages are binary-encoded or JSON-encapsulated following the standard BitTorrent framing: `<length prefix><message ID><payload>`.

## 1. Core BitTorrent Messages (AI Adaptation)

### CHOKE (ID: 0)
- **AI Meaning**: Node is at capacity and cannot accept new computation requests.
- **Payload**: None.

### UNCHOKE (ID: 1)
- **AI Meaning**: Node has available resources and is ready to process requested pieces.
- **Payload**: None.

### INTERESTED (ID: 2)
- **AI Meaning**: Node wants to download (or has capacity to compute) pieces from the peer.
- **Payload**: None.

### NOT INTERESTED (ID: 3)
- **AI Meaning**: Node does not need any pieces the peer currently has.
- **Payload**: None.

### HAVE (ID: 4)
- **AI Meaning**: Node has successfully computed a specific piece.
- **Payload**: `<piece index>` (4-byte integer).

### BITFIELD (ID: 5)
- **AI Meaning**: Initial state exchange of which pieces a node has already completed.
- **Payload**: `<bitfield>` (variable length).

### REQUEST (ID: 6)
- **AI Meaning**: Node requests a peer to compute or provide the result for a specific piece.
- **Payload**: `<index><begin><length>` (standard 12-byte payload). In AI context, `begin` and `length` can be used for sub-task pagination if needed.

### PIECE (ID: 7)
- **AI Meaning**: The computed artifact/result for a specific piece.
- **Payload**: `<index><begin><block>`. The `block` contains the serialized AI output.

## 2. Extended Handshake (Capability Discovery)

Nodes use the BitTorrent Extended Protocol (BEP 10) to advertise AI capabilities.

### Handshake Payload (m-table):
```json
{
  "m": {
    "ai_capability": 1
  },
  "capabilities": [
    "java-analysis",
    "architecture-discovery",
    "frontend-generation",
    "junit-testing"
  ],
  "model": "llama-3-8b-instruct",
  "v": "EVO-Swarm-1.0"
}
```

## 3. Metadata Exchange (UT_METADATA)

Standard BitTorrent metadata exchange is used to share the `.torrent` file (the AI Task Definition) between peers who only have the `info_hash`.

### AI Torrent Metadata:
- `name`: Task name (e.g., "Feature-Authentication-Implementation")
- `piece length`: Size of task chunks.
- `pieces`: Concatenated SHA-256 hashes of expected piece results.
- `ai_task`: Structured JSON defining the prompt and constraints for each piece.

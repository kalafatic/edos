package eu.kalafatic.evolution.controller.orchestration.swarm;

import java.util.List;

/**
 * Represents a peer in the BitTorrent AI Swarm.
 */
public interface ITorrentPeer {
    /**
     * @return The unique Peer ID.
     */
    String getPeerId();

    /**
     * @return The list of AI capabilities advertised by this peer.
     */
    List<String> getCapabilities();

    /**
     * @return True if we are choking this peer (preventing it from requesting from us).
     */
    boolean isChoking();

    /**
     * @return True if the peer is interested in pieces we have.
     */
    boolean isInterested();

    /**
     * Sends a BitTorrent-style message to the peer.
     */
    void sendMessage(int messageId, byte[] payload);
}

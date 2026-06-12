package eu.kalafatic.evolution.controller.orchestration.swarm;

import java.util.Collection;

/**
 * Represents a specific AI task swarm.
 */
public interface ITorrentSwarm {
    /**
     * @return The SHA-256 info-hash identifying this AI task.
     */
    String getInfoHash();

    /**
     * @return The list of active peers in this swarm.
     */
    Collection<ITorrentPeer> getPeers();

    /**
     * @return The manager responsible for piece distribution in this swarm.
     */
    IPieceManager getPieceManager();

    /**
     * Join the swarm by announcing to the tracker.
     */
    void join();

    /**
     * Leave the swarm.
     */
    void leave();
}

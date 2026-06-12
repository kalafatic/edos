package eu.kalafatic.evolution.controller.orchestration.swarm;

import java.util.BitSet;

/**
 * Manages pieces (task chunks) for an AI task torrent.
 */
public interface IPieceManager {
    /**
     * @return The bitfield representing completed pieces.
     */
    BitSet getCompletedPieces();

    /**
     * Marks a piece as completed with the given result.
     */
    void completePiece(int index, byte[] result);

    /**
     * @return The result data for a specific piece.
     */
    byte[] getPieceResult(int index);

    /**
     * @return The total number of pieces in this task.
     */
    int getPieceCount();

    /**
     * Verifies the integrity of a computed piece result.
     */
    boolean verifyPiece(int index, byte[] result);
}

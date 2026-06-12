package eu.kalafatic.evolution.controller.orchestration.swarm;

/**
 * Handles the final assembly of completed AI task pieces.
 */
public interface IArtifactAssembler {
    /**
     * Reassembles all pieces from the PieceManager into the final artifact.
     * @param manager The piece manager containing all completed results.
     * @return The final assembled artifact (e.g., source code, report, etc.) as bytes.
     */
    byte[] assemble(IPieceManager manager);

    /**
     * @return The expected info-hash of the final assembled artifact.
     */
    String getTargetHash();
}

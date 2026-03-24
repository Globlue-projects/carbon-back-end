package com.globlue.nexacarbon.mrv.application.port.out;

import com.globlue.nexacarbon.mrv.domain.valueobject.CreditId;
import com.globlue.nexacarbon.mrv.domain.valueobject.MrvReportHash;

/**
 * Output port for publishing credits to blockchain for audit trail.
 *
 * Adapter implementations will provide Web3j, EthereumClient, etc.
 */
public interface CreditChainPublisher {

    /**
     * Publish a verified credit to blockchain.
     *
     * @param creditId the credit identifier
     * @param reportHash the hash of the verification report
     * @param creditsCount number of credits issued
     * @return transaction hash
     */
    String publishCredit(CreditId creditId, MrvReportHash reportHash, long creditsCount);

    /**
     * Record a credit state transition on blockchain.
     *
     * @param creditId the credit identifier
     * @param fromState the previous state
     * @param toState the new state
     * @return transaction hash
     */
    String recordStateTransition(CreditId creditId, String fromState, String toState);
}

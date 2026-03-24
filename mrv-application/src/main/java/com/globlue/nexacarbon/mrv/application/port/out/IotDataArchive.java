package com.globlue.nexacarbon.mrv.application.port.out;

/**
 * Output port for archiving IoT data to immutable storage.
 *
 * Adapter implementations will provide S3, GCS, Azure Blob (WORM).
 */
public interface IotDataArchive {

    /**
     * Archive IoT data to immutable storage.
     * Data is write-once, read-many (WORM).
     *
     * @param key unique identifier for the data
     * @param data the IoT data to archive
     * @param contentHash SHA-256 hash of data for integrity
     */
    void archiveData(String key, byte[] data, String contentHash);

    /**
     * Retrieve archived IoT data.
     *
     * @param key the data identifier
     * @return the archived data
     */
    byte[] retrieveData(String key);

    /**
     * Verify data integrity against stored hash.
     *
     * @param key the data identifier
     * @param contentHash expected SHA-256 hash
     * @return true if hash matches, false otherwise
     */
    boolean verifyIntegrity(String key, String contentHash);
}

package com.app.innochat.model;

public class MediaSettings {
    private boolean autoSaveMedia;
    private String mediaQuality;
    private int mediaCompression;
    private boolean saveToGallery;
    private long storageUsed;
    private long storageLimit;

    // Constructor, getters and setters
    public MediaSettings() {
        // Empty constructor needed for Firebase
    }

    public MediaSettings(boolean autoSaveMedia, String mediaQuality,
                         int mediaCompression, boolean saveToGallery,
                         long storageUsed, long storageLimit) {
        this.autoSaveMedia = autoSaveMedia;
        this.mediaQuality = mediaQuality;
        this.mediaCompression = mediaCompression;
        this.saveToGallery = saveToGallery;
        this.storageUsed = storageUsed;
        this.storageLimit = storageLimit;
    }

    // Getters and setters
    public boolean isAutoSaveMedia() {
        return autoSaveMedia;
    }

    public void setAutoSaveMedia(boolean autoSaveMedia) {
        this.autoSaveMedia = autoSaveMedia;
    }

    public String getMediaQuality() {
        return mediaQuality;
    }

    public void setMediaQuality(String mediaQuality) {
        this.mediaQuality = mediaQuality;
    }

    public int getMediaCompression() {
        return mediaCompression;
    }

    public void setMediaCompression(int mediaCompression) {
        this.mediaCompression = mediaCompression;
    }

    public boolean isSaveToGallery() {
        return saveToGallery;
    }

    public void setSaveToGallery(boolean saveToGallery) {
        this.saveToGallery = saveToGallery;
    }

    public long getStorageUsed() {
        return storageUsed;
    }

    public void setStorageUsed(long storageUsed) {
        this.storageUsed = storageUsed;
    }

    public long getStorageLimit() {
        return storageLimit;
    }

    public void setStorageLimit(long storageLimit) {
        this.storageLimit = storageLimit;
    }
}


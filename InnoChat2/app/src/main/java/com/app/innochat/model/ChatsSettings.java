package com.app.innochat.model;
public class ChatSettings {
    private boolean readReceipts;
    private boolean typingIndicators;
    private boolean mediaAutoDownload;
    private String chatWallpaper;
    private int fontSize;
    private boolean archiveChats;
    private boolean blockUnknown;

    // Constructor, getters and setters
    public ChatSettings() {
        // Empty constructor needed for Firebase
    }

    public ChatSettings(boolean readReceipts, boolean typingIndicators,
                        boolean mediaAutoDownload, String chatWallpaper,
                        int fontSize, boolean archiveChats, boolean blockUnknown) {
        this.readReceipts = readReceipts;
        this.typingIndicators = typingIndicators;
        this.mediaAutoDownload = mediaAutoDownload;
        this.chatWallpaper = chatWallpaper;
        this.fontSize = fontSize;
        this.archiveChats = archiveChats;
        this.blockUnknown = blockUnknown;
    }

    // Getters and setters
    public boolean isReadReceipts() {
        return readReceipts;
    }

    public void setReadReceipts(boolean readReceipts) {
        this.readReceipts = readReceipts;
    }

    public boolean isTypingIndicators() {
        return typingIndicators;
    }

    public void setTypingIndicators(boolean typingIndicators) {
        this.typingIndicators = typingIndicators;
    }

    public boolean isMediaAutoDownload() {
        return mediaAutoDownload;
    }

    public void setMediaAutoDownload(boolean mediaAutoDownload) {
        this.mediaAutoDownload = mediaAutoDownload;
    }

    public String getChatWallpaper() {
        return chatWallpaper;
    }

    public void setChatWallpaper(String chatWallpaper) {
        this.chatWallpaper = chatWallpaper;
    }

    public int getFontSize() {
        return fontSize;
    }

    public void setFontSize(int fontSize) {
        this.fontSize = fontSize;
    }

    public boolean isArchiveChats() {
        return archiveChats;
    }

    public void setArchiveChats(boolean archiveChats) {
        this.archiveChats = archiveChats;
    }

    public boolean isBlockUnknown() {
        return blockUnknown;
    }

    public void setBlockUnknown(boolean blockUnknown) {
        this.blockUnknown = blockUnknown;
    }
}

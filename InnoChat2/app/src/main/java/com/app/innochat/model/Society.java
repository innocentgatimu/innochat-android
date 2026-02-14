package com.app.innochat.model;

ublic class Society {
    private String id;
    private String name;
    private String description;
    private String imageUrl;
    private String ownerId;
    private Date creationDate;
    private int memberCount;
    private List<String> interests;
    private boolean isPrivate;

    // Constructor, getters and setters
    public Society() {
        // Empty constructor needed for Firebase
    }

    public Society(String id, String name, String description, String imageUrl,
                   String ownerId, Date creationDate, int memberCount,
                   List<String> interests, boolean isPrivate) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
        this.ownerId = ownerId;
        this.creationDate = creationDate;
        this.memberCount = memberCount;
        this.interests = interests;
        this.isPrivate = isPrivate;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public int getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
    }

    public List<String> getInterests() {
        return interests;
    }

    public void setInterests(List<String> interests) {
        this.interests = interests;
    }

    public boolean isPrivate() {
        return isPrivate;
    }

    public void setPrivate(boolean isPrivate) {
        this.isPrivate = isPrivate;
    }
}

package com.app.innochat.model;
public class DailyDropSettings {
    private boolean allowComments;
    private boolean allowSharing;
    private boolean notifyOnLikes;
    private boolean notifyOnComments;
    private boolean autoArchiveAfterDay;
    private boolean privateDrops;

    // Constructor, getters and setters
    public DailyDropSettings() {
        // Empty constructor needed for Firebase
    }

    public DailyDropSettings(boolean allowComments, boolean allowSharing,
                             boolean notifyOnLikes, boolean notifyOnComments,
                             boolean autoArchiveAfterDay, boolean privateDrops) {
        this.allowComments = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProfilePicUrl() {
        return profilePicUrl;
    }

    public void setProfilePicUrl(String profilePicUrl) {
        this.profilePicUrl = profilePicUrl;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Date getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(Date joinDate) {
        this.joinDate = joinDate;
    }

    public List<String> getInterests() {
        return interests;
    }

    public void setInterests(List<String> interests) {
        this.interests = interests;
    }

    public int getFollowersCount() {
        return followersCount;
    }

    public void setFollowersCount(int followersCount) {
        this.followersCount = followersCount;
    }

    public int getFollowingCount() {
        return followingCount;
    }

    public void setFollowingCount(int followingCount) {
        this.followingCount = followingCount;
    }
}

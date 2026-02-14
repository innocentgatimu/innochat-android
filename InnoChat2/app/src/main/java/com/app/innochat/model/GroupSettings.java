package com.app.innochat.model;

public class GroupSettings {
    private boolean allowAddByAnyone;
    private boolean allowMessagesFromNonMembers;
    private boolean notifyNewMembers;
    private boolean adminOnlyEditing;
    private int defaultMemberPermissions;

    // Constructor, getters and setters
    public GroupSettings() {
        // Empty constructor needed for Firebase
    }

    public GroupSettings(boolean allowAddByAnyone, boolean allowMessagesFromNonMembers,
                         boolean notifyNewMembers, boolean adminOnlyEditing,
                         int defaultMemberPermissions) {
        this.allowAddByAnyone = allowAddByAnyone;
        this.allowMessagesFromNonMembers = allowMessagesFromNonMembers;
        this.notifyNewMembers = notifyNewMembers;
        this.adminOnlyEditing = adminOnlyEditing;
        this.defaultMemberPermissions = defaultMemberPermissions;
    }

    // Getters and setters
    public boolean isAllowAddByAnyone() {
        return allowAddByAnyone;
    }

    public void setAllowAddByAnyone(boolean allowAddByAnyone) {
        this.allowAddByAnyone = allowAddByAnyone;
    }

    public boolean isAllowMessagesFromNonMembers() {
        return allowMessagesFromNonMembers;
    }

    public void setAllowMessagesFromNonMembers(boolean allowMessagesFromNonMembers) {
        this.allowMessagesFromNonMembers = allowMessagesFromNonMembers;
    }

    public boolean isNotifyNewMembers() {
        return notifyNewMembers;
    }

    public void setNotifyNewMembers(boolean notifyNewMembers) {
        this.notifyNewMembers = notifyNewMembers;
    }

    public boolean isAdminOnlyEditing() {
        return adminOnlyEditing;
    }

    public void setAdminOnlyEditing(boolean adminOnlyEditing) {
        this.adminOnlyEditing = adminOnlyEditing;
    }

    public int getDefaultMemberPermissions() {
        return defaultMemberPermissions;
    }

    public void setDefaultMemberPermissions(int defaultMemberPermissions) {
        this.defaultMemberPermissions = defaultMemberPermissions;
    }
}


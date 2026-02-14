package com.app.innochat.statemanagement;


import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Main state management class using the Singleton pattern
 * to ensure a single source of truth across the application
 */
public class AppStateManager {
    // Singleton instance
    private static AppStateManager instance;

    // State containers
    private final UserState userState;
    private final ChatState chatState;
    private final GroupState groupState;
    private final SocietyState societyState;
    private final DailyDropState dailyDropState;
    private final SettingsState settingsState;
    private final MediaState mediaState;

    // Listeners for state changes
    private final List<StateChangeListener> stateChangeListeners;

    // Private constructor to enforce singleton pattern
    private AppStateManager() {
        userState = new UserState();
        chatState = new ChatState();
        groupState = new GroupState();
        societyState = new SocietyState();
        dailyDropState = new DailyDropState();
        settingsState = new SettingsState();
        mediaState = new MediaState();
        stateChangeListeners = new CopyOnWriteArrayList<>();
    }

    /**
     * Get the singleton instance of AppStateManager
     */
    public static synchronized AppStateManager getInstance() {
        if (instance == null) {
            instance = new AppStateManager();
        }
        return instance;
    }

    /**
     * Reset the state manager for testing or logout scenarios
     */
    public static synchronized void reset() {
        instance = null;
    }

    // Getters for state containers
    public UserState getUserState() {
        return userState;
    }

    public ChatState getChatState() {
        return chatState;
    }

    public GroupState getGroupState() {
        return groupState;
    }

    public SocietyState getSocietyState() {
        return societyState;
    }

    public DailyDropState getDailyDropState() {
        return dailyDropState;
    }

    public SettingsState getSettingsState() {
        return settingsState;
    }

    public MediaState getMediaState() {
        return mediaState;
    }

    /**
     * Add a listener for state changes
     */
    public void addStateChangeListener(StateChangeListener listener) {
        if (!stateChangeListeners.contains(listener)) {
            stateChangeListeners.add(listener);
        }
    }

    /**
     * Remove a state change listener
     */
    public void removeStateChangeListener(StateChangeListener listener) {
        stateChangeListeners.remove(listener);
    }

    /**
     * Notify all listeners about a state change
     */
    void notifyStateChange(StateType stateType, Object data) {
        for (StateChangeListener listener : stateChangeListeners) {
            listener.onStateChanged(stateType, data);
        }
    }

    /**
     * Save current application state to persistent storage
     */
    public void saveState(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("app_state", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        userState.saveToPrefs(editor);
        chatState.saveToPrefs(editor);
        groupState.saveToPrefs(editor);
        societyState.saveToPrefs(editor);
        dailyDropState.saveToPrefs(editor);
        settingsState.saveToPrefs(editor);
        mediaState.saveToPrefs(editor);

        editor.apply();
    }

    /**
     * Load application state from persistent storage
     */
    public void loadState(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("app_state", Context.MODE_PRIVATE);

        userState.loadFromPrefs(prefs);
        chatState.loadFromPrefs(prefs);
        groupState.loadFromPrefs(prefs);
        societyState.loadFromPrefs(prefs);
        dailyDropState.loadFromPrefs(prefs);
        settingsState.loadFromPrefs(prefs);
        mediaState.loadFromPrefs(prefs);
    }

    /**
     * Clear all application state (for logout)
     */
    public void clearState(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("app_state", Context.MODE_PRIVATE);
        prefs.edit().clear().apply();

        userState.clear();
        chatState.clear();
        groupState.clear();
        societyState.clear();
        dailyDropState.clear();
        settingsState.clear();
        mediaState.clear();
    }
}

/**
 * Enum to identify different state types
 */
enum StateType {
    USER,
    CHAT,
    GROUP,
    SOCIETY,
    DAILY_DROP,
    SETTINGS,
    MEDIA
}

/**
 * Interface for state change listeners
 */
interface StateChangeListener {
    void onStateChanged(StateType stateType, Object data);
}

/**
 * Base class for all state containers with common functionality
 */
abstract class BaseState {
    // Method to save state to SharedPreferences
    abstract void saveToPrefs(SharedPreferences.Editor editor);

    // Method to load state from SharedPreferences
    abstract void loadFromPrefs(SharedPreferences prefs);

    // Method to clear state
    abstract void clear();
}

/**
 * User state container
 */
class UserState extends BaseState {
    private String userId;
    private String username;
    private String email;
    private String profilePicUrl;
    private boolean isLoggedIn;
    private Map<String, String> userMetadata;

    public UserState() {
        userMetadata = new HashMap<>();
        clear();
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
        AppStateManager.getInstance().notifyStateChange(StateType.USER, this);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
        AppStateManager.getInstance().notifyStateChange(StateType.USER, this);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
        AppStateManager.getInstance().notifyStateChange(StateType.USER, this);
    }

    public String getProfilePicUrl() {
        return profilePicUrl;
    }

    public void setProfilePicUrl(String profilePicUrl) {
        this.profilePicUrl = profilePicUrl;
        AppStateManager.getInstance().notifyStateChange(StateType.USER, this);
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public void setLoggedIn(boolean loggedIn) {
        isLoggedIn = loggedIn;
        AppStateManager.getInstance().notifyStateChange(StateType.USER, this);
    }

    public Map<String, String> getUserMetadata() {
        return new HashMap<>(userMetadata);
    }

    public void setUserMetadata(Map<String, String> metadata) {
        this.userMetadata = new HashMap<>(metadata);
        AppStateManager.getInstance().notifyStateChange(StateType.USER, this);
    }

    public void addUserMetadata(String key, String value) {
        this.userMetadata.put(key, value);
        AppStateManager.getInstance().notifyStateChange(StateType.USER, this);
    }

    @Override
    void saveToPrefs(SharedPreferences.Editor editor) {
        editor.putString("user_id", userId);
        editor.putString("username", username);
        editor.putString("email", email);
        editor.putString("profile_pic_url", profilePicUrl);
        editor.putBoolean("is_logged_in", isLoggedIn);

        // Save metadata
        Set<String> keySet = new HashSet<>(userMetadata.keySet());
        editor.putStringSet("user_metadata_keys", keySet);

        for (String key : userMetadata.keySet()) {
            editor.putString("user_metadata_" + key, userMetadata.get(key));
        }
    }

    @Override
    void loadFromPrefs(SharedPreferences prefs) {
        userId = prefs.getString("user_id", "");
        username = prefs.getString("username", "");
        email = prefs.getString("email", "");
        profilePicUrl = prefs.getString("profile_pic_url", "");
        isLoggedIn = prefs.getBoolean("is_logged_in", false);

        // Load metadata
        Set<String> keySet = prefs.getStringSet("user_metadata_keys", new HashSet<>());
        userMetadata.clear();

        for (String key : keySet) {
            String value = prefs.getString("user_metadata_" + key, "");
            userMetadata.put(key, value);
        }
    }

    @Override
    void clear() {
        userId = "";
        username = "";
        email = "";
        profilePicUrl = "";
        isLoggedIn = false;
        userMetadata.clear();
    }
}

/**
 * Chat state container
 */
class ChatState extends BaseState {
    private final Map<String, List<ChatMessage>> chatMessages;
    private final Set<String> activeChats;
    private String currentChatId;

    public ChatState() {
        chatMessages = new HashMap<>();
        activeChats = new HashSet<>();
        clear();
    }

    public void addMessage(String chatId, ChatMessage message) {
        if (!chatMessages.containsKey(chatId)) {
            chatMessages.put(chatId, new ArrayList<>());
        }
        chatMessages.get(chatId).add(message);

        if (!activeChats.contains(chatId)) {
            activeChats.add(chatId);
        }

        AppStateManager.getInstance().notifyStateChange(StateType.CHAT, this);
    }

    public List<ChatMessage> getMessagesForChat(String chatId) {
        if (!chatMessages.containsKey(chatId)) {
            return new ArrayList<>();
        }
        return new ArrayList<>(chatMessages.get(chatId));
    }

    public Set<String> getActiveChats() {
        return new HashSet<>(activeChats);
    }

    public String getCurrentChatId() {
        return currentChatId;
    }

    public void setCurrentChatId(String chatId) {
        this.currentChatId = chatId;
        AppStateManager.getInstance().notifyStateChange(StateType.CHAT, this);
    }

    @Override
    void saveToPrefs(SharedPreferences.Editor editor) {
        // For demonstration purposes, we'll just save the active chats and current chat
        // In a real app, you'd want to use a database for chat messages
        editor.putStringSet("active_chats", activeChats);
        editor.putString("current_chat_id", currentChatId);
    }

    @Override
    void loadFromPrefs(SharedPreferences prefs) {
        Set<String> savedActiveChats = prefs.getStringSet("active_chats", new HashSet<>());
        activeChats.clear();
        activeChats.addAll(savedActiveChats);

        currentChatId = prefs.getString("current_chat_id", "");
    }

    @Override
    void clear() {
        chatMessages.clear();
        activeChats.clear();
        currentChatId = "";
    }

    // Inner class to represent a chat message
    public static class ChatMessage {
        private final String messageId;
        private final String senderId;
        private final String content;
        private final long timestamp;
        private final boolean isRead;

        public ChatMessage(String messageId, String senderId, String content, long timestamp, boolean isRead) {
            this.messageId = messageId;
            this.senderId = senderId;
            this.content = content;
            this.timestamp = timestamp;
            this.isRead = isRead;
        }

        public String getMessageId() {
            return messageId;
        }

        public String getSenderId() {
            return senderId;
        }

        public String getContent() {
            return content;
        }

        public long getTimestamp() {
            return timestamp;
        }

        public boolean isRead() {
            return isRead;
        }
    }
}

/**
 * Group state container
 */
class GroupState extends BaseState {
    private Map<String, GroupInfo> groups;
    private Set<String> joinedGroupIds;
    private String currentGroupId;

    public GroupState() {
        groups = new HashMap<>();
        joinedGroupIds = new HashSet<>();
        clear();
    }

    public Map<String, GroupInfo> getGroups() {
        return new HashMap<>(groups);
    }

    public void addGroup(String groupId, GroupInfo groupInfo) {
        groups.put(groupId, groupInfo);
        AppStateManager.getInstance().notifyStateChange(StateType.GROUP, this);
    }

    public GroupInfo getGroupInfo(String groupId) {
        return groups.get(groupId);
    }

    public Set<String> getJoinedGroupIds() {
        return new HashSet<>(joinedGroupIds);
    }

    public void joinGroup(String groupId) {
        joinedGroupIds.add(groupId);
        AppStateManager.getInstance().notifyStateChange(StateType.GROUP, this);
    }

    public void leaveGroup(String groupId) {
        joinedGroupIds.remove(groupId);
        AppStateManager.getInstance().notifyStateChange(StateType.GROUP, this);
    }

    public String getCurrentGroupId() {
        return currentGroupId;
    }

    public void setCurrentGroupId(String groupId) {
        this.currentGroupId = groupId;
        AppStateManager.getInstance().notifyStateChange(StateType.GROUP, this);
    }

    @Override
    void saveToPrefs(SharedPreferences.Editor editor) {
        // Save joined groups
        editor.putStringSet("joined_group_ids", joinedGroupIds);
        editor.putString("current_group_id", currentGroupId);

        // Save basic group info
        Set<String> groupIds = groups.keySet();
        editor.putStringSet("group_ids", groupIds);

        for (String groupId : groupIds) {
            GroupInfo info = groups.get(groupId);
            editor.putString("group_" + groupId + "_name", info.getName());
            editor.putString("group_" + groupId + "_description", info.getDescription());
        }
    }

    @Override
    void loadFromPrefs(SharedPreferences prefs) {
        joinedGroupIds = new HashSet<>(prefs.getStringSet("joined_group_ids", new HashSet<>()));
        currentGroupId = prefs.getString("current_group_id", "");

        // Load basic group info
        Set<String> groupIds = prefs.getStringSet("group_ids", new HashSet<>());
        groups.clear();

        for (String groupId : groupIds) {
            String name = prefs.getString("group_" + groupId + "_name", "");
            String description = prefs.getString("group_" + groupId + "_description", "");
            groups.put(groupId, new GroupInfo(name, description));
        }
    }

    @Override
    void clear() {
        groups.clear();
        joinedGroupIds.clear();
        currentGroupId = "";
    }

    // Inner class to represent group information
    public static class GroupInfo {
        private final String name;
        private final String description;

        public GroupInfo(String name, String description) {
            this.name = name;
            this.description = description;
        }

        public String getName() {
            return name;
        }

        public String getDescription() {
            return description;
        }
    }
}

/**
 * Society state container
 */
class SocietyState extends BaseState {
    private Map<String, SocietyInfo> societies;
    private Set<String> joinedSocietyIds;
    private String currentSocietyId;

    public SocietyState() {
        societies = new HashMap<>();
        joinedSocietyIds = new HashSet<>();
        clear();
    }

    public Map<String, SocietyInfo> getSocieties() {
        return new HashMap<>(societies);
    }

    public void addSociety(String societyId, SocietyInfo societyInfo) {
        societies.put(societyId, societyInfo);
        AppStateManager.getInstance().notifyStateChange(StateType.SOCIETY, this);
    }

    public SocietyInfo getSocietyInfo(String societyId) {
        return societies.get(societyId);
    }

    public Set<String> getJoinedSocietyIds() {
        return new HashSet<>(joinedSocietyIds);
    }

    public void joinSociety(String societyId) {
        joinedSocietyIds.add(societyId);
        AppStateManager.getInstance().notifyStateChange(StateType.SOCIETY, this);
    }

    public void leaveSociety(String societyId) {
        joinedSocietyIds.remove(societyId);
        AppStateManager.getInstance().notifyStateChange(StateType.SOCIETY, this);
    }

    public String getCurrentSocietyId() {
        return currentSocietyId;
    }

    public void setCurrentSocietyId(String societyId) {
        this.currentSocietyId = societyId;
        AppStateManager.getInstance().notifyStateChange(StateType.SOCIETY, this);
    }

    @Override
    void saveToPrefs(SharedPreferences.Editor editor) {
        // Save joined societies
        editor.putStringSet("joined_society_ids", joinedSocietyIds);
        editor.putString("current_society_id", currentSocietyId);

        // Save basic society info
        Set<String> societyIds = societies.keySet();
        editor.putStringSet("society_ids", societyIds);

        for (String societyId : societyIds) {
            SocietyInfo info = societies.get(societyId);
            editor.putString("society_" + societyId + "_name", info.getName());
            editor.putString("society_" + societyId + "_description", info.getDescription());
            editor.putString("society_" + societyId + "_category", info.getCategory());
        }
    }

    @Override
    void loadFromPrefs(SharedPreferences prefs) {
        joinedSocietyIds = new HashSet<>(prefs.getStringSet("joined_society_ids", new HashSet<>()));
        currentSocietyId = prefs.getString("current_society_id", "");

        // Load basic society info
        Set<String> societyIds = prefs.getStringSet("society_ids", new HashSet<>());
        societies.clear();

        for (String societyId : societyIds) {
            String name = prefs.getString("society_" + societyId + "_name", "");
            String description = prefs.getString("society_" + societyId + "_description", "");
            String category = prefs.getString("society_" + societyId + "_category", "");
            societies.put(societyId, new SocietyInfo(name, description, category));
        }
    }

    @Override
    void clear() {
        societies.clear();
        joinedSocietyIds.clear();
        currentSocietyId = "";
    }

    // Inner class to represent society information
    public static class SocietyInfo {
        private final String name;
        private final String description;
        private final String category;

        public SocietyInfo(String name, String description, String category) {
            this.name = name;
            this.description = description;
            this.category = category;
        }

        public String getName() {
            return name;
        }

        public String getDescription() {
            return description;
        }

        public String getCategory() {
            return category;
        }
    }
}

/**
 * Daily Drop state container
 */
class DailyDropState extends BaseState {
    private List<DailyDropItem> dailyDropItems;
    private Set<String> viewedDropIds;
    private boolean notificationsEnabled;

    public DailyDropState() {
        dailyDropItems = new ArrayList<>();
        viewedDropIds = new HashSet<>();
        clear();
    }

    public List<DailyDropItem> getDailyDropItems() {
        return new ArrayList<>(dailyDropItems);
    }

    public void setDailyDropItems(List<DailyDropItem> items) {
        this.dailyDropItems = new ArrayList<>(items);
        AppStateManager.getInstance().notifyStateChange(StateType.DAILY_DROP, this);
    }

    public void addDailyDropItem(DailyDropItem item) {
        this.dailyDropItems.add(item);
        AppStateManager.getInstance().notifyStateChange(StateType.DAILY_DROP, this);
    }

    public Set<String> getViewedDropIds() {
        return new HashSet<>(viewedDropIds);
    }

    public void markDropAsViewed(String dropId) {
        viewedDropIds.add(dropId);
        AppStateManager.getInstance().notifyStateChange(StateType.DAILY_DROP, this);
    }

    public boolean areNotificationsEnabled() {
        return notificationsEnabled;
    }

    public void setNotificationsEnabled(boolean enabled) {
        this.notificationsEnabled = enabled;
        AppStateManager.getInstance().notifyStateChange(StateType.DAILY_DROP, this);
    }

    @Override
    void saveToPrefs(SharedPreferences.Editor editor) {
        // Save viewed drops
        editor.putStringSet("viewed_drop_ids", viewedDropIds);
        editor.putBoolean("daily_drop_notifications_enabled", notificationsEnabled);

        // Save current drops (basic info only)
        editor.putInt("daily_drop_items_count", dailyDropItems.size());

        for (int i = 0; i < dailyDropItems.size(); i++) {
            DailyDropItem item = dailyDropItems.get(i);
            String prefix = "daily_drop_" + i + "_";

            editor.putString(prefix + "id", item.getId());
            editor.putString(prefix + "title", item.getTitle());
            editor.putString(prefix + "content", item.getContent());
            editor.putLong(prefix + "timestamp", item.getTimestamp());
        }
    }

    @Override
    void loadFromPrefs(SharedPreferences prefs) {
        viewedDropIds = new HashSet<>(prefs.getStringSet("viewed_drop_ids", new HashSet<>()));
        notificationsEnabled = prefs.getBoolean("daily_drop_notifications_enabled", true);

        // Load drops
        int count = prefs.getInt("daily_drop_items_count", 0);
        dailyDropItems.clear();

        for (int i = 0; i < count; i++) {
            String prefix = "daily_drop_" + i + "_";

            String id = prefs.getString(prefix + "id", "");
            String title = prefs.getString(prefix + "title", "");
            String content = prefs.getString(prefix + "content", "");
            long timestamp = prefs.getLong(prefix + "timestamp", 0);

            dailyDropItems.add(new DailyDropItem(id, title, content, timestamp));
        }
    }

    @Override
    void clear() {
        dailyDropItems.clear();
        viewedDropIds.clear();
        notificationsEnabled = true;
    }

    // Inner class to represent a daily drop item
    public static class DailyDropItem {
        private final String id;
        private final String title;
        private final String content;
        private final long timestamp;

        public DailyDropItem(String id, String title, String content, long timestamp) {
            this.id = id;
            this.title = title;
            this.content = content;
            this.timestamp = timestamp;
        }

        public String getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public String getContent() {
            return content;
        }

        public long getTimestamp() {
            return timestamp;
        }
    }
}

/**
 * Settings state container
 */
class SettingsState extends BaseState {
    private boolean darkModeEnabled;
    private String languageCode;
    private boolean notificationsEnabled;
    private int notificationFrequency;
    private boolean locationSharingEnabled;
    private final Map<String, String> additionalSettings;

    public SettingsState() {
        additionalSettings = new HashMap<>();
        clear();
    }

    public boolean isDarkModeEnabled() {
        return darkModeEnabled;
    }

    public void setDarkModeEnabled(boolean darkModeEnabled) {
        this.darkModeEnabled = darkModeEnabled;
        AppStateManager.getInstance().notifyStateChange(StateType.SETTINGS, this);
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
        AppStateManager.getInstance().notifyStateChange(StateType.SETTINGS, this);
    }

    public boolean areNotificationsEnabled() {
        return notificationsEnabled;
    }

    public void setNotificationsEnabled(boolean enabled) {
        this.notificationsEnabled = enabled;
        AppStateManager.getInstance().notifyStateChange(StateType.SETTINGS, this);
    }

    public int getNotificationFrequency() {
        return notificationFrequency;
    }

    public void setNotificationFrequency(int frequency) {
        this.notificationFrequency = frequency;
        AppStateManager.getInstance().notifyStateChange(StateType.SETTINGS, this);
    }

    public boolean isLocationSharingEnabled() {
        return locationSharingEnabled;
    }

    public void setLocationSharingEnabled(boolean enabled) {
        this.locationSharingEnabled = enabled;
        AppStateManager.getInstance().notifyStateChange(StateType.SETTINGS, this);
    }

    public Map<String, String> getAdditionalSettings() {
        return new HashMap<>(additionalSettings);
    }

    public void setSetting(String key, String value) {
        additionalSettings.put(key, value);
        AppStateManager.getInstance().notifyStateChange(StateType.SETTINGS, this);
    }

    public String getSetting(String key, String defaultValue) {
        return additionalSettings.getOrDefault(key, defaultValue);
    }

    @Override
    void saveToPrefs(SharedPreferences.Editor editor) {
        editor.putBoolean("dark_mode_enabled", darkModeEnabled);
        editor.putString("language_code", languageCode);
        editor.putBoolean("notifications_enabled", notificationsEnabled);
        editor.putInt("notification_frequency", notificationFrequency);
        editor.putBoolean("location_sharing_enabled", locationSharingEnabled);

        // Save additional settings
        Set<String> keySet = additionalSettings.keySet();
        editor.putStringSet("additional_settings_keys", keySet);

        for (String key : keySet) {
            editor.putString("additional_setting_" + key, additionalSettings.get(key));
        }
    }

    @Override
    void loadFromPrefs(SharedPreferences prefs) {
        darkModeEnabled = prefs.getBoolean("dark_mode_enabled", false);
        languageCode = prefs.getString("language_code", "en");
        notificationsEnabled = prefs.getBoolean("notifications_enabled", true);
        notificationFrequency = prefs.getInt("notification_frequency", 1);
        locationSharingEnabled = prefs.getBoolean("location_sharing_enabled", false);

        // Load additional settings
        Set<String> keySet = prefs.getStringSet("additional_settings_keys", new HashSet<>());
        additionalSettings.clear();

        for (String key : keySet) {
            String value = prefs.getString("additional_setting_" + key, "");
            additionalSettings.put(key, value);
        }
    }

    @Override
    void clear() {
        darkModeEnabled = false;
        languageCode = "en";
        notificationsEnabled = true;
        notificationFrequency = 1;
        locationSharingEnabled = false;
        additionalSettings.clear();
    }
}

/**
 * Media state container
 */
public class MediaState extends BaseState {
    private final Map<String, MediaItem> mediaItems;
    private final Set<String> favoriteMediaIds;
    private final Map<String, List<String>> albumMediaMap;

    public MediaState() {
        mediaItems = new HashMap<>();
        favoriteMediaIds = new HashSet<>();
        albumMediaMap = new HashMap<>();
        clear();
    }

    public Map<String, MediaItem> getAllMedia() {
        return new HashMap<>(mediaItems);
    }

    public void addMediaItem(MediaItem item) {
        mediaItems.put(item.getId(), item);
        AppStateManager.getInstance().notifyStateChange(StateType.MEDIA, this);
    }

    public MediaItem getMediaItem(String id) {
        return mediaItems.get(id);
    }

    public void removeMediaItem(String id) {
        mediaItems.remove(id);
        favoriteMediaIds.remove(id);

        // Remove from albums
        for (String albumId : albumMediaMap.keySet()) {
            List<String> mediaList = albumMediaMap.get(albumId);
            if (mediaList != null) {
                mediaList.remove(id);
            }
        }

        AppStateManager.getInstance().notifyStateChange(StateType.MEDIA, this);
    }

    public void addMediaToFavorites(String id) {
        if (mediaItems.containsKey(id)) {
            favoriteMediaIds.add(id);
            AppStateManager.getInstance().notifyStateChange(StateType.MEDIA, this);
        }
    }

    public void removeMediaFromFavorites(String id) {
        if (favoriteMediaIds.remove(id)) {
            AppStateManager.getInstance().notifyStateChange(StateType.MEDIA, this);
        }
    }

    public Set<String> getFavoriteMediaIds() {
        return new HashSet<>(favoriteMediaIds);
    }

    public void addToAlbum(String albumId, String mediaId) {
        List<String> mediaList = albumMediaMap.getOrDefault(albumId, new ArrayList<>());
        if (!mediaList.contains(mediaId)) {
            mediaList.add(mediaId);
            albumMediaMap.put(albumId, mediaList);
            AppStateManager.getInstance().notifyStateChange(StateType.MEDIA, this);
        }
    }

    public void removeFromAlbum(String albumId, String mediaId) {
        List<String> mediaList = albumMediaMap.get(albumId);
        if (mediaList != null && mediaList.remove(mediaId)) {
            AppStateManager.getInstance().notifyStateChange(StateType.MEDIA, this);
        }
    }

    public List<String> getAlbumMedia(String albumId) {
        return albumMediaMap.getOrDefault(albumId, new ArrayList<>());
    }

    public void clear() {
        mediaItems.clear();
        favoriteMediaIds.clear();
        albumMediaMap.clear();
    }
}


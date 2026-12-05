package com.alfadesk.artdroid.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.alfadesk.artdroid.model.DesktopItem;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ConfigManager {
    private static final String PREF_NAME = "artdroid_config_v1";
    private static final String KEY_DESKTOP_ITEMS = "desktop_items";
    private static final String KEY_DESKTOP_BACKUP = "desktop_items_backup";
    private static final String KEY_PINNED_APPS = "pinned_apps";
    private static final String KEY_RECENT_FILES = "recent_files";
    private static final String KEY_APP_LAUNCH_COUNTS = "app_launch_counts";
    private static final String KEY_CUSTOM_ICONS = "custom_icons";
    private static final String KEY_BOOKMARKS = "browser_bookmarks";
    private static final String KEY_HISTORY = "browser_history";
    private static final String KEY_NOTES = "notes_json";
    private static final String KEY_CALENDAR_EVENTS = "calendar_events";
    private static final String KEY_THEME_MODE = "theme_mode"; // 0=system, 1=light, 2=dark
    private static final String KEY_WALLPAPER = "wallpaper_key";
    private static final String KEY_WALLPAPER_URI = "wallpaper_uri";
    private static final String KEY_ICON_SIZE = "icon_size"; // 0=small, 1=medium, 2=large
    private static final String KEY_TASKBAR_CENTER = "taskbar_center";
    private static final String KEY_REDUCE_ANIM = "reduce_animations";
    private static final String KEY_LOW_RAM = "low_ram_mode";
    private static final String KEY_USER_NAME = "user_profile_name";
    private static final String KEY_WORKSPACE_COUNT = "workspace_count";
    private static final String KEY_ACTIVE_WORKSPACE = "active_workspace";
    private static final String KEY_INITIALIZED = "desktop_initialized";

    private final SharedPreferences prefs;

    public ConfigManager(Context context) {
        this.prefs = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean isInitialized() {
        return prefs.getBoolean(KEY_INITIALIZED, false);
    }

    public void setInitialized(boolean initialized) {
        prefs.edit().putBoolean(KEY_INITIALIZED, initialized).apply();
    }

    public List<DesktopItem> loadDesktopItems() {
        List<DesktopItem> list = new ArrayList<>();
        String raw = prefs.getString(KEY_DESKTOP_ITEMS, "[]");
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.optJSONObject(i);
                if (obj != null) {
                    list.add(DesktopItem.fromJson(obj));
                }
            }
        } catch (JSONException ignored) {
        }
        return list;
    }

    public void saveDesktopItems(List<DesktopItem> items) {
        JSONArray arr = new JSONArray();
        for (DesktopItem item : items) {
            try {
                arr.put(item.toJson());
            } catch (JSONException ignored) {
            }
        }
        prefs.edit().putString(KEY_DESKTOP_ITEMS, arr.toString()).apply();
    }

    public boolean backupDesktopLayout() {
        String current = prefs.getString(KEY_DESKTOP_ITEMS, "");
        if (current.isEmpty()) return false;
        prefs.edit().putString(KEY_DESKTOP_BACKUP, current).apply();
        return true;
    }

    public boolean restoreDesktopLayout() {
        String backup = prefs.getString(KEY_DESKTOP_BACKUP, "");
        if (backup.isEmpty()) return false;
        prefs.edit().putString(KEY_DESKTOP_ITEMS, backup).apply();
        return true;
    }

    public List<String> getPinnedApps() {
        List<String> out = new ArrayList<>();
        String raw = prefs.getString(KEY_PINNED_APPS, "");
        if (raw.isEmpty()) {
            out.add("builtin:file_manager");
            out.add("builtin:browser");
            out.add("builtin:notes");
            out.add("builtin:calculator");
            out.add("builtin:photos");
            out.add("builtin:music");
            out.add("builtin:settings");
            return out;
        }
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                out.add(arr.optString(i));
            }
        } catch (JSONException ignored) {
        }
        return out;
    }

    public void savePinnedApps(List<String> keys) {
        JSONArray arr = new JSONArray();
        for (String k : keys) arr.put(k);
        prefs.edit().putString(KEY_PINNED_APPS, arr.toString()).apply();
    }

    public void togglePinnedApp(String key) {
        List<String> list = getPinnedApps();
        if (list.contains(key)) {
            list.remove(key);
        } else {
            list.add(key);
        }
        savePinnedApps(list);
    }

    public void addRecentFile(String path) {
        if (path == null || path.isEmpty()) return;
        List<String> recents = getRecentFiles();
        recents.remove(path);
        recents.add(0, path);
        if (recents.size() > 12) {
            recents = recents.subList(0, 12);
        }
        JSONArray arr = new JSONArray();
        for (String r : recents) arr.put(r);
        prefs.edit().putString(KEY_RECENT_FILES, arr.toString()).apply();
    }

    public List<String> getRecentFiles() {
        List<String> out = new ArrayList<>();
        String raw = prefs.getString(KEY_RECENT_FILES, "[]");
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                out.add(arr.optString(i));
            }
        } catch (JSONException ignored) {
        }
        return out;
    }

    public void incrementLaunchCount(String appKey) {
        try {
            JSONObject obj = new JSONObject(prefs.getString(KEY_APP_LAUNCH_COUNTS, "{}"));
            obj.put(appKey, obj.optInt(appKey, 0) + 1);
            prefs.edit().putString(KEY_APP_LAUNCH_COUNTS, obj.toString()).apply();
        } catch (JSONException ignored) {
        }
    }

    public int getLaunchCount(String appKey) {
        try {
            JSONObject obj = new JSONObject(prefs.getString(KEY_APP_LAUNCH_COUNTS, "{}"));
            return obj.optInt(appKey, 0);
        } catch (JSONException e) {
            return 0;
        }
    }

    public void setCustomIconUri(String appKey, String uri) {
        try {
            JSONObject obj = new JSONObject(prefs.getString(KEY_CUSTOM_ICONS, "{}"));
            if (uri == null || uri.isEmpty()) obj.remove(appKey);
            else obj.put(appKey, uri);
            prefs.edit().putString(KEY_CUSTOM_ICONS, obj.toString()).apply();
        } catch (JSONException ignored) {
        }
    }

    public String getCustomIconUri(String appKey) {
        try {
            JSONObject obj = new JSONObject(prefs.getString(KEY_CUSTOM_ICONS, "{}"));
            return obj.optString(appKey, "");
        } catch (JSONException e) {
            return "";
        }
    }

    public JSONArray getBookmarks() {
        try {
            return new JSONArray(prefs.getString(KEY_BOOKMARKS, "[]"));
        } catch (JSONException e) {
            return new JSONArray();
        }
    }

    public void saveBookmarks(JSONArray arr) {
        prefs.edit().putString(KEY_BOOKMARKS, arr.toString()).apply();
    }

    public JSONArray getBrowserHistory() {
        try {
            return new JSONArray(prefs.getString(KEY_HISTORY, "[]"));
        } catch (JSONException e) {
            return new JSONArray();
        }
    }

    public void addBrowserHistory(String title, String url) {
        JSONArray arr = getBrowserHistory();
        JSONArray next = new JSONArray();
        try {
            JSONObject item = new JSONObject();
            item.put("title", title != null ? title : url);
            item.put("url", url);
            item.put("time", System.currentTimeMillis());
            next.put(item);
            for (int i = 0; i < Math.min(arr.length(), 49); i++) {
                next.put(arr.get(i));
            }
            prefs.edit().putString(KEY_HISTORY, next.toString()).apply();
        } catch (JSONException ignored) {
        }
    }

    public String getNotesJson() {
        return prefs.getString(KEY_NOTES, "[]");
    }

    public void saveNotesJson(String json) {
        prefs.edit().putString(KEY_NOTES, json).apply();
    }

    public JSONObject getCalendarEvents() {
        try {
            return new JSONObject(prefs.getString(KEY_CALENDAR_EVENTS, "{}"));
        } catch (JSONException e) {
            return new JSONObject();
        }
    }

    public void saveCalendarEvents(JSONObject obj) {
        prefs.edit().putString(KEY_CALENDAR_EVENTS, obj.toString()).apply();
    }

    public int getThemeMode() { return prefs.getInt(KEY_THEME_MODE, 0); }
    public void setThemeMode(int mode) { prefs.edit().putInt(KEY_THEME_MODE, mode).apply(); }

    public String getWallpaperKey() { return prefs.getString(KEY_WALLPAPER, "bloom"); }
    public void setWallpaperKey(String key) { prefs.edit().putString(KEY_WALLPAPER, key).apply(); }

    public String getWallpaperUri() { return prefs.getString(KEY_WALLPAPER_URI, ""); }
    public void setWallpaperUri(String uri) { prefs.edit().putString(KEY_WALLPAPER_URI, uri).apply(); }

    public int getIconSizeMode() { return prefs.getInt(KEY_ICON_SIZE, 1); }
    public void setIconSizeMode(int size) { prefs.edit().putInt(KEY_ICON_SIZE, size).apply(); }

    public boolean isTaskbarCentered() { return prefs.getBoolean(KEY_TASKBAR_CENTER, true); }
    public void setTaskbarCentered(boolean centered) { prefs.edit().putBoolean(KEY_TASKBAR_CENTER, centered).apply(); }

    public boolean isReduceAnimations() { return prefs.getBoolean(KEY_REDUCE_ANIM, false); }
    public void setReduceAnimations(boolean reduce) { prefs.edit().putBoolean(KEY_REDUCE_ANIM, reduce).apply(); }

    public boolean isLowRamMode(Context context) {
        if (prefs.contains(KEY_LOW_RAM)) {
            return prefs.getBoolean(KEY_LOW_RAM, false);
        }
        android.app.ActivityManager am = (android.app.ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        return am != null && am.isLowRamDevice();
    }

    public void setLowRamMode(boolean enabled) {
        prefs.edit().putBoolean(KEY_LOW_RAM, enabled).apply();
    }

    public String getUserName() { return prefs.getString(KEY_USER_NAME, "ArtDroid User"); }
    public void setUserName(String name) { prefs.edit().putString(KEY_USER_NAME, name).apply(); }

    public int getWorkspaceCount() { return Math.max(1, prefs.getInt(KEY_WORKSPACE_COUNT, 2)); }
    public void setWorkspaceCount(int count) { prefs.edit().putInt(KEY_WORKSPACE_COUNT, Math.max(1, Math.min(6, count))).apply(); }

    public int getActiveWorkspace() { return prefs.getInt(KEY_ACTIVE_WORKSPACE, 0); }
    public void setActiveWorkspace(int idx) { prefs.edit().putInt(KEY_ACTIVE_WORKSPACE, idx).apply(); }
}

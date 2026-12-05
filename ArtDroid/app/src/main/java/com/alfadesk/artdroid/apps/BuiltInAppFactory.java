package com.alfadesk.artdroid.apps;

import android.content.Context;
import android.view.View;

import com.alfadesk.artdroid.DesktopActivity;

public class BuiltInAppFactory {

    public interface AppHostBridge {
        void openFileInViewer(String viewerKey, String path);
        void requestSafFolder(DesktopActivity.SafFolderCallback cb);
        void applyWallpaperChanged();
    }

    public static String getTitleForKey(String key) {
        if ("file_manager".equals(key)) return "File Manager";
        if ("calculator".equals(key)) return "Calculator";
        if ("notes".equals(key)) return "Notes";
        if ("calendar".equals(key)) return "Calendar";
        if ("clock".equals(key)) return "Clock";
        if ("photos".equals(key)) return "Photos";
        if ("music".equals(key)) return "Music Player";
        if ("video".equals(key)) return "Video Player";
        if ("pdf".equals(key)) return "PDF Viewer";
        if ("text_editor".equals(key)) return "Text Editor";
        return "ArtDroid App";
    }

    public static View createView(Context context, String key, String initialFilePath, AppHostBridge bridge) {
        if ("file_manager".equals(key)) {
            return FileManagerView.create(context, bridge);
        } else if ("calculator".equals(key)) {
            return CalculatorView.create(context);
        } else if ("notes".equals(key)) {
            return NotesView.create(context);
        } else if ("calendar".equals(key)) {
            return CalendarView.create(context);
        } else if ("clock".equals(key)) {
            return ClockView.create(context);
        } else if ("photos".equals(key)) {
            return MediaViewerView.create(context, MediaViewerView.Mode.PHOTOS, initialFilePath, bridge);
        } else if ("music".equals(key)) {
            return MediaViewerView.create(context, MediaViewerView.Mode.MUSIC, initialFilePath, bridge);
        } else if ("video".equals(key)) {
            return MediaViewerView.create(context, MediaViewerView.Mode.VIDEO, initialFilePath, bridge);
        } else if ("pdf".equals(key)) {
            return MediaViewerView.create(context, MediaViewerView.Mode.PDF, initialFilePath, bridge);
        } else {
            return MediaViewerView.create(context, MediaViewerView.Mode.TEXT_EDITOR, initialFilePath, bridge);
        }
    }
}

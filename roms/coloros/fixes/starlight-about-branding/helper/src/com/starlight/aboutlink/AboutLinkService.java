package com.starlight.aboutlink;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.VideoView;

import java.util.ArrayDeque;
import java.util.Deque;

public class AboutLinkService extends AccessibilityService {
    private static final String GITHUB_URL = "https://github.com/starlightmii";
    private static final String SETTINGS_PACKAGE = "com.android.settings";
    private static final String PICKED_ACTION = "com.starlight.aboutlink.VIDEO_PICKED";
    private static final String PREFS = "about_prefs";
    private static final String KEY_URI = "custom_video_uri";
    private static final long CLICK_DEBOUNCE_MS = 1200L;
    private static final long TRIPLE_WINDOW_MS = 900L;

    private long lastOpenAt = 0L;
    private final Deque<Long> bannerClicks = new ArrayDeque<Long>();
    private Rect bannerBounds;
    private VideoView overlay;
    private boolean receiverRegistered = false;

    private final BroadcastReceiver pickedReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            showOverlay();
        }
    };

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        AccessibilityServiceInfo info = getServiceInfo();
        if (info != null) {
            info.eventTypes = AccessibilityEvent.TYPE_VIEW_CLICKED
                    | AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED;
            info.feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC;
            info.flags |= AccessibilityServiceInfo.FLAG_REPORT_VIEW_IDS;
            info.packageNames = null;
            info.notificationTimeout = 50L;
            setServiceInfo(info);
        }
        if (!receiverRegistered) {
            IntentFilter filter = new IntentFilter(PICKED_ACTION);
            try {
                registerReceiver(pickedReceiver, filter);
                receiverRegistered = true;
            } catch (Exception ignored) {
            }
        }
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null) {
            return;
        }
        if (event.getEventType() == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            if (!SETTINGS_PACKAGE.contentEquals(event.getPackageName())) {
                removeOverlay();
            }
            return;
        }
        if (event.getEventType() != AccessibilityEvent.TYPE_VIEW_CLICKED) {
            return;
        }
        if (!SETTINGS_PACKAGE.contentEquals(event.getPackageName())) {
            return;
        }

        CharSequence className = event.getClassName();
        if (className != null && className.toString().endsWith("Button") && isDeveloperButton(event)) {
            long now = SystemClock.uptimeMillis();
            if (now - lastOpenAt >= CLICK_DEBOUNCE_MS) {
                lastOpenAt = now;
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(GITHUB_URL));
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                try {
                    startActivity(intent);
                } catch (Exception ignored) {
                }
            }
            return;
        }

        if (!isBannerNode(event)) {
            return;
        }
        AccessibilityNodeInfo source = event.getSource();
        if (source != null) {
            Rect rect = new Rect();
            source.getBoundsInScreen(rect);
            if (rect.width() > 200 && rect.height() > 100) {
                bannerBounds = rect;
            }
        }
        long now = SystemClock.uptimeMillis();
        while (!bannerClicks.isEmpty() && now - bannerClicks.peekFirst() > TRIPLE_WINDOW_MS) {
            bannerClicks.pollFirst();
        }
        bannerClicks.addLast(now);
        if (bannerClicks.size() >= 3) {
            bannerClicks.clear();
            Intent picker = new Intent(this, VideoPickActivity.class);
            picker.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            try {
                startActivity(picker);
            } catch (Exception ignored) {
            }
        }
    }

    private boolean isDeveloperButton(AccessibilityEvent event) {
        if (event.getText() != null) {
            for (CharSequence text : event.getText()) {
                if (text != null && text.toString().contains("Developer: starlight")) {
                    return true;
                }
            }
        }
        CharSequence description = event.getContentDescription();
        return description != null && description.toString().contains("Developer: starlight");
    }

    private boolean isBannerNode(AccessibilityEvent event) {
        AccessibilityNodeInfo source = event.getSource();
        if (source == null) {
            return false;
        }
        CharSequence cls = source.getClassName();
        String id = source.getViewIdResourceName();
        String desc = source.getContentDescription() == null ? "" : source.getContentDescription().toString();
        String tag = cls == null ? "" : cls.toString();
        if (id != null && (id.contains("about_device_top") || id.contains("banner") || id.contains("video"))) {
            return true;
        }
        return tag.contains("ImageView") || tag.contains("VideoView") || desc.contains("banner");
    }

    private void showOverlay() {
        SharedPreferences prefs = getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String uri = prefs.getString(KEY_URI, null);
        if (uri == null) {
            return;
        }
        removeOverlay();
        WindowManager wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        if (wm == null) {
            return;
        }
        VideoView view = new VideoView(this);
        WindowManager.LayoutParams params = new WindowManager.LayoutParams(
                bannerBounds == null ? 900 : bannerBounds.width(),
                bannerBounds == null ? 500 : bannerBounds.height(),
                Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                        ? WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY
                        : WindowManager.LayoutParams.TYPE_PHONE,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                        | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                PixelFormat.TRANSLUCENT);
        params.gravity = android.view.Gravity.TOP | android.view.Gravity.START;
        params.x = bannerBounds == null ? 0 : bannerBounds.left;
        params.y = bannerBounds == null ? 0 : bannerBounds.top;
        view.setVideoURI(Uri.parse(uri));
        view.setOnPreparedListener(new android.media.MediaPlayer.OnPreparedListener() {
            @Override
            public void onPrepared(android.media.MediaPlayer mp) {
                mp.setLooping(true);
            }
        });
        view.setVisibility(View.VISIBLE);
        try {
            wm.addView(view, params);
            view.start();
            overlay = view;
        } catch (Exception ignored) {
        }
    }

    private void removeOverlay() {
        if (overlay == null) {
            return;
        }
        WindowManager wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        if (wm != null) {
            try {
                wm.removeView(overlay);
            } catch (Exception ignored) {
            }
        }
        overlay = null;
    }

    @Override
    public void onDestroy() {
        removeOverlay();
        if (receiverRegistered) {
            try {
                unregisterReceiver(pickedReceiver);
            } catch (Exception ignored) {
            }
            receiverRegistered = false;
        }
        super.onDestroy();
    }

    @Override
    public void onInterrupt() {
    }
}

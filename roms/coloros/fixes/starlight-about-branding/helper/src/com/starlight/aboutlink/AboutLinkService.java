package com.starlight.aboutlink;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;

public class AboutLinkService extends AccessibilityService {
    private static final String GITHUB_URL = "https://github.com/starlightmii";
    private static final String SETTINGS_PACKAGE = "com.android.settings";
    private static final long CLICK_DEBOUNCE_MS = 1200L;

    private long lastOpenAt = 0L;

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        AccessibilityServiceInfo info = getServiceInfo();
        if (info != null) {
            info.eventTypes = AccessibilityEvent.TYPE_VIEW_CLICKED;
            info.feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC;
            info.flags |= AccessibilityServiceInfo.FLAG_REPORT_VIEW_IDS;
            info.packageNames = new String[] { SETTINGS_PACKAGE };
            info.notificationTimeout = 50L;
            setServiceInfo(info);
        }
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null || event.getEventType() != AccessibilityEvent.TYPE_VIEW_CLICKED) {
            return;
        }
        if (!SETTINGS_PACKAGE.contentEquals(event.getPackageName())) {
            return;
        }

        CharSequence className = event.getClassName();
        if (className == null || !className.toString().endsWith("Button")) {
            return;
        }

        if (!isDeveloperButton(event)) {
            return;
        }

        long now = SystemClock.uptimeMillis();
        if (now - lastOpenAt < CLICK_DEBOUNCE_MS) {
            return;
        }
        lastOpenAt = now;

        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(GITHUB_URL));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        try {
            startActivity(intent);
        } catch (Exception ignored) {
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
        return description != null
                && description.toString().contains("Developer: starlight");
    }

    @Override
    public void onInterrupt() {
    }
}

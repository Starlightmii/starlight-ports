package com.starlight.aboutlink;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;

import java.util.Locale;

/**
 * Turns the About-banner pill ("developer: starlight ⭐") into a GitHub link.
 *
 * The pill is a COUIButton with no click listener in the no-update path, so a
 * normal Preference intent cannot be attached without replacing Settings.apk.
 * This service only watches TYPE_VIEW_CLICKED from com.android.settings and
 * matches the button text; it never reads window content.
 */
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
                if (matches(text)) {
                    return true;
                }
            }
        }
        return matches(event.getContentDescription());
    }

    private static boolean matches(CharSequence value) {
        if (value == null) {
            return false;
        }
        // Accept both "Developer: starlight" (V2) and "developer: starlight ⭐".
        String text = value.toString().toLowerCase(Locale.ROOT);
        return text.contains("developer") && text.contains("starlight");
    }

    @Override
    public void onInterrupt() {
    }
}

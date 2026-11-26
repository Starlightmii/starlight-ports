package com.starlight.aboutlink;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;

/**
 * Self-enables the About link accessibility service after the user unlocks.
 *
 * The helper is baked into system_ext/priv-app and whitelisted for
 * WRITE_SECURE_SETTINGS, so a clean flash does not require a manual
 * Settings -> Accessibility toggle. Existing enabled services are preserved.
 */
public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            return;
        }
        String component = context.getPackageName() + "/"
                + AboutLinkService.class.getName();
        ContentResolver cr = context.getContentResolver();
        try {
            String current = Settings.Secure.getString(
                    cr, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
            if (current == null) {
                current = "";
            }
            if (!current.contains(component)) {
                String next = current.isEmpty() ? component : current + ":" + component;
                Settings.Secure.putString(
                        cr, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES, next);
            }
            Settings.Secure.putInt(cr, Settings.Secure.ACCESSIBILITY_ENABLED, 1);
        } catch (Exception ignored) {
            // Permission not granted yet / provider not ready: the staged
            // apply script repeats the same write as root as a fallback.
        }
    }
}

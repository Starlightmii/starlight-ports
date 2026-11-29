package com.cos.sweetextras;

import android.content.ContentResolver;
import android.provider.Settings;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ SweetExtrasActivity b;

    public w(SweetExtrasActivity sweetExtrasActivity, int i) {
        this.b = sweetExtrasActivity;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SweetExtrasActivity sweetExtrasActivity = this.b;
        try {
            ContentResolver contentResolver = sweetExtrasActivity.getContentResolver();
            int i = this.a;
            Settings.Global.putInt(contentResolver, "disable_window_blurs", i == 0 ? 1 : 0);
            Settings.System.putInt(contentResolver, "animationBlurrySwitch", i == 0 ? 0 : 1);
            Settings.System.putInt(contentResolver, "system_material_blur_enable", i == 0 ? 0 : 1);
            Settings.System.putInt(contentResolver, "system_material_stroke_enable", i >= 2 ? 1 : 0);
            try {
                sweetExtrasActivity.getPackageManager().setApplicationEnabledSetting("com.oplus.blur", i == 0 ? 3 : 1, 0);
            } catch (Throwable th) {
                Log.w("CosSweetExtras", "Unable to toggle com.oplus.blur: " + th.getMessage());
            }
            sweetExtrasActivity.runOnUiThread(new p(this, ExtrasClient.setBlurLevel(i, true), 9));
        } catch (Throwable th2) {
            sweetExtrasActivity.toast("Error applying blur level: " + th2.getMessage());
        }
    }
}

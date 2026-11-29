package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Base64;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class Gp {
    public static final String a = new String(Base64.decode("Y29tLm5lYXJtZS5zdGF0aXN0aWNzLnJvbQ==", 0), StandardCharsets.UTF_8);

    public static boolean a(Context context) {
        long longVersionCode;
        try {
            longVersionCode = context.getPackageManager().getPackageInfo(a, 1).getLongVersionCode();
        } catch (PackageManager.NameNotFoundException e) {
            AbstractC0594uc.K("VersionUtil", "getDataCollectionAppVersion exception: " + e.toString());
            longVersionCode = -1L;
        }
        return longVersionCode >= 5118000 || longVersionCode == -1;
    }
}

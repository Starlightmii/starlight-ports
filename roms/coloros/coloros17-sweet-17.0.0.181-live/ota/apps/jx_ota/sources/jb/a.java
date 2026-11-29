package jb;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Base64;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10412a = new String(Base64.decode("Y29tLm5lYXJtZS5zdGF0aXN0aWNzLnJvbQ==", 0), StandardCharsets.UTF_8);

    public static boolean a(Context context) {
        long longVersionCode;
        try {
            longVersionCode = context.getPackageManager().getPackageInfo(f10412a, 1).getLongVersionCode();
        } catch (PackageManager.NameNotFoundException e3) {
            a.a.T("VersionUtil", "getDataCollectionAppVersion exception: " + e3.toString());
            longVersionCode = -1L;
        }
        return longVersionCode >= 5118000 || longVersionCode == -1;
    }
}

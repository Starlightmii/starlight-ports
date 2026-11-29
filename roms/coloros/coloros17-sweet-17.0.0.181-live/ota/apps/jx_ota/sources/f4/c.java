package f4;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f8801b;
    public static boolean c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f8802e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f8800a = new AtomicBoolean();
    public static final AtomicBoolean d = new AtomicBoolean();

    public static boolean a(Context context) {
        try {
            if (!c) {
                PackageInfo packageInfo = ((Context) s4.b.a(context).f13533a).getPackageManager().getPackageInfo("com.google.android.gms", 134217792);
                d.a(context);
                if (packageInfo == null || d.b(packageInfo, false) || !d.b(packageInfo, true)) {
                    f8801b = false;
                } else {
                    f8801b = true;
                }
            }
        } catch (PackageManager.NameNotFoundException e3) {
            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e3);
        } finally {
            c = true;
        }
        return f8801b || !"user".equals(Build.TYPE);
    }
}

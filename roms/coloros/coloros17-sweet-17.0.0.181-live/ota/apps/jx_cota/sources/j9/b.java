package j9;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f6463c = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f6465b;

    public b(Context context) {
        this.f6464a = context;
        this.f6465b = a(context);
    }

    public static a a(Context context) {
        PackageInfo packageInfo;
        PackageManager packageManager = context.getPackageManager();
        try {
            packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("OplusTrack-OTrackContext", "createDefaultConfig PackageManager.NameNotFoundException.");
            packageInfo = null;
        }
        if (packageInfo == null) {
            return a.d;
        }
        String str = packageInfo.packageName;
        String str2 = packageInfo.versionName;
        String string = packageInfo.applicationInfo.loadLabel(packageManager).toString();
        a aVar = new a();
        aVar.f6460a = str;
        aVar.f6461b = str2;
        aVar.f6462c = string;
        return aVar;
    }

    public final a b() {
        if (a.d.equals(this.f6465b)) {
            this.f6465b = a(this.f6464a);
        }
        return this.f6465b;
    }
}

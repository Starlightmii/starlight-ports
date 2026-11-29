package l8;

import android.util.Log;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f11407a = new b();

    public static void a() {
        f11407a.getClass();
    }

    public static void b(String str) {
        f11407a.getClass();
        HashSet hashSet = b.f11406a;
        if (hashSet.contains(str)) {
            return;
        }
        Log.w("LOG_Effective", str, null);
        hashSet.add(str);
    }

    public static void c(String str, Throwable th) {
        f11407a.getClass();
        HashSet hashSet = b.f11406a;
        if (hashSet.contains(str)) {
            return;
        }
        Log.w("LOG_Effective", str, th);
        hashSet.add(str);
    }
}

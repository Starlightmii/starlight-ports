package x3;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {
    public static void b(String str) {
        e9.a.G("AcIntercept.Log", str);
    }

    @Override // x3.a
    public long a() {
        return SystemClock.elapsedRealtime();
    }
}

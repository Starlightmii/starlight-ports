package androidx.window.core;

import android.util.Log;
import com.heytap.mcssdk.constant.b;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidLogger implements Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AndroidLogger f2315a = new AndroidLogger();

    private AndroidLogger() {
    }

    @Override // androidx.window.core.Logger
    public final void a(String str, String str2) {
        i.e(str, "tag");
        i.e(str2, b.f5033a);
        Log.d(str, str2);
    }
}

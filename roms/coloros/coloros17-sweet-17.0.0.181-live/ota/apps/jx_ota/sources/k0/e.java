package k0;

import android.content.Context;
import com.heytap.baselib.database.TapDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class e implements j0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10587b;
    public final TapDatabase.Callback c;
    public final Object d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f10588e;

    public e(Context context, String str, TapDatabase.Callback callback) {
        this.f10586a = context;
        this.f10587b = str;
        this.c = callback;
    }

    public final d a() {
        d dVar;
        synchronized (this.d) {
            try {
                if (this.f10588e == null) {
                    d dVar2 = new d(this.f10586a, this.f10587b, new b[1], this.c);
                    this.f10588e = dVar2;
                    dVar2.setWriteAheadLoggingEnabled(false);
                }
                dVar = this.f10588e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    public final j0.a b() {
        return a().a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a().close();
    }
}

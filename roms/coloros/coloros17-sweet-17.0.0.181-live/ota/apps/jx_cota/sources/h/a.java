package h;

import v1.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f6110b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f6111a = new c();

    public static a q() {
        if (f6110b != null) {
            return f6110b;
        }
        synchronized (a.class) {
            try {
                if (f6110b == null) {
                    f6110b = new a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f6110b;
    }
}

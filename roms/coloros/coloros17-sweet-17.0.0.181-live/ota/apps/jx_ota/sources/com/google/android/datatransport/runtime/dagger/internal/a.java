package com.google.android.datatransport.runtime.dagger.internal;

/* JADX INFO: loaded from: classes.dex */
public final class a implements lf.a {
    public static final Object c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f4936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f4937b;

    public static lf.a a(b bVar) {
        if (bVar instanceof a) {
            return bVar;
        }
        a aVar = new a();
        aVar.f4937b = c;
        aVar.f4936a = bVar;
        return aVar;
    }

    @Override // lf.a
    public final Object get() {
        Object obj = this.f4937b;
        Object obj2 = c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f4937b;
                    if (obj == obj2) {
                        obj = this.f4936a.get();
                        Object obj3 = this.f4937b;
                        if (obj3 != obj2 && obj3 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                        this.f4937b = obj;
                        this.f4936a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}

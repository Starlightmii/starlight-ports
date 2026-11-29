package com.bumptech.glide.manager;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2989c;
    public Object d;

    public n(v2.c cVar, v2.b bVar) {
        this.d = cVar;
        this.f2988b = bVar;
        this.f2989c = bVar.f9796e ? null : new boolean[cVar.f9804g];
    }

    public void a() {
        v2.c.b((v2.c) this.d, this, false);
    }

    public File b() {
        File file;
        synchronized (((v2.c) this.d)) {
            try {
                v2.b bVar = (v2.b) this.f2988b;
                if (bVar.f9797f != this) {
                    throw new IllegalStateException();
                }
                if (!bVar.f9796e) {
                    ((boolean[]) this.f2989c)[0] = true;
                }
                file = bVar.d[0];
                ((v2.c) this.d).f9799a.mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }
}

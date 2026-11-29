package a;

import b3.d;
import java.io.File;
import java.util.concurrent.CopyOnWriteArraySet;
import r7.c;
import s3.g;
import s3.h;
import w6.e;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f1a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2b;

    public /* synthetic */ a(Object obj) {
        this.f2b = obj;
    }

    public b3.a a() {
        if (((b3.a) this.f1a) == null) {
            synchronized (this) {
                try {
                    if (((b3.a) this.f1a) == null) {
                        File cacheDir = ((d) ((c) this.f2b).f8511a).f2529a.getCacheDir();
                        b3.c cVar = null;
                        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                        if (file != null && (file.isDirectory() || file.mkdirs())) {
                            cVar = new b3.c(file);
                        }
                        this.f1a = cVar;
                    }
                    if (((b3.a) this.f1a) == null) {
                        this.f1a = new e(7);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (b3.a) this.f1a;
    }

    @Override // s3.h
    public Object get() {
        if (this.f1a == null) {
            synchronized (this) {
                try {
                    if (this.f1a == null) {
                        Object obj = ((h) this.f2b).get();
                        g.c(obj, "Argument must not be null");
                        this.f1a = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f1a;
    }

    public a() {
        this.f2b = new CopyOnWriteArraySet();
    }
}

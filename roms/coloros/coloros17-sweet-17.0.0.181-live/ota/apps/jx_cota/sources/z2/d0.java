package z2;

import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements f, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f10919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f10920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f10921c;
    public volatile c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f10922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile d3.r f10923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile d f10924g;

    public d0(g gVar, j jVar) {
        this.f10919a = gVar;
        this.f10920b = jVar;
    }

    @Override // z2.e
    public final void a(x2.f fVar, Object obj, com.bumptech.glide.load.data.e eVar, int i7, x2.f fVar2) {
        this.f10920b.a(fVar, obj, eVar, this.f10923f.f5398c.e(), fVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // z2.f
    public final boolean b() {
        boolean z10;
        if (this.f10922e == null) {
            if (this.d != null) {
            }
            this.d = null;
            this.f10923f = null;
            z10 = false;
            while (!z10) {
                ArrayList arrayListB = this.f10919a.b();
                int i7 = this.f10921c;
                this.f10921c = i7 + 1;
                this.f10923f = (d3.r) arrayListB.get(i7);
                if (this.f10923f == null) {
                }
            }
            return z10;
        }
        Object obj = this.f10922e;
        this.f10922e = null;
        try {
            if (d(obj)) {
                if (this.d != null || !this.d.b()) {
                    this.d = null;
                    this.f10923f = null;
                    z10 = false;
                    while (!z10 && this.f10921c < this.f10919a.b().size()) {
                        ArrayList arrayListB2 = this.f10919a.b();
                        int i10 = this.f10921c;
                        this.f10921c = i10 + 1;
                        this.f10923f = (d3.r) arrayListB2.get(i10);
                        if (this.f10923f == null && (this.f10919a.f10938p.a(this.f10923f.f5398c.e()) || this.f10919a.c(this.f10923f.f5398c.a()) != null)) {
                            this.f10923f.f5398c.f(this.f10919a.f10937o, new r8.y(15, this, this.f10923f));
                            z10 = true;
                        }
                    }
                    return z10;
                }
            }
        } catch (IOException e10) {
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e10);
            }
        }
        return true;
    }

    @Override // z2.e
    public final void c(x2.f fVar, Exception exc, com.bumptech.glide.load.data.e eVar, int i7) {
        this.f10920b.c(fVar, exc, eVar, this.f10923f.f5398c.e());
    }

    @Override // z2.f
    public final void cancel() {
        d3.r rVar = this.f10923f;
        if (rVar != null) {
            rVar.f5398c.cancel();
        }
    }

    public final boolean d(Object obj) throws Throwable {
        Throwable th;
        int i7 = s3.i.f8868b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean z10 = false;
        try {
            com.bumptech.glide.load.data.g gVarG = this.f10919a.f10927c.a().g(obj);
            Object objA = gVarG.a();
            x2.b bVarD = this.f10919a.d(objA);
            t8.a aVar = new t8.a(bVarD, objA, this.f10919a.f10932i, 24);
            x2.f fVar = this.f10923f.f5396a;
            g gVar = this.f10919a;
            d dVar = new d(fVar, gVar.f10936n);
            b3.a aVarA = gVar.f10931h.a();
            aVarA.n(dVar, aVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + dVar + ", data: " + obj + ", encoder: " + bVarD + ", duration: " + s3.i.a(jElapsedRealtimeNanos));
            }
            if (aVarA.j(dVar) != null) {
                this.f10924g = dVar;
                this.d = new c(Collections.singletonList(this.f10923f.f5396a), this.f10919a, this);
                this.f10923f.f5398c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f10924g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f10920b.a(this.f10923f.f5396a, gVarG.a(), this.f10923f.f5398c, this.f10923f.f5398c.e(), this.f10923f.f5396a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z10 = true;
                if (z10) {
                    throw th;
                }
                this.f10923f.f5398c.b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}

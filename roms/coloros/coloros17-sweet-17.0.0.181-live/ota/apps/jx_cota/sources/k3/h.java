package k3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.l;
import java.util.ArrayList;
import s3.o;
import x2.m;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w2.d f6515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f6516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f6517c;
    public final l d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a3.b f6518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.bumptech.glide.j f6521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f6522i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f6523k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bitmap f6524l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f6525m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6526n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6527o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6528p;

    public h(com.bumptech.glide.b bVar, w2.d dVar, int i7, int i10, Bitmap bitmap) {
        f3.c cVar = f3.c.f5666b;
        a3.b bVar2 = bVar.f2896a;
        com.bumptech.glide.e eVar = bVar.f2898c;
        Context baseContext = eVar.getBaseContext();
        s3.g.c(baseContext, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        l lVarB = com.bumptech.glide.b.a(baseContext).f2899e.b(baseContext);
        Context baseContext2 = eVar.getBaseContext();
        s3.g.c(baseContext2, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        l lVarB2 = com.bumptech.glide.b.a(baseContext2).f2899e.b(baseContext2);
        lVarB2.getClass();
        com.bumptech.glide.j jVarR = new com.bumptech.glide.j(lVarB2.f2940a, lVarB2, lVarB2.f2941b).a(l.f2939k).a(((o3.e) ((o3.e) ((o3.e) new o3.e().d(z2.l.f10972b)).p()).m()).h(i7, i10));
        this.f6517c = new ArrayList();
        this.d = lVarB;
        Handler handler = new Handler(Looper.getMainLooper(), new g(0, this));
        this.f6518e = bVar2;
        this.f6516b = handler;
        this.f6521h = jVarR;
        this.f6515a = dVar;
        c(cVar, bitmap);
    }

    public final void a() {
        int i7;
        int i10;
        if (!this.f6519f || this.f6520g) {
            return;
        }
        e eVar = this.f6525m;
        if (eVar != null) {
            this.f6525m = null;
            b(eVar);
            return;
        }
        this.f6520g = true;
        w2.d dVar = this.f6515a;
        w2.b bVar = dVar.f9980l;
        int i11 = bVar.f9961c;
        if (i11 <= 0 || (i10 = dVar.f9979k) < 0) {
            i7 = 0;
        } else {
            i7 = (i10 < 0 || i10 >= i11) ? -1 : ((w2.a) bVar.f9962e.get(i10)).f9957i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) i7);
        int i12 = (dVar.f9979k + 1) % dVar.f9980l.f9961c;
        dVar.f9979k = i12;
        this.f6523k = new e(this.f6516b, i12, jUptimeMillis);
        com.bumptech.glide.j jVarV = this.f6521h.a((o3.e) new o3.e().l(new r3.b(Double.valueOf(Math.random())))).v(dVar);
        jVarV.u(this.f6523k, jVarV);
    }

    public final void b(e eVar) {
        this.f6520g = false;
        boolean z10 = this.j;
        Handler handler = this.f6516b;
        if (z10) {
            handler.obtainMessage(2, eVar).sendToTarget();
            return;
        }
        if (!this.f6519f) {
            this.f6525m = eVar;
            return;
        }
        if (eVar.f6512g != null) {
            Bitmap bitmap = this.f6524l;
            if (bitmap != null) {
                this.f6518e.i(bitmap);
                this.f6524l = null;
            }
            e eVar2 = this.f6522i;
            this.f6522i = eVar;
            ArrayList arrayList = this.f6517c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                c cVar = (c) ((f) arrayList.get(size));
                Object callback = cVar.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    cVar.stop();
                    cVar.invalidateSelf();
                } else {
                    cVar.invalidateSelf();
                    h hVar = (h) cVar.f6498a.f6497b;
                    e eVar3 = hVar.f6522i;
                    if ((eVar3 != null ? eVar3.f6510e : -1) == hVar.f6515a.f9980l.f9961c - 1) {
                        cVar.f6502f++;
                    }
                    int i7 = cVar.f6503g;
                    if (i7 != -1 && cVar.f6502f >= i7) {
                        cVar.stop();
                    }
                }
            }
            if (eVar2 != null) {
                handler.obtainMessage(2, eVar2).sendToTarget();
            }
        }
        a();
    }

    public final void c(m mVar, Bitmap bitmap) {
        s3.g.c(mVar, "Argument must not be null");
        s3.g.c(bitmap, "Argument must not be null");
        this.f6524l = bitmap;
        this.f6521h = this.f6521h.a(new o3.e().o(mVar, true));
        this.f6526n = o.c(bitmap);
        this.f6527o = bitmap.getWidth();
        this.f6528p = bitmap.getHeight();
    }
}

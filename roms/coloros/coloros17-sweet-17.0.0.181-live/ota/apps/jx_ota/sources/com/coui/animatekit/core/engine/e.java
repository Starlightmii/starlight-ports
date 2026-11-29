package com.coui.animatekit.core.engine;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f3143l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f3144m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3145n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3146o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3147p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public x0.a f3148q;

    public e(ArrayList arrayList, int i9) {
        this.f3144m = i9;
        this.f3143l = arrayList;
    }

    @Override // com.coui.animatekit.core.engine.c
    public final void d(com.coui.animatekit.core.context.b context) {
        j.g(context, "context");
        this.f3138i = context;
        Iterator it = this.f3143l.iterator();
        while (it.hasNext()) {
            ((c) it.next()).d(context);
        }
    }

    @Override // com.coui.animatekit.core.engine.c
    public final void e(String buildId, String str, String str2, String str3) {
        j.g(buildId, "buildId");
        super.e(buildId, str, str2, str3);
        Iterator it = this.f3143l.iterator();
        while (it.hasNext()) {
            ((c) it.next()).e(buildId, str, str2, str3);
        }
    }

    @Override // com.coui.animatekit.core.engine.c
    public final void f(int i9) {
        switch (this.f3144m) {
            case 0:
                if (this.f3145n != 0) {
                    ArrayList arrayList = this.f3143l;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : arrayList) {
                        if (((c) obj).h()) {
                            arrayList2.add(obj);
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).f(3);
                    }
                    break;
                }
                break;
            default:
                if (this.f3145n != 0) {
                    int i10 = this.f3147p;
                    ArrayList arrayList3 = this.f3143l;
                    if (i10 < arrayList3.size()) {
                        ((c) arrayList3.get(this.f3147p)).f(3);
                    }
                    break;
                }
                break;
        }
    }

    @Override // com.coui.animatekit.core.engine.c
    public final z0.f g() {
        throw new UnsupportedOperationException("AnimatorSet does not support animated property");
    }

    @Override // com.coui.animatekit.core.engine.c
    public final boolean h() {
        switch (this.f3144m) {
            case 0:
                return this.f3145n > 0;
            default:
                return this.f3145n > 0;
        }
    }

    @Override // com.coui.animatekit.core.engine.c
    public final void k() {
        switch (this.f3144m) {
            case 0:
                if (h()) {
                    f(1);
                }
                this.f3146o = false;
                this.f3140k = false;
                this.f3145n++;
                this.f3147p = 1;
                for (c cVar : this.f3143l) {
                    this.f3145n++;
                    this.f3147p++;
                    d dVar = (d) this.f3148q;
                    if (dVar == null) {
                        j.n("childEndListener");
                        throw null;
                    }
                    cVar.a(dVar);
                    cVar.k();
                }
                int i9 = this.f3147p - 1;
                this.f3147p = i9;
                if (i9 == 0) {
                    j();
                }
                int i10 = this.f3145n - 1;
                this.f3145n = i10;
                if (i10 == 0) {
                    i(this.f3146o ? 3 : 0);
                    return;
                }
                return;
            default:
                if (h()) {
                    return;
                }
                this.f3146o = false;
                this.f3140k = false;
                this.f3147p = 0;
                this.f3145n++;
                m(0);
                int i11 = this.f3145n - 1;
                this.f3145n = i11;
                if (i11 == 0) {
                    i(this.f3146o ? 3 : 0);
                    return;
                }
                return;
        }
    }

    public void m(int i9) {
        ArrayList arrayList = this.f3143l;
        if (i9 >= arrayList.size()) {
            return;
        }
        if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("SequentialAnimator", 3)) {
            Log.d("SequentialAnimator", "startChild: animatorId=" + hashCode() + " index=" + i9);
        }
        this.f3145n++;
        c cVar = (c) arrayList.get(i9);
        g gVar = (g) this.f3148q;
        if (gVar == null) {
            j.n("childEndListener");
            throw null;
        }
        cVar.a(gVar);
        ((c) arrayList.get(i9)).k();
    }
}

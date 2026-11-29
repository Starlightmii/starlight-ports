package com.coui.animatekit.core.engine;

import android.util.Log;
import com.oplus.ota.shelf.s;
import hg.k;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f3132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3133b;
    public boolean c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f3136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile String f3137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.coui.animatekit.core.context.b f3138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f3139j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3140k;

    public final void a(x0.a listener) {
        j.g(listener, "listener");
        this.f3139j.add(listener);
    }

    public Pair[] b() {
        return new Pair[0];
    }

    public Pair[] c() {
        return new Pair[0];
    }

    public abstract void d(com.coui.animatekit.core.context.b bVar);

    public void e(String buildId, String str, String str2, String str3) {
        j.g(buildId, "buildId");
        this.d = buildId;
        this.f3134e = str;
        this.f3135f = str2;
        this.f3136g = str3;
    }

    public abstract void f(int i9);

    public abstract z0.f g();

    public abstract boolean h();

    /* JADX WARN: Code duplicated, block: B:28:0x01aa A[LOOP:1: B:26:0x01a4->B:28:0x01aa, LOOP_END] */
    public final void i(int i9) {
        Iterator it;
        boolean z10 = i9 != 0;
        ArrayList arrayList = new ArrayList(this.f3139j);
        if (z10) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((x0.a) it2.next()).c(this, i9);
            }
        }
        j();
        if (!(this instanceof e)) {
            z0.f fVarG = g();
            String simpleName = getClass().getSimpleName();
            if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable(simpleName, 3)) {
                s sVar = new s(13);
                sVar.g(new Pair("animatorClass", getClass().getSimpleName()));
                sVar.g(new Pair("animatorId", Integer.valueOf(hashCode())));
                sVar.g(new Pair("buildId", this.d));
                sVar.g(new Pair("builderId", this.f3134e));
                sVar.g(new Pair("builderClass", this.f3135f));
                sVar.g(new Pair("scene", this.f3136g));
                sVar.g(new Pair("targetHash", Integer.valueOf(fVarG.a().hashCode())));
                sVar.g(new Pair("targetLabel", a.a.Q(fVarG.a())));
                sVar.g(new Pair("propertyName", fVarG.getName()));
                sVar.g(new Pair("reasonCode", Integer.valueOf(i9)));
                sVar.g(new Pair("reasonName", a.a.h(i9)));
                sVar.g(new Pair("executionLane", a.a.t(this.f3138i)));
                sVar.h(b());
                ArrayList arrayList2 = (ArrayList) sVar.f8189a;
                Log.d(simpleName, a.a.g("animatorEnd", (Pair[]) arrayList2.toArray(new Pair[arrayList2.size()])));
            }
            it = arrayList.iterator();
            while (it.hasNext()) {
                ((x0.a) it.next()).a(this, z10);
            }
        }
        String simpleName2 = getClass().getSimpleName();
        if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable(simpleName2, 3)) {
            Log.d(simpleName2, a.a.g("animatorEnd", new Pair("animatorClass", getClass().getSimpleName()), new Pair("animatorId", Integer.valueOf(hashCode())), new Pair("buildId", this.d), new Pair("builderId", this.f3134e), new Pair("builderClass", this.f3135f), new Pair("scene", this.f3136g), new Pair("reasonCode", Integer.valueOf(i9)), new Pair("reasonName", a.a.h(i9))));
        }
        it = arrayList.iterator();
        while (it.hasNext()) {
            ((x0.a) it.next()).a(this, z10);
        }
    }

    public final void j() {
        if (this.f3140k) {
            return;
        }
        this.f3140k = true;
        if (this instanceof e) {
            String simpleName = getClass().getSimpleName();
            if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable(simpleName, 3)) {
                Log.d(simpleName, a.a.g("logicEnd", new Pair("animatorClass", getClass().getSimpleName()), new Pair("animatorId", Integer.valueOf(hashCode())), new Pair("buildId", this.d), new Pair("builderId", this.f3134e), new Pair("builderClass", this.f3135f), new Pair("scene", this.f3136g)));
            }
        } else {
            z0.f fVarG = g();
            String simpleName2 = getClass().getSimpleName();
            if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable(simpleName2, 3)) {
                s sVar = new s(11);
                sVar.g(new Pair("animatorClass", getClass().getSimpleName()));
                sVar.g(new Pair("animatorId", Integer.valueOf(hashCode())));
                sVar.g(new Pair("buildId", this.d));
                sVar.g(new Pair("builderId", this.f3134e));
                sVar.g(new Pair("builderClass", this.f3135f));
                sVar.g(new Pair("scene", this.f3136g));
                sVar.g(new Pair("targetHash", Integer.valueOf(fVarG.a().hashCode())));
                sVar.g(new Pair("targetLabel", a.a.Q(fVarG.a())));
                sVar.g(new Pair("propertyName", fVarG.getName()));
                sVar.g(new Pair("executionLane", a.a.t(this.f3138i)));
                sVar.h(c());
                ArrayList arrayList = (ArrayList) sVar.f8189a;
                Log.d(simpleName2, a.a.g("logicEnd", (Pair[]) arrayList.toArray(new Pair[arrayList.size()])));
            }
        }
        Iterator it = new ArrayList(this.f3139j).iterator();
        while (it.hasNext()) {
            ((x0.a) it.next()).b(this);
        }
    }

    public abstract void k();

    public final void l(com.coui.animatekit.rt.engine.a aVar, com.coui.animatekit.core.manager.c registry, sf.b bVar) {
        j.g(registry, "registry");
        Lazy lazy = com.coui.animatekit.core.context.a.c;
        d(k.i());
        o9.e.Y(this, registry);
        k();
    }
}

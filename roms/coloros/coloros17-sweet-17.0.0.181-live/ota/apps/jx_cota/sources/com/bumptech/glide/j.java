package com.bumptech.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import s3.o;

/* JADX INFO: loaded from: classes.dex */
public final class j extends o3.a {
    public boolean A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Context f2926p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final l f2927q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final e f2929s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public a f2930t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f2931u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList f2932v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public j f2933w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public j f2934x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f2936z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f2935y = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Class f2928r = Bitmap.class;

    static {
    }

    public j(b bVar, l lVar, Context context) {
        o3.e eVar;
        this.f2927q = lVar;
        this.f2926p = context;
        l.b bVar2 = lVar.f2940a.f2898c.f2908f;
        a aVar = (a) bVar2.getOrDefault(Bitmap.class, null);
        if (aVar == null) {
            for (Map.Entry entry : (l.h) bVar2.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(Bitmap.class)) {
                    aVar = (a) entry.getValue();
                }
            }
        }
        this.f2930t = aVar == null ? e.f2903k : aVar;
        this.f2929s = bVar.f2898c;
        Iterator it = lVar.f2947i.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            q();
        }
        synchronized (lVar) {
            eVar = lVar.j;
        }
        a(eVar);
    }

    @Override // o3.a
    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (super.equals(jVar)) {
            return Objects.equals(this.f2928r, jVar.f2928r) && this.f2930t.equals(jVar.f2930t) && Objects.equals(this.f2931u, jVar.f2931u) && Objects.equals(this.f2932v, jVar.f2932v) && Objects.equals(this.f2933w, jVar.f2933w) && Objects.equals(this.f2934x, jVar.f2934x) && this.f2935y == jVar.f2935y && this.f2936z == jVar.f2936z;
        }
        return false;
    }

    @Override // o3.a
    public final int hashCode() {
        return o.g(this.f2936z ? 1 : 0, o.g(this.f2935y ? 1 : 0, o.h(o.h(o.h(o.h(o.h(o.h(o.h(super.hashCode(), this.f2928r), this.f2930t), this.f2931u), this.f2932v), this.f2933w), this.f2934x), null)));
    }

    public final j q() {
        if (this.f7543m) {
            return clone().q();
        }
        j();
        return this;
    }

    @Override // o3.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final j a(o3.a aVar) {
        s3.g.b(aVar);
        return (j) super.a(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final o3.c s(Object obj, p3.d dVar, o3.d dVar2, a aVar, f fVar, int i7, int i10, o3.a aVar2) {
        o3.d dVar3;
        o3.d bVar;
        o3.a aVar3;
        o3.c fVar2;
        f fVar3;
        if (this.f2934x != null) {
            bVar = new o3.b(obj, dVar2);
            dVar3 = bVar;
        } else {
            dVar3 = null;
            bVar = dVar2;
        }
        j jVar = this.f2933w;
        if (jVar == null) {
            Object obj2 = this.f2931u;
            ArrayList arrayList = this.f2932v;
            e eVar = this.f2929s;
            aVar3 = aVar2;
            fVar2 = new o3.f(this.f2926p, eVar, obj, obj2, this.f2928r, aVar3, i7, i10, fVar, dVar, arrayList, bVar, eVar.f2909g, aVar.f2893a);
        } else {
            if (this.A) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            a aVar4 = jVar.f2935y ? aVar : jVar.f2930t;
            if (o3.a.f(jVar.f7533a, 8)) {
                fVar3 = this.f2933w.f7535c;
            } else {
                int iOrdinal = fVar.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    fVar3 = f.f2912a;
                } else if (iOrdinal == 2) {
                    fVar3 = f.f2913b;
                } else {
                    if (iOrdinal != 3) {
                        throw new IllegalArgumentException("unknown priority: " + this.f7535c);
                    }
                    fVar3 = f.f2914c;
                }
            }
            f fVar4 = fVar3;
            j jVar2 = this.f2933w;
            int i11 = jVar2.f7537f;
            int i12 = jVar2.f7536e;
            if (o.i(i7, i10)) {
                j jVar3 = this.f2933w;
                if (!o.i(jVar3.f7537f, jVar3.f7536e)) {
                    i11 = aVar2.f7537f;
                    i12 = aVar2.f7536e;
                }
            }
            int i13 = i12;
            int i14 = i11;
            o3.g gVar = new o3.g(obj, bVar);
            Object obj3 = this.f2931u;
            ArrayList arrayList2 = this.f2932v;
            e eVar2 = this.f2929s;
            o3.g gVar2 = gVar;
            o3.f fVar5 = new o3.f(this.f2926p, eVar2, obj, obj3, this.f2928r, aVar2, i7, i10, fVar, dVar, arrayList2, gVar2, eVar2.f2909g, aVar.f2893a);
            this.A = true;
            j jVar4 = this.f2933w;
            o3.c cVarS = jVar4.s(obj, dVar, gVar2, aVar4, fVar4, i14, i13, jVar4);
            this.A = false;
            gVar2.f7577c = fVar5;
            gVar2.d = cVarS;
            aVar3 = aVar2;
            fVar2 = gVar2;
        }
        if (dVar3 == null) {
            return fVar2;
        }
        j jVar5 = this.f2934x;
        int i15 = jVar5.f7537f;
        int i16 = jVar5.f7536e;
        if (o.i(i7, i10)) {
            j jVar6 = this.f2934x;
            if (!o.i(jVar6.f7537f, jVar6.f7536e)) {
                i15 = aVar3.f7537f;
                i16 = aVar3.f7536e;
            }
        }
        j jVar7 = this.f2934x;
        o3.b bVar2 = dVar3;
        o3.c cVarS2 = jVar7.s(obj, dVar, bVar2, jVar7.f2930t, jVar7.f7535c, i15, i16, jVar7);
        bVar2.f7548c = fVar2;
        bVar2.d = cVarS2;
        return bVar2;
    }

    @Override // o3.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final j clone() {
        j jVar = (j) super.clone();
        jVar.f2930t = jVar.f2930t.clone();
        if (jVar.f2932v != null) {
            jVar.f2932v = new ArrayList(jVar.f2932v);
        }
        j jVar2 = jVar.f2933w;
        if (jVar2 != null) {
            jVar.f2933w = jVar2.clone();
        }
        j jVar3 = jVar.f2934x;
        if (jVar3 != null) {
            jVar.f2934x = jVar3.clone();
        }
        return jVar;
    }

    public final void u(p3.d dVar, o3.a aVar) {
        s3.g.b(dVar);
        if (!this.f2936z) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        o3.c cVarS = s(new Object(), dVar, null, this.f2930t, aVar.f7535c, aVar.f7537f, aVar.f7536e, aVar);
        o3.c cVarE = dVar.e();
        if (cVarS.e(cVarE) && (aVar.d || !cVarE.k())) {
            s3.g.c(cVarE, "Argument must not be null");
            if (cVarE.isRunning()) {
                return;
            }
            cVarE.i();
            return;
        }
        this.f2927q.l(dVar);
        dVar.c(cVarS);
        l lVar = this.f2927q;
        synchronized (lVar) {
            lVar.f2944f.f2994a.add(dVar);
            com.bumptech.glide.manager.o oVar = lVar.d;
            ((Set) oVar.f2993c).add(cVarS);
            if (oVar.f2992b) {
                cVarS.clear();
                if (Log.isLoggable("RequestTracker", 2)) {
                    Log.v("RequestTracker", "Paused, delaying request");
                }
                ((HashSet) oVar.d).add(cVarS);
            } else {
                cVarS.i();
            }
        }
    }

    public final j v(Object obj) {
        if (this.f7543m) {
            return clone().v(obj);
        }
        this.f2931u = obj;
        this.f2936z = true;
        j();
        return this;
    }
}

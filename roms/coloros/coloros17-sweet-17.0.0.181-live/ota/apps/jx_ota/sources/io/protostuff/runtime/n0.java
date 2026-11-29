package io.protostuff.runtime;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n0 {
    public static final int S;
    public final e A;
    public final e B;
    public final v C;
    public final e D;
    public final e E;
    public final x F;
    public final e G;
    public final e H;
    public final y I;
    public final e J;
    public final e K;
    public final z L;
    public final a0 M;
    public final b0 N;
    public final c0 O;
    public final d0 P;
    public final e0 Q;
    public final f0 R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f10104b = new r(this);
    public final w c = new w(this, 0);
    public final g0 d = new g0(this, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h0 f10105e = new h0(this, 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i0 f10106f = new i0(this, 4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j0 f10107g = new j0(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k0 f10108h = new k0(this, 3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ra.a f10109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final w9.a f10110j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a0.d f10111k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.coui.appcompat.progressbar.o f10112l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.oplus.ota.shelf.s f10113m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final fa.j f10114n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final j8.b f10115o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final j8.c f10116p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final nd.b f10117q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final e f10118r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final e f10119s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final s f10120t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final e f10121u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final e f10122v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final t f10123w;
    public final e x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final e f10124y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final u f10125z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    static {
        boolean z10 = n1.f10126a;
        ?? r0 = z10;
        if (n1.f10127b) {
            r0 = (z10 ? 1 : 0) | 2;
        }
        ?? r1 = r0;
        if (n1.c) {
            r1 = (r0 == true ? 1 : 0) | 4;
        }
        ?? r6 = r1;
        if (n1.d) {
            r6 = (r1 == true ? 1 : 0) | 8;
        }
        ?? r10 = r6;
        if (n1.f10128e) {
            r10 = (r6 == true ? 1 : 0) | 16;
        }
        ?? r11 = r10;
        if (n1.f10129f) {
            r11 = (r10 == true ? 1 : 0) | 32;
        }
        ?? r12 = r11;
        if (n1.f10130g) {
            r12 = (r11 == true ? 1 : 0) | 64;
        }
        ?? r13 = r12;
        if (n1.f10131h) {
            r13 = (r12 == true ? 1 : 0) | 128;
        }
        int i9 = r13;
        if (n1.f10132i) {
            i9 = (r13 == true ? 1 : 0) | 256;
        }
        S = i9;
    }

    public n0(int i9) {
        this.f10103a = i9;
        ra.a aVar = new ra.a(this);
        this.f10109i = aVar;
        new io.protostuff.j(this, aVar);
        w9.a aVar2 = new w9.a(this);
        this.f10110j = aVar2;
        new io.protostuff.j(this, aVar2);
        a0.d dVar = new a0.d(this);
        this.f10111k = dVar;
        new io.protostuff.j(this, dVar);
        com.coui.appcompat.progressbar.o oVar = new com.coui.appcompat.progressbar.o(this, 8);
        this.f10112l = oVar;
        new io.protostuff.j(this, oVar);
        com.oplus.ota.shelf.s sVar = new com.oplus.ota.shelf.s(this);
        this.f10113m = sVar;
        new io.protostuff.j(this, sVar);
        fa.j jVar = new fa.j(this, 8);
        this.f10114n = jVar;
        new io.protostuff.j(this, jVar);
        j8.b bVar = new j8.b(this, 10);
        this.f10115o = bVar;
        new io.protostuff.j(this, bVar);
        j8.c cVar = new j8.c(this);
        this.f10116p = cVar;
        new io.protostuff.j(this, cVar);
        nd.b bVar2 = new nd.b(this);
        this.f10117q = bVar2;
        new io.protostuff.j(this, bVar2);
        this.f10118r = new e(this, null, true, 0);
        this.f10119s = new e(this, null, false, 0);
        this.f10120t = new s(this, null, false, 0);
        this.f10121u = new e(this, null, true, 1);
        this.f10122v = new e(this, null, false, 1);
        this.f10123w = new t(this, null, false, 1);
        this.x = new e(this, null, true, 6);
        this.f10124y = new e(this, null, false, 6);
        this.f10125z = new u(this, null, false, 6);
        this.A = new e(this, null, true, 4);
        this.B = new e(this, null, false, 4);
        this.C = new v(this, null, false, 4);
        this.D = new e(this, null, true, 5);
        this.E = new e(this, null, false, 5);
        this.F = new x(this, null, false, 5);
        this.G = new e(this, null, true, 3);
        this.H = new e(this, null, false, 3);
        this.I = new y(this, null, false, 3);
        this.J = new e(this, null, true, 2);
        this.K = new e(this, null, false, 2);
        this.L = new z(this, null, false, 2);
        this.M = new a0(this, null, 5);
        this.N = new b0(this, null, 3);
        this.O = new c0(this, null, 2);
        this.P = new d0(this, null, 0);
        this.Q = new e0(this, null, 1);
        this.R = new f0(this, null, 4);
    }

    public abstract io.protostuff.e a(Class cls);

    public abstract void b(Class cls);

    public abstract n c(Class cls);

    public abstract g d(Class cls, boolean z10);

    public abstract void e(Class cls);

    public final io.protostuff.q f(Class cls) {
        String name;
        boolean z10;
        int i9;
        int i10;
        Set set = f3.d;
        if (cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) {
            throw new RuntimeException("The root object can neither be an abstract class nor interface: \"".concat(cls.getName()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f3.h(linkedHashMap, cls);
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        int i11 = 0;
        boolean z11 = false;
        for (Field field : linkedHashMap.values()) {
            if (!f3.d.contains(field.getName())) {
                if (field.getAnnotation(Deprecated.class) != null) {
                    i11++;
                } else {
                    io.protostuff.t tVar = (io.protostuff.t) field.getAnnotation(io.protostuff.t.class);
                    if (tVar == null) {
                        if (z11) {
                            throw new RuntimeException(cls.getCanonicalName() + "#" + field.getName() + " is not annotated with @Tag");
                        }
                        i10 = i11 + 1;
                        name = field.getName();
                        z10 = z11;
                        i9 = i10;
                    } else {
                        if (!z11 && !arrayList.isEmpty()) {
                            throw new RuntimeException("When using annotation-based mapping, all fields must be annotated with @".concat(io.protostuff.t.class.getSimpleName()));
                        }
                        int iValue = tVar.value();
                        if (iValue < 1 || iValue > 536870911) {
                            throw new IllegalArgumentException("Invalid tag number (value must be in range [1, 2^29-1]): " + iValue + " on " + cls);
                        }
                        name = tVar.alias().isEmpty() ? field.getName() : tVar.alias();
                        z10 = true;
                        i9 = i11;
                        i10 = iValue;
                    }
                    arrayList.add(p1.f(field.getType(), this).e(i10, name, field, this));
                    i11 = i9;
                    z11 = z10;
                }
            }
        }
        return new f3(cls, arrayList, n1.b(cls));
    }

    public abstract Class g(io.protostuff.b bVar);

    public abstract io.protostuff.e h(io.protostuff.b bVar);

    public abstract void i(io.protostuff.b bVar);

    public abstract n j(io.protostuff.b bVar);

    public abstract io.protostuff.l k(io.protostuff.b bVar);

    public abstract g l(io.protostuff.b bVar);

    public abstract g m(io.protostuff.p pVar, int i9, Class cls, boolean z10);

    public abstract void n(io.protostuff.p pVar, Class cls, boolean z10);

    public abstract void o(io.protostuff.p pVar, Class cls);

    public abstract void p(io.protostuff.p pVar, int i9, Class cls);

    public abstract void q(io.protostuff.p pVar, Class cls);

    public abstract g r(io.protostuff.p pVar, int i9, Class cls);
}

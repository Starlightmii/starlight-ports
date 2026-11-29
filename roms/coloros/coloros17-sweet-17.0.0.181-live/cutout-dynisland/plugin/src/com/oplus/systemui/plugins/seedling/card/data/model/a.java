package com.oplus.systemui.plugins.seedling.card.data.model;

import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.seedling.capsule.data.repo.c;
import com.oplus.systemui.plugins.seedling.card.data.repo.d;
import com.oplus.systemui.plugins.seedling.data.config.e;
import com.oplus.systemui.plugins.seedling.data.interactor.m;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.data.interactor.r;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final boolean A;
    public final boolean B;
    public final int C;
    public final String D;
    public final SourceType E;
    public final boolean F;
    public final String G;
    public final boolean H;
    public final String a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final c i;
    public final d j;
    public final c k;
    public final com.heytap.log.collect.auto.d l;
    public final int m;
    public final int n;
    public final long o;
    public final long p;
    public final long q;
    public final float r;
    public final e s;
    public final boolean t;
    public final r u;
    public final String v;
    public final int w;
    public final String x;
    public final int y;
    public final String z;

    public a(String key, boolean z, boolean z2, boolean z3, long j, boolean z4, boolean z5, boolean z6, c viewCreator, d dVar, c action, com.heytap.log.collect.auto.d lifecycle, int i, int i2, long j2, long j3, long j4, float f, e eVar, boolean z7, r modelState, String str, int i3, String serviceId, int i4, String str2, boolean z8, boolean z9, int i5, String serviceTitleName, SourceType sourceType, boolean z10, String componentName, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(modelState, "modelState");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(serviceTitleName, "serviceTitleName");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.a = key;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = j;
        this.f = z4;
        this.g = z5;
        this.h = z6;
        this.i = viewCreator;
        this.j = dVar;
        this.k = action;
        this.l = lifecycle;
        this.m = i;
        this.n = i2;
        this.o = j2;
        this.p = j3;
        this.q = j4;
        this.r = f;
        this.s = eVar;
        this.t = z7;
        this.u = modelState;
        this.v = str;
        this.w = i3;
        this.x = serviceId;
        this.y = i4;
        this.z = str2;
        this.A = z8;
        this.B = z9;
        this.C = i5;
        this.D = serviceTitleName;
        this.E = sourceType;
        this.F = z10;
        this.G = componentName;
        this.H = z11;
    }

    public static a a(a aVar, r modelState, int i) {
        String key = aVar.a;
        boolean z = aVar.b;
        boolean z2 = (i & 4) != 0 ? aVar.c : false;
        boolean z3 = (i & 8) != 0 ? aVar.d : false;
        long j = aVar.e;
        boolean z4 = aVar.f;
        boolean z5 = aVar.g;
        boolean z6 = aVar.h;
        c viewCreator = aVar.i;
        d dVar = aVar.j;
        c action = aVar.k;
        com.heytap.log.collect.auto.d lifecycle = aVar.l;
        int i2 = aVar.m;
        int i3 = aVar.n;
        boolean z7 = z2;
        long j2 = aVar.o;
        long j3 = aVar.p;
        long j4 = aVar.q;
        float f = aVar.r;
        e eVar = aVar.s;
        boolean z8 = aVar.t;
        String str = aVar.v;
        int i4 = aVar.w;
        String serviceId = aVar.x;
        int i5 = aVar.y;
        String str2 = aVar.z;
        boolean z9 = aVar.A;
        boolean z10 = aVar.B;
        int i6 = aVar.C;
        String serviceTitleName = aVar.D;
        boolean z11 = z3;
        SourceType sourceType = aVar.E;
        boolean z12 = aVar.F;
        String componentName = aVar.G;
        boolean z13 = aVar.H;
        aVar.getClass();
        aVar.getClass();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(modelState, "modelState");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(serviceTitleName, "serviceTitleName");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        return new a(key, z, z7, z11, j, z4, z5, z6, viewCreator, dVar, action, lifecycle, i2, i3, j2, j3, j4, f, eVar, z8, modelState, str, i4, serviceId, i5, str2, z9, z10, i6, serviceTitleName, sourceType, z12, componentName, z13);
    }

    public final a b() {
        r rVar = this.u;
        if (rVar.b() || !this.c) {
            return this;
        }
        c cVar = this.k;
        m mVar = m.o;
        n nVar = cVar.a;
        r rVar2 = nVar.c;
        r newState = r.c;
        rVar2.getClass();
        Intrinsics.checkNotNullParameter(newState, "newState");
        r rVarC = rVar2.c(newState);
        r newState2 = r.e;
        Intrinsics.checkNotNullParameter(newState2, "newState");
        mVar.i(nVar, rVarC.c(newState2), true);
        return a(this, newState.c(newState2).c(rVar), -1048589);
    }

    public final boolean c() {
        if (!this.c) {
            return false;
        }
        r rVar = this.u;
        rVar.getClass();
        if (!Intrinsics.areEqual(rVar, r.b)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(this, "cardModel");
        e eVar = this.s;
        if (eVar == null || eVar.d != 1) {
            if (this.E != SourceType.SOURCE_NOTIFICATION) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.card.data.model.CardModel");
        return Intrinsics.areEqual(this.a, ((a) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "\nkey: " + this.a + ", modelState:" + this.u + ",level: " + this.m + ", score: " + this.r + ", forceReminder: " + this.c + ", alwaysReminder: " + this.d + ", duration: " + this.e + ", canBeSeized: " + this.B + " serviceFrom: " + this.C + " sourceType=" + this.E + " isDismissible: " + this.F;
    }
}

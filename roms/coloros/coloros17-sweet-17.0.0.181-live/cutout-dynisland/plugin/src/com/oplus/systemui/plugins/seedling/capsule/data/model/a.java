package com.oplus.systemui.plugins.seedling.capsule.data.model;

import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.seedling.data.interactor.r;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final boolean A;
    public final SourceType B;
    public final String C;
    public final int D;
    public final boolean E;
    public final int F;
    public final String G;
    public final long H;
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final boolean g;
    public final int h;
    public final float i;
    public final long j;
    public final long k;
    public final boolean l;
    public final com.oplus.systemui.plugins.seedling.capsule.data.repo.c m;
    public final d n;
    public final com.oplus.systemui.plugins.seedling.capsule.data.repo.c o;
    public final com.heytap.log.collect.auto.d p;
    public final boolean q;
    public final r r;
    public final com.oplus.systemui.plugins.seedling.data.config.e s;
    public final boolean t;
    public final long u;
    public final String v;
    public final long w;
    public final boolean x;
    public final boolean y;
    public final int z;

    public a(String key, String pkg, String hostPackage, boolean z, boolean z2, long j, boolean z3, int i, float f, long j2, long j3, boolean z4, com.oplus.systemui.plugins.seedling.capsule.data.repo.c viewCreator, d viewController, com.oplus.systemui.plugins.seedling.capsule.data.repo.c viewAction, com.heytap.log.collect.auto.d lifecycle, boolean z5, r modelState, com.oplus.systemui.plugins.seedling.data.config.e eVar, boolean z6, long j4, String serviceId, long j5, boolean z7, boolean z8, int i2, boolean z9, SourceType sourceType, String componentName, int i3, boolean z10, int i4, String milestoneInfo, long j6) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(hostPackage, "hostPackage");
        Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        Intrinsics.checkNotNullParameter(viewAction, "viewAction");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(modelState, "modelState");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(milestoneInfo, "milestoneInfo");
        this.a = key;
        this.b = pkg;
        this.c = hostPackage;
        this.d = z;
        this.e = z2;
        this.f = j;
        this.g = z3;
        this.h = i;
        this.i = f;
        this.j = j2;
        this.k = j3;
        this.l = z4;
        this.m = viewCreator;
        this.n = viewController;
        this.o = viewAction;
        this.p = lifecycle;
        this.q = z5;
        this.r = modelState;
        this.s = eVar;
        this.t = z6;
        this.u = j4;
        this.v = serviceId;
        this.w = j5;
        this.x = z7;
        this.y = z8;
        this.z = i2;
        this.A = z9;
        this.B = sourceType;
        this.C = componentName;
        this.D = i3;
        this.E = z10;
        this.F = i4;
        this.G = milestoneInfo;
        this.H = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.capsule.data.model.CapsuleModel");
        return Intrinsics.areEqual(this.a, ((a) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CapsuleModel(key='");
        sb.append(this.a);
        sb.append("', forceReminder=");
        sb.append(this.e);
        sb.append(", rawForceReminder=");
        sb.append(this.d);
        sb.append(" hostPackage=");
        sb.append(this.c);
        sb.append(" duration=");
        sb.append(this.f);
        sb.append(", supCard=");
        sb.append(this.g);
        sb.append(", timeOutDuration=");
        sb.append(this.w);
        sb.append(", timeOutDurationEnable=");
        sb.append(this.x);
        sb.append(", originTimeStamp=");
        sb.append(this.j);
        sb.append(", tLevel=");
        sb.append(this.h);
        sb.append(", score=");
        sb.append(this.i);
        sb.append(", isFront=");
        sb.append(this.q);
        sb.append(", modelState=");
        sb.append(this.r);
        sb.append(" serviceFrom=");
        sb.append(this.z);
        sb.append(", forceShowCapsule=");
        sb.append(this.A);
        sb.append(", isCallStyleService=");
        sb.append(this.E);
        sb.append(",quitHideOrBubble=");
        return com.heytap.log.a.i(sb, this.F, "))\n");
    }
}

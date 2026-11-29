package com.oplus.systemui.plugins.shared.template.animator.spring;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final Float a;
    public final Float b;
    public final Float c;
    public final Float d;
    public final Float e;
    public final Float f;
    public final Float g;
    public final Float h;

    public f(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual((Object) this.a, (Object) fVar.a) && Intrinsics.areEqual((Object) this.b, (Object) fVar.b) && Intrinsics.areEqual((Object) this.c, (Object) fVar.c) && Intrinsics.areEqual((Object) this.d, (Object) fVar.d) && Intrinsics.areEqual((Object) this.e, (Object) fVar.e) && Intrinsics.areEqual((Object) this.f, (Object) fVar.f) && Intrinsics.areEqual((Object) this.g, (Object) fVar.g) && Intrinsics.areEqual((Object) this.h, (Object) fVar.h);
    }

    public final int hashCode() {
        Float f = this.a;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.b;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.c;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.d;
        int iHashCode4 = (iHashCode3 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.e;
        int iHashCode5 = (iHashCode4 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Float f6 = this.f;
        int iHashCode6 = (iHashCode5 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f7 = this.g;
        int iHashCode7 = (iHashCode6 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Float f8 = this.h;
        return iHashCode7 + (f8 != null ? f8.hashCode() : 0);
    }

    public final String toString() {
        return "ViewTargetState(alpha=" + this.a + ", translationX=" + this.b + ", translationY=" + this.c + ", scaleX=" + this.d + ", scaleY=" + this.e + ", blurRadius=" + this.f + ", clipWidth=" + this.g + ", clipHeight=" + this.h + ")";
    }

    public /* synthetic */ f(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8, int i) {
        this((i & 1) != 0 ? null : f, (i & 2) != 0 ? null : f2, (i & 4) != 0 ? null : f3, (i & 8) != 0 ? null : f4, (i & 16) != 0 ? null : f5, (i & 32) != 0 ? null : f6, (i & 64) != 0 ? null : f7, (i & 128) != 0 ? null : f8);
    }
}

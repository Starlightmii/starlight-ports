package com.oplus.systemui.plugins.shared.data.model;

import android.graphics.RectF;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public final int A;
    public final String B;
    public final boolean C;
    public final int D;
    public final int E;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final boolean I;
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final RectF d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final int l;
    public final boolean m;
    public final boolean n;
    public final int o;
    public final int p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final int u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final ArrayList z;

    public h(boolean z, boolean z2, boolean z3, RectF cameraConfig, float f, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i, boolean z10, boolean z11, int i2, int i3, boolean z12, boolean z13, boolean z14, boolean z15, int i4, boolean z16, int i5, boolean z17, boolean z18, ArrayList immersiveDefaultAppList, int i6, String str, boolean z19, int i7, int i8, boolean z20) {
        Intrinsics.checkNotNullParameter(cameraConfig, "cameraConfig");
        Intrinsics.checkNotNullParameter(immersiveDefaultAppList, "immersiveDefaultAppList");
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = cameraConfig;
        this.e = f;
        this.f = z4;
        this.g = z5;
        this.h = z6;
        this.i = z7;
        this.j = z8;
        this.k = z9;
        this.l = i;
        this.m = z10;
        this.n = z11;
        this.o = i2;
        this.p = i3;
        this.q = z12;
        this.r = z13;
        this.s = z14;
        this.t = z15;
        this.u = i4;
        this.v = z16;
        this.w = i5;
        this.x = z17;
        this.y = z18;
        this.z = immersiveDefaultAppList;
        this.A = i6;
        this.B = str;
        this.C = z19;
        this.D = i7;
        this.E = i8;
        this.F = z20;
        this.G = (i8 & 1) > 0;
        this.H = (i8 & 2) > 0;
        this.I = (i8 & 4) > 0;
    }

    public static h a(h hVar, boolean z, boolean z2, boolean z3, RectF rectF, float f, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i, boolean z10, boolean z11, int i2, int i3, boolean z12, boolean z13, boolean z14, boolean z15, int i4, boolean z16, int i5, boolean z17, boolean z18, ArrayList arrayList, int i6, boolean z19, int i7, int i8, boolean z20, int i9) {
        boolean z21 = (i9 & 1) != 0 ? hVar.a : z;
        boolean z22 = (i9 & 2) != 0 ? hVar.b : z2;
        boolean z23 = (i9 & 4) != 0 ? hVar.c : z3;
        RectF cameraConfig = (i9 & 8) != 0 ? hVar.d : rectF;
        float f2 = (i9 & 16) != 0 ? hVar.e : f;
        boolean z24 = (i9 & 32) != 0 ? hVar.f : z4;
        boolean z25 = (i9 & 64) != 0 ? hVar.g : z5;
        boolean z26 = (i9 & 128) != 0 ? hVar.h : z6;
        boolean z27 = (i9 & 256) != 0 ? hVar.i : z7;
        boolean z28 = (i9 & 512) != 0 ? hVar.j : z8;
        boolean z29 = (i9 & 1024) != 0 ? hVar.k : z9;
        int i10 = (i9 & 2048) != 0 ? hVar.l : i;
        boolean z30 = (i9 & 4096) != 0 ? hVar.m : z10;
        boolean z31 = (i9 & 8192) != 0 ? hVar.n : z11;
        boolean z32 = z21;
        int i11 = (i9 & 16384) != 0 ? hVar.o : i2;
        int i12 = (i9 & 32768) != 0 ? hVar.p : i3;
        boolean z33 = (i9 & 65536) != 0 ? hVar.q : z12;
        boolean z34 = (i9 & 131072) != 0 ? hVar.r : z13;
        boolean z35 = (i9 & 262144) != 0 ? hVar.s : z14;
        boolean z36 = (i9 & 524288) != 0 ? hVar.t : z15;
        int i13 = (i9 & 1048576) != 0 ? hVar.u : i4;
        boolean z37 = (i9 & 2097152) != 0 ? hVar.v : z16;
        int i14 = (i9 & 4194304) != 0 ? hVar.w : i5;
        boolean z38 = (i9 & 8388608) != 0 ? hVar.x : z17;
        boolean z39 = (i9 & 16777216) != 0 ? hVar.y : z18;
        ArrayList immersiveDefaultAppList = (i9 & 33554432) != 0 ? hVar.z : arrayList;
        int i15 = i11;
        if ((i9 & 67108864) != 0) {
            i6 = hVar.A;
        }
        String str = hVar.B;
        boolean z40 = (i9 & 268435456) != 0 ? hVar.C : z19;
        int i16 = (i9 & 536870912) != 0 ? hVar.D : i7;
        int i17 = (i9 & 1073741824) != 0 ? hVar.E : i8;
        boolean z41 = (i9 & Integer.MIN_VALUE) != 0 ? hVar.F : z20;
        hVar.getClass();
        Intrinsics.checkNotNullParameter(cameraConfig, "cameraConfig");
        Intrinsics.checkNotNullParameter(immersiveDefaultAppList, "immersiveDefaultAppList");
        return new h(z32, z22, z23, cameraConfig, f2, z24, z25, z26, z27, z28, z29, i10, z30, z31, i15, i12, z33, z34, z35, z36, i13, z37, i14, z38, z39, immersiveDefaultAppList, i6, str, z40, i16, i17, z41);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a == hVar.a && this.b == hVar.b && this.c == hVar.c && Intrinsics.areEqual(this.d, hVar.d) && Float.compare(this.e, hVar.e) == 0 && this.f == hVar.f && this.g == hVar.g && this.h == hVar.h && this.i == hVar.i && this.j == hVar.j && this.k == hVar.k && this.l == hVar.l && this.m == hVar.m && this.n == hVar.n && this.o == hVar.o && this.p == hVar.p && this.q == hVar.q && this.r == hVar.r && this.s == hVar.s && this.t == hVar.t && this.u == hVar.u && this.v == hVar.v && this.w == hVar.w && this.x == hVar.x && this.y == hVar.y && Intrinsics.areEqual(this.z, hVar.z) && this.A == hVar.A && Intrinsics.areEqual(this.B, hVar.B) && this.C == hVar.C && this.D == hVar.D && this.E == hVar.E && this.F == hVar.F;
    }

    public final int hashCode() {
        int iC = com.heytap.log.a.c(this.A, (this.z.hashCode() + com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.c(this.w, com.heytap.log.a.d(com.heytap.log.a.c(this.u, com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.c(this.p, com.heytap.log.a.c(this.o, com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.c(this.l, com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.b(this.e, (this.d.hashCode() + com.heytap.log.a.d(com.heytap.log.a.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31, 31), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31), 31, this.m), 31, this.n), 31), 31), 31, this.q), 31, this.r), 31, this.s), 31, this.t), 31), 31, this.v), 31), 31, this.x), 31, this.y)) * 31, 31);
        String str = this.B;
        return Boolean.hashCode(this.F) + com.heytap.log.a.c(this.E, com.heytap.log.a.c(this.D, com.heytap.log.a.d((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.C), 31), 31);
    }

    public final String toString() {
        return "UIConfig(needDisplayStroke=" + this.a + ", maskSensitiveInformation=" + this.b + ", drawRadius=" + this.c + ", cameraConfig=" + this.d + ", capsuleMiddleBlankWidth=" + this.e + ", blockViewUpdate=" + this.f + ", canStartAnimation=" + this.g + ", notifyCanStartPreAnimation=" + this.h + ", isAlwaysOnDisplayMode=" + this.i + ", isScreenOn=" + this.j + ", isFullScreen=" + this.k + ", maxHeight=" + this.l + ", supportMultiCard=" + this.m + ", middleOrHigh=" + this.n + ", cornerType=" + this.o + ", lockScreenCapsuleTextColor=" + this.p + ", isDark=" + this.q + ", lockImmersiveEnable=" + this.r + ", notifyLockImmersiveMode=" + this.s + ", showMediaCardAlbumArt=" + this.t + ", mediaIndex=" + this.u + ", keyguardShowing=" + this.v + ", keyguardState=" + this.w + ", isNotificationCard=" + this.x + ", allowTransition=" + this.y + ", immersiveDefaultAppList=" + this.z + ", toState=" + this.A + ", cardStyle=" + this.B + ", isLargeScreen=" + this.C + ", orientation=" + this.D + ", enableLight=" + this.E + ", disableBgColor=" + this.F + ")";
    }
}

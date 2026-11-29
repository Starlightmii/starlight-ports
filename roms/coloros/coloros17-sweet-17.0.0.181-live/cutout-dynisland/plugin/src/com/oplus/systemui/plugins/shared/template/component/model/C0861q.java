package com.oplus.systemui.plugins.shared.template.component.model;

import android.app.PendingIntent;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0861q implements r {
    public final long a;
    public final Long b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final Integer h;
    public final Float i;
    public final Integer j;
    public final FontWeight k;
    public final int l;
    public final Intent m;
    public final PendingIntent n;
    public final int o;
    public final int p;
    public final String q;

    public C0861q(long j, Long l, boolean z, boolean z2, boolean z3, boolean z4, String str, Integer num, Float f, Integer num2, FontWeight fontWeight, int i, Intent intent, PendingIntent pendingIntent, int i2, int i3) {
        this.a = j;
        this.b = l;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = str;
        this.h = num;
        this.i = f;
        this.j = num2;
        this.k = fontWeight;
        this.l = i;
        this.m = intent;
        this.n = pendingIntent;
        this.o = i2;
        this.p = i3;
        this.q = "";
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final int a() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final Intent c() {
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final PendingIntent d() {
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.v
    public final String e() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0861q)) {
            return false;
        }
        C0861q c0861q = (C0861q) obj;
        return this.a == c0861q.a && Intrinsics.areEqual(this.b, c0861q.b) && this.c == c0861q.c && this.d == c0861q.d && this.e == c0861q.e && this.f == c0861q.f && Intrinsics.areEqual(this.g, c0861q.g) && Intrinsics.areEqual(this.h, c0861q.h) && Intrinsics.areEqual((Object) this.i, (Object) c0861q.i) && Intrinsics.areEqual(this.j, c0861q.j) && this.k == c0861q.k && this.l == c0861q.l && Intrinsics.areEqual(this.m, c0861q.m) && Intrinsics.areEqual(this.n, c0861q.n) && this.o == c0861q.o && this.p == c0861q.p;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final Integer h() {
        return this.j;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Long l = this.b;
        int iD = com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.d(com.heytap.log.a.d((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f);
        String str = this.g;
        int iHashCode2 = (iD + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.h;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.i;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num2 = this.j;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        FontWeight fontWeight = this.k;
        int iC = com.heytap.log.a.c(this.l, (iHashCode5 + (fontWeight == null ? 0 : fontWeight.hashCode())) * 31, 31);
        Intent intent = this.m;
        int iHashCode6 = (iC + (intent == null ? 0 : intent.hashCode())) * 31;
        PendingIntent pendingIntent = this.n;
        return Integer.hashCode(this.p) + com.heytap.log.a.c(this.o, (iHashCode6 + (pendingIntent != null ? pendingIntent.hashCode() : 0)) * 31, 31);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final Float i() {
        return this.i;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final FontWeight j() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.r
    public final Integer k() {
        return this.h;
    }

    public final String toString() {
        return "TimerModel(time=" + this.a + ", stopTime=" + this.b + ", countdown=" + this.c + ", started=" + this.d + ", showMs=" + this.e + ", chipsCountdown=" + this.f + ", format=" + this.g + ", textColor=" + this.h + ", textSize=" + this.i + ", textStyle=" + this.j + ", textWeight=" + this.k + ", bgColor=" + this.l + ", actionIntent=" + this.m + ", pi=" + this.n + ", animDir=" + this.o + ", animEffect=" + this.p + ")";
    }

    public /* synthetic */ C0861q(long j, Long l, boolean z, boolean z2, boolean z3, boolean z4, String str, Integer num, Float f, Integer num2, FontWeight fontWeight, int i, Intent intent, PendingIntent pendingIntent, int i2, int i3, int i4) {
        this(j, (i4 & 2) != 0 ? null : l, z, z2, (i4 & 16) != 0 ? false : z3, (i4 & 32) != 0 ? false : z4, (i4 & 64) != 0 ? null : str, num, f, (i4 & 512) != 0 ? null : num2, fontWeight, i, (i4 & 4096) != 0 ? null : intent, (i4 & 8192) != 0 ? null : pendingIntent, (i4 & 16384) != 0 ? 0 : i2, (i4 & 32768) != 0 ? -1 : i3);
    }
}

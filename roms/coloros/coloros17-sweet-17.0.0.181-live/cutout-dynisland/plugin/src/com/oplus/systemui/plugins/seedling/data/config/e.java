package com.oplus.systemui.plugins.seedling.data.config;

import com.oplus.pantanal.plugin.PluginFileUtilsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final long l;
    public final long m;
    public final int n;
    public final int o;
    public final String p;
    public final int q;
    public final float r;
    public final int s;
    public final int t;
    public final Object u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final Integer z;

    public e(String id, int i, int i2, int i3, String longClick, int i4, int i5, int i6, int i7, int i8, int i9, long j, long j2, int i10, int i11, String notificationStyleList, int i12, float f, int i13, int i14, List luSettings, int i15, int i16, int i17, int i18, Integer num) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(longClick, "longClick");
        Intrinsics.checkNotNullParameter(notificationStyleList, "notificationStyleList");
        Intrinsics.checkNotNullParameter(luSettings, "luSettings");
        this.a = id;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = longClick;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = i7;
        this.j = i8;
        this.k = i9;
        this.l = j;
        this.m = j2;
        this.n = i10;
        this.o = i11;
        this.p = notificationStyleList;
        this.q = i12;
        this.r = f;
        this.s = i13;
        this.t = i14;
        this.u = luSettings;
        this.v = i15;
        this.w = i16;
        this.x = i17;
        this.y = i18;
        this.z = num;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
    public final boolean a() {
        ?? r0 = this.u;
        return !(r0.isEmpty() || r0.contains(PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) || this.c == 0;
    }

    public final String toString() {
        return "RusBaseData(id='" + this.a + "', updateStateEnable=" + this.b + ", canDelete=" + this.c + ", remindAlways=" + this.d + ", longClick='" + this.e + "', cardImportance=" + this.f + ", clickCustomAction=" + this.g + ",timeOutDuration=" + this.h + ", timeOutDurationEnable=" + this.i + ",enableInSuperpower=" + this.j + ", autoPriority=" + this.k + ", customCapsuleDuration=" + this.l + ",clickWhenAnim=" + this.n + ", panoramicAodEnable=" + this.o + ",notificationStyleList=" + this.p + ",blackCallStyle=" + this.q + ", liveAlertScore=" + this.r + ",liveAlertLevel=" + this.s + ",enableQuitShrink=" + this.t + ", lockImmersiveEnable=" + this.x + ", lockImmersiveDefault=" + this.y + ",lockRemindAlways = " + this.w + ", luSettings=" + this.u + ", liteAnim=" + this.v + ", serviceType=" + this.z + ")";
    }
}
